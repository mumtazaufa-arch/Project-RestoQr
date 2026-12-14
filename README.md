[readme_md.md](https://github.com/user-attachments/files/36330648/readme_md.md)
# 🍽️ Nusantara Kitchen — Sistem Pemesanan QR Meja Restoran (Java Spring Boot)

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4.1-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)

**Nusantara Kitchen QR Ordering System** adalah aplikasi pemesanan mandiri berbasis web (*self-order*) untuk restoran atau kafe yang dibangun menggunakan backend **Java Spring Boot (Maven)** dan database **MySQL**. Pelanggan cukup memindai (*scan*) QR Code di meja menggunakan kamera HP untuk melihat menu, memesan makanan, dan memantau progres masakan secara *real-time* lengkap dengan notifikasi audio interaktif.

---

## 👨‍💻 Biodata Pengembang

| Keterangan | Detail |
| :--- | :--- |
| **Nama Lengkap** | **Mumtaz Aufa Pradita** |
| **NIM** | `2505181027` |
| **Kelas** | TRPL 3B (Teknologi Rekayasa Perangkat Lunak) |
| **Asal Daerah** | Binjai, Sumatera Utara |

---

## ✨ Fitur Utama Sistem

### 1. Antarmuka Pelanggan (`index.html`)
* **Deteksi Meja Otomatis:** Nomor meja terkunci otomatis berdasarkan parameter URL dari hasil pindai QR Code (`?meja=Meja%2001`).
* **Katalog & Pencarian Menu:** Filter kategori (*Makanan, Minuman, Snack*), pencarian instan (*live search*), dan sinkronisasi ketersediaan stok (*Tersedia / Habis*) secara *real-time*.
* **Checkout & Kalkulasi Pajak:** Input nama pemesan, catatan khusus dapur, pilihan metode bayar (*Bayar di Kasir / QRIS Meja*), dan perhitungan otomatis **Subtotal + PB1 10%**.

### 2. Live Tracking Pesanan (`status.html`)
* **Kode Pesanan Unik:** Setiap transaksi otomatis mendapatkan kode unik berformat `ORD-YYMMDD-XXXX`.
* **Stepper Visual Berbasis Ikon:** Menampilkan 3 tahap progres pesanan (*Diterima Kasir*, *Dimasak Dapur*, *Siap Disajikan*) tanpa menyegarkan halaman secara manual.
* **Notifikasi Audio Interaktif:** Memutar efek suara khusus secara otomatis di perangkat pelanggan saat pesanan dikonfirmasi kasir dan saat hidangan siap disajikan.
* **Struk Digital (E-Receipt):** Rincian pesanan, pajak, dan total pembayaran yang tersimpan rapi.

### 3. POS Kasir & Kitchen Display (`kasir.html`)
* **Notifikasi Suara Pesanan Baru:** Bel notifikasi otomatis berbunyi setiap kali ada pesanan baru masuk dari meja pelanggan.
* **Alur Konfirmasi 1-Tombol:** Tombol aksi berubah dinamis dari **Konfirmasi Pesanan** menjadi **Sedang Dimasak (Tandai Selesai)** agar meminimalisir kesalahan input kasir.
* **Manajemen Stok Menu:** Kasir dapat mengubah status ketersediaan menu (*Tersedia / Habis*) secara langsung.

### 4. Riwayat Pesanan Selesai & Laporan Omzet (`selesai.html`)
* Memisahkan pesanan yang sudah selesai dari antrean dapur aktif.
* Menyediakan fitur pencarian riwayat berdasarkan kode pesanan, meja, atau nama pelanggan.
* Menghitung rekapitulasi **Total Pesanan Selesai**, **Subtotal Penjualan**, dan **Total Omzet Bersih (+PB1 10%)**.

### 5. Generator QR Tent Card Meja (`qr-generator.html`)
* Menghasilkan QR Code valid yang mengarah langsung ke alamat IP/domain server sesuai nomor meja yang dipilih dan siap dicetak menjadi *tent card* meja.

---

## 📁 Struktur Direktori Proyek

