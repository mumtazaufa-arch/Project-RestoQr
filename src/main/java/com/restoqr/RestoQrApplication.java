package com.restoqr;

import com.restoqr.model.MenuItem;
import com.restoqr.repository.MenuRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class RestoQrApplication { 

    
    public static void main(String[] args) {
        SpringApplication.run(RestoQrApplication.class, args);
        System.out.println("====================================================");
        System.out.println(" SERVER RESTO QR JAVA BERJALAN DI PORT 8080!");
        System.out.println(" Menu Pelanggan : http://localhost:8080/index.html?meja=Meja%2001");
        System.out.println(" Dashboard Kasir: http://localhost:8080/kasir.html");
        System.out.println(" Cetak QR Meja  : http://localhost:8080/qr-generator.html");
        System.out.println("====================================================");
    }

    @Bean
    CommandLineRunner initMenus(MenuRepository menuRepo) {
        return args -> {
            if (menuRepo.count() == 0) {
                menuRepo.saveAll(List.of(
                    new MenuItem("M01", "Nasi Goreng Spesial", "Nasi goreng bumbu rempah khas dengan telur mata sapi, ayam suwir & kerupuk udang.", "Makanan", 28000, "Terlaris", "https://images.unsplash.com/photo-1603133872878-684f208fb84b?auto=format&fit=crop&w=500&q=80", true),
                    new MenuItem("M02", "Mie Pedas Level 5", "Mie kenyal racikan cabai rawit segar dengan taburan ayam cincang gurih & pangsit.", "Makanan", 22000, "Pedas", "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?auto=format&fit=crop&w=500&q=80", true),
                    new MenuItem("M03", "Ayam Goreng Krispi", "Ayam fillet renyah di luar juicy di dalam, disajikan dengan nasi hangat & sambal matah.", "Makanan", 25000, "Favorit", "https://images.unsplash.com/photo-1626082927389-6cd097cdc6ec?auto=format&fit=crop&w=500&q=80", true),
                    new MenuItem("M04", "Beef Rice Bowl", "Irisan daging sapi panggang saus teriyaki manis gurih di atas nasi pulen & wijen.", "Makanan", 35000, "Baru", "https://images.unsplash.com/photo-1544025162-d76694265947?auto=format&fit=crop&w=500&q=80", true),
                    new MenuItem("D01", "Es Teh Lemon Segar", "Perasan lemon asli dengan seduhan teh melati pilihan dan es batu kristal.", "Minuman", 10000, "Segar", "https://images.unsplash.com/photo-1556679343-c7306c1976bc?auto=format&fit=crop&w=500&q=80", true),
                    new MenuItem("D02", "Kopi Susu Gula Aren", "Espresso house-blend dipadu susu segar creamy dan gula aren organik.", "Minuman", 18000, "Terlaris", "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?auto=format&fit=crop&w=500&q=80", true),
                    new MenuItem("S01", "Udang Keju Krispi", "Adonan udang segar dengan lelehan keju lumer di dalamnya, digoreng keemasan.", "Snack", 16000, "Camilan", "https://images.unsplash.com/photo-1599487488170-d11ec9c172f0?auto=format&fit=crop&w=500&q=80", true),
                    new MenuItem("S02", "Kentang Goreng Truffle", "French fries renyah berbalut minyak truffle aromatik dan taburan parmesan.", "Snack", 15000, "Baru", "https://images.unsplash.com/photo-1573080496219-bb080dd4f877?auto=format&fit=crop&w=500&q=80", true)
                ));
            }
        };
    }
}
