package com.restoqr.controller;

import com.restoqr.model.*;
import com.restoqr.repository.MenuRepository;
import com.restoqr.repository.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class RestoApiController {

    private final MenuRepository menuRepo;
    private final OrderRepository orderRepo;

    public RestoApiController(MenuRepository menuRepo, OrderRepository orderRepo) {
        this.menuRepo = menuRepo;
        this.orderRepo = orderRepo;
    }

    private String generateOrderCode() {
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyMMdd"));
        String chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
        StringBuilder rand = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            rand.append(chars.charAt(ThreadLocalRandom.current().nextInt(chars.length())));
        }
        return "ORD-" + datePart + "-" + rand;
    }

    @GetMapping("/menus")
    public List<MenuItem> getMenus() {
        return menuRepo.findAll();
    }

    @PostMapping("/menus/{id}/stock")
    public ResponseEntity<?> toggleStock(@PathVariable String id, @RequestBody Map<String, Boolean> body) {
        return menuRepo.findById(id).map(m -> {
            m.setAvailable(body.getOrDefault("available", true));
            menuRepo.save(m);
            return ResponseEntity.ok(Map.of("success", true));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/orders")
    public List<OrderEntity> getAllOrders() {
        return orderRepo.findAllByOrderByOrderIdDesc();
    }

    @GetMapping("/orders/{id}")
    public ResponseEntity<?> getOrderById(@PathVariable Integer id) {
        return orderRepo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body(Map.of("error", "Pesanan tidak ditemukan")));
    }

    @PostMapping("/orders")
    public ResponseEntity<?> createOrder(@RequestBody Map<String, Object> payload) {
        String table = String.valueOf(payload.getOrDefault("tableNumber", "Meja 01")).trim();
        String custName = String.valueOf(payload.getOrDefault("customerName", "")).trim();
        if (custName.isEmpty()) custName = "Tamu " + table;

        String payMethod = String.valueOf(payload.getOrDefault("paymentMethod", "Bayar di Kasir"));
        String note = String.valueOf(payload.getOrDefault("note", "")).trim();
        if (note.isEmpty()) note = "-";

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> itemsList = (List<Map<String, Object>>) payload.get("items");
        if (itemsList == null || itemsList.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Keranjang kosong"));
        }

        OrderEntity order = new OrderEntity();
        order.setOrderCode(generateOrderCode());
        order.setTableNumber(table);
        order.setCustomerName(custName);
        order.setPaymentMethod(payMethod);
        order.setNote(note);
        order.setOrderTime(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")));
        order.setStatus(OrderStatus.MENUNGGU);

        int subtotal = 0;
        for (Map<String, Object> itemMap : itemsList) {
            OrderItemEntity oi = new OrderItemEntity();
            oi.setMenuId(String.valueOf(itemMap.get("id")));
            oi.setMenuName(String.valueOf(itemMap.get("name")));
            int price = ((Number) itemMap.get("price")).intValue();
            int qty = ((Number) itemMap.get("qty")).intValue();
            oi.setPrice(price);
            oi.setQty(qty);
            oi.setOrder(order);
            order.getItems().add(oi);
            subtotal += price * qty;
        }

        int tax = (int) Math.round(subtotal * 0.10);
        order.setSubtotal(subtotal);
        order.setTax(tax);
        order.setTotal(subtotal + tax);

        OrderEntity saved = orderRepo.save(order);
        return ResponseEntity.ok(Map.of(
                "success", true,
                "orderId", saved.getOrderId(),
                "orderCode", saved.getOrderCode()
        ));
    }

    @PostMapping("/orders/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        return orderRepo.findById(id).map(o -> {
            o.setStatus(OrderStatus.valueOf(body.get("status")));
            orderRepo.save(o);
            return ResponseEntity.ok(Map.of("success", true));
        }).orElse(ResponseEntity.notFound().build());
    }
}