```text
RestoQRJava_SpringBoot/
├── pom.xml                                      # Konfigurasi Maven & dependensi Spring Boot
└── src/
    └── main/
        ├── java/com/restoqr/
        │   ├── RestoQrApplication.java          # Entry point server & inisialisasi data menu awal
        │   ├── controller/
        │   │   └── RestoApiController.java      # REST API pemesanan, status dapur, & stok menu
        │   ├── model/
        │   │   ├── MenuItem.java                # Entitas tabel menu_items
        │   │   ├── OrderEntity.java             # Entitas tabel orders (termasuk orderCode)
        │   │   ├── OrderItemEntity.java         # Entitas tabel order_items
        │   │   └── OrderStatus.java             # Enum status (MENUNGGU, SEDANG_DIBUAT, SELESAI)
        │   └── repository/
        │       ├── MenuRepository.java          # Spring Data JPA Repository untuk Menu
        │       └── OrderRepository.java         # Spring Data JPA Repository untuk Order
        └── resources/
            ├── application.properties           # Konfigurasi port server (8080) & koneksi MySQL
            └── static/
                ├── index.html                   # Halaman menu digital pelanggan
                ├── status.html                  # Halaman pelacakan status & struk digital
                ├── kasir.html                   # Halaman antrean kasir & manajemen stok
                ├── selesai.html                 # Halaman riwayat pesanan selesai & laporan omzet
                ├── qr-generator.html            # Halaman generator & cetak QR Code meja
                └── assets/                      # File audio notifikasi (.mp3)
```

---

## 🛠️ Prasyarat Sistem

Sebelum menjalankan proyek, pastikan perangkat Anda telah terinstal:
1. **Java Development Kit (JDK) 17** atau versi lebih baru.
2. **Apache NetBeans IDE** (atau IDE Java lain yang mendukung Maven).
3. **XAMPP / Laragon / MySQL Server** (berjalan di port default `3306`).

---

## 🚀 Tata Cara Instalasi & Pemakaian

### Langkah 1: Persiapan Database
1. Buka **XAMPP Control Panel**.
2. Klik **Start** pada modul **MySQL** (modul Apache tidak wajib dinyalakan karena web dilayani langsung oleh server Tomcat bawaan Spring Boot).
3. Anda tidak perlu membuat tabel secara manual—aplikasi akan otomatis membuat database `db_resto_qr_java`, struktur tabel, serta mengisi 8 data menu awal saat pertama kali dijalankan.

### Langkah 2: Menjalankan Proyek di Apache NetBeans
1. Clone atau ekstrak folder proyek **`RestoQRJava_SpringBoot`** ke komputer Anda.
2. Buka **Apache NetBeans**, klik **File > Open Project...**, lalu pilih folder `RestoQRJava_SpringBoot`.
3. Klik kanan pada nama proyek di panel *Projects* > pilih **Build with Dependencies** (tunggu hingga Maven selesai mengunduh pustaka yang dibutuhkan).
4. Tekan tombol **F6 (Run)** atau jalankan file `RestoQrApplication.java`.
5. Pastikan muncul pesan `SERVER RESTO QR JAVA BERJALAN DI PORT 8080!` pada panel *Output*.

### Langkah 3: Mengakses Aplikasi & Uji Scan QR via HP
1. **Akses Lokal di Laptop:**
   * **Dashboard Kasir:** `http://localhost:8080/kasir.html`
   * **Laporan Omzet & Selesai:** `http://localhost:8080/selesai.html`
   * **Generator QR Meja:** `http://localhost:8080/qr-generator.html`
   * **Simulasi Menu Pelanggan:** `http://localhost:8080/index.html?meja=Meja%2001`
   *(Catatan: Klik tombol **Tes Suara** sekali pada halaman kasir maupun tombol **Aktifkan** di halaman tracking agar browser mengizinkan pemutaran audio otomatis).*

2. **Akses dari Kamera HP (Satu Jaringan Wi-Fi):**
   * Hubungkan laptop dan HP ke jaringan Wi-Fi yang sama.
   * Buka Command Prompt (`cmd`) di laptop, ketik `ipconfig`, lalu catat alamat **IPv4 Address** laptop Anda (contoh: `192.168.1.10`).
   * Buka halaman generator QR di browser laptop menggunakan alamat IP tersebut:
     ```text
     http://192.168.1.10:8080/qr-generator.html
     ```
   * Arahkan kamera HP ke kode QR yang tampil di layar untuk langsung membuka halaman pemesanan dari HP.

---

## 📡 Daftar Endpoint REST API

| Method | Endpoint | Fungsi |
| :--- | :--- | :--- |
| `GET` | `/api/menus` | Mengambil seluruh daftar menu beserta status ketersediaan stok |
| `POST` | `/api/menus/{id}/stock` | Mengubah status ketersediaan stok menu (`available: true/false`) |
| `GET` | `/api/orders` | Mengambil seluruh daftar pesanan diurutkan dari yang terbaru |
| `GET` | `/api/orders/{id}` | Mengambil detail pesanan spesifik untuk pelacakan status pelanggan |
| `POST` | `/api/orders` | Membuat pesanan baru dari meja pelanggan dan menghasilkan `orderCode` |
| `POST` | `/api/orders/{id}/status` | Memperbarui status pesanan (`MENUNGGU` $\rightarrow$ `SEDANG_DIBUAT` $\rightarrow$ `SELESAI`) |
