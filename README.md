# 📌 Project Specification: Sistem Kasir Toko Komputer (Java Swing GUI)

## Nama Project
Sistem Kasir Toko Komputer

---

# Tentang Aplikasi

Aplikasi ini merupakan sistem kasir toko komputer yang dikembangkan menggunakan **Java Swing GUI**. Aplikasi ini dirancang dengan antarmuka pengguna (UI) modern berbasis *Dark Mode* dan menggunakan ikon vektor dari pustaka **Ikonli (FontAwesome 5)**.

Seluruh penyimpanan data transaksi dan barang menggunakan Array di memori (tanpa database) sesuai dengan materi perkuliahan Pemrograman Berorientasi Objek (PBO).

Aplikasi ini dibuat untuk memenuhi tugas Ujian Akhir Semester (UAS) mata kuliah Pemrograman Java / PBO.

---

# Tujuan Pembuatan

Project ini menerapkan seluruh materi dasar pemrograman Java serta konsep OOP yang telah dipelajari selama perkuliahan:

- Variabel
- Operator
- Percabangan (If / If Else / Else If / Switch Case)
- Perulangan (For / While / Do While)
- Array
- Method / Fungsi
- Class & Object
- Encapsulation (Pencegahan akses langsung atribut)
- Inheritance (Pewarisan komponen GUI Swing)

---

# Fitur Utama Aplikasi

- **Sistem Login Kasir**: Keamanan dasar kasir menggunakan username (`admin`) & password (`kasir123`) dengan batas maksimal 3 kali percobaan dan efek animasi getar (*shake animation*) jika gagal login.
- **Data Barang (CRUD/Manajemen Barang)**:
  - Melihat daftar barang menggunakan `JTable`.
  - Menambahkan barang baru lengkap dengan validasi input.
  - Pencarian barang berdasarkan nama atau kode barang secara real-time.
  - Indikator status stok otomatis (*Tersedia*, *Sedikit*, *Habis*).
- **Proses Transaksi Penjualan**:
  - Keranjang belanja interaktif berbasis tabel.
  - Otomasi perhitungan subtotal, diskon (10% untuk transaksi di atas Rp500.000), dan PPN 11%.
  - Sistem pembayaran instan beserta validasi uang kembalian.
- **Struk Pembayaran Digital**:
  - Tampilan nota belanja berdesain rapi dan modern layaknya struk fisik toko komputer.
- **Laporan Transaksi**:
  - Riwayat seluruh transaksi yang dilakukan selama aplikasi berjalan.
  - Detail item yang dibeli ketika salah satu riwayat transaksi diklik.
  - Ringkasan statistik di bagian bawah (Total Transaksi, Total Item Terjual, Total Diskon Diberikan, dan Total Pendapatan).

---

# Desain & Teknologi UI

- **Arsitektur GUI**: Menggunakan satu `JFrame` utama (`MainFrame`) dengan `CardLayout` untuk navigasi antar panel halaman tanpa membuka jendela baru.
- **Palet Warna (Dark Mode)**:
  - Latar Belakang Utama: `#0D1B2A` (Navy Tua)
  - Card/Panel: `#16213E`
  - Aksen Warna Utama: `#6C63FF` (Indigo/Ungu) & `#0F9B8A` (Teal)
- **Library Ikon**: Menggunakan **Ikonli FontAwesome 5** untuk menggantikan seluruh emoji teks dengan ikon vektor modern.

---

# Struktur Class & Package

Proyek ini menggunakan struktur OOP bersih yang memisahkan logika bisnis dengan visual GUI.

### **Pola Logika (Logical Core)**
- [Main.java](https://github.com/NaraMizaru/kasir-toko-komputer/blob/main/src/main/java/com/m1zaru/kasir_toko_komputer/Main.java): Titik masuk (*entry point*) aplikasi Swing.
- [Kasir.java](https://github.com/NaraMizaru/kasir-toko-komputer/blob/main/src/main/java/com/m1zaru/kasir_toko_komputer/Kasir.java): Pengelola state data barang, daftar transaksi, dan logic kasir utama.
- [Barang.java](https://github.com/NaraMizaru/kasir-toko-komputer/blob/main/src/main/java/com/m1zaru/kasir_toko_komputer/Barang.java): Model data barang (enkapsulasi kode, nama, harga, stok).
- [Transaksi.java](https://github.com/NaraMizaru/kasir-toko-komputer/blob/main/src/main/java/com/m1zaru/kasir_toko_komputer/Transaksi.java): Model kalkulasi transaksi (total, diskon, PPN, bayar, kembalian).
- [ItemTransaksi.java](https://github.com/NaraMizaru/kasir-toko-komputer/blob/main/src/main/java/com/m1zaru/kasir_toko_komputer/ItemTransaksi.java): Representasi baris item yang dibeli beserta subtotalnya.
- [Util.java](https://github.com/NaraMizaru/kasir-toko-komputer/blob/main/src/main/java/com/m1zaru/kasir_toko_komputer/Util.java): Format mata uang rupiah, waktu, dan penanggalan.

### **Pola GUI (`com.m1zaru.kasir_toko_komputer.gui`)**
- [MainFrame.java](https://github.com/NaraMizaru/kasir-toko-komputer/blob/main/src/main/java/com/m1zaru/kasir_toko_komputer/gui/MainFrame.java): Frame utama penampung CardLayout.
- [AppTheme.java](https://github.com/NaraMizaru/kasir-toko-komputer/blob/main/src/main/java/com/m1zaru/kasir_toko_komputer/gui/AppTheme.java): Konfigurasi tema warna, font custom, dan utilitas style komponen.
- [LoginPanel.java](https://github.com/NaraMizaru/kasir-toko-komputer/blob/main/src/main/java/com/m1zaru/kasir_toko_komputer/gui/LoginPanel.java): Panel form masuk kasir.
- [MenuPanel.java](https://github.com/NaraMizaru/kasir-toko-komputer/blob/main/src/main/java/com/m1zaru/kasir_toko_komputer/gui/MenuPanel.java): Dashboard menu navigasi utama.
- [BarangPanel.java](https://github.com/NaraMizaru/kasir-toko-komputer/blob/main/src/main/java/com/m1zaru/kasir_toko_komputer/gui/BarangPanel.java): Halaman kelola data dan stok barang.
- [TransaksiPanel.java](https://github.com/NaraMizaru/kasir-toko-komputer/blob/main/src/main/java/com/m1zaru/kasir_toko_komputer/gui/TransaksiPanel.java): Halaman kasir input transaksi & pembayaran.
- [StrukPanel.java](https://github.com/NaraMizaru/kasir-toko-komputer/blob/main/src/main/java/com/m1zaru/kasir_toko_komputer/gui/StrukPanel.java): Nota digital transaksi yang sukses.
- [LaporanPanel.java](https://github.com/NaraMizaru/kasir-toko-komputer/blob/main/src/main/java/com/m1zaru/kasir_toko_komputer/gui/LaporanPanel.java): Halaman tinjauan riwayat & statistik keuangan.

---

# Cara Menjalankan Project

Berikut adalah langkah-langkah untuk menjalankan aplikasi setelah Anda mengkloning repository ini.

### 📋 Prasyarat (Prerequisites)
Pastikan Anda sudah menginstal **Java Development Kit (JDK)** versi **17** atau **21** (rekomendasi LTS) pada sistem operasi Anda.
* Untuk memeriksa versi Java yang terinstal, buka terminal/command prompt dan jalankan:
  ```bash
  java -version
  ```

---

### 💻 Menjalankan Lewat Terminal / Command Line

Pilih petunjuk di bawah ini sesuai dengan Sistem Operasi yang Anda gunakan:

#### **Windows (Command Prompt / PowerShell)**
1. Buka **Command Prompt (CMD)** atau **PowerShell**.
2. Masuk ke direktori proyek hasil clone:
   ```cmd
   cd kasir-toko-komputer
   ```
3. Jalankan perintah Gradle wrapper berikut:
   * Jika menggunakan **Command Prompt**:
     ```cmd
     gradlew.bat run
     ```
   * Jika menggunakan **PowerShell**:
     ```powershell
     .\gradlew run
     ```

#### **macOS / Linux (Terminal)**
1. Buka **Terminal**.
2. Masuk ke direktori proyek hasil clone:
   ```bash
   cd kasir-toko-komputer
   ```
3. Berikan izin eksekusi pada script `gradlew` (jika belum ada):
   ```bash
   chmod +x gradlew
   ```
4. Jalankan aplikasi menggunakan perintah:
   ```bash
   ./gradlew run
   ```

---

### ☕ Menjalankan Lewat IntelliJ IDEA (Rekomendasi IDE)

Untuk mempermudah pengembangan atau menjalankan program secara visual:
1. Buka **IntelliJ IDEA**.
2. Pilih **Open** lalu arahkan ke direktori proyek (`kasir-toko-komputer`).
3. Pilih file `build.gradle.kts` dan klik **Open as Project**.
4. Tunggu hingga Gradle selesai melakukan sinkronisasi (*syncing dependencies*).
5. Cari file main class di:
   `src/main/java/com/m1zaru/kasir_toko_komputer/Main.java`
6. Klik tombol **Run** (segitiga hijau) di samping baris `public static void main` untuk menjalankan aplikasi.

---

# Penggunaan Materi Java & PBO

| Kategori | Materi | Implementasi dalam Program |
| :--- | :--- | :--- |
| **Java Dasar** | **Variabel** | Digunakan di seluruh program untuk menyimpan data sementara. |
| | **Operator** | Digunakan pada kalkulasi harga, diskon, PPN, dan pengurangan stok. |
| | **If / If Else / Else If** | Validasi username/password, validasi input harga/stok, pengecekan diskon, dan penentuan status stok. |
| | **Switch Case** | Digunakan untuk mengarahkan rute halaman menu pada `MainFrame` (navigasi CardLayout). |
| | **For / While / Do While** | Digunakan untuk melakukan perulangan pencarian barang, iterasi item dalam transaksi, pencetakan laporan, dan simulasi penambahan data awal. |
| | **Array** | Menyimpan daftar objek `Barang` (`Barang[]`) dan riwayat `Transaksi` (`Transaksi[]`) di memori. |
| **OOP Concept** | **Class & Object** | Pemisahan entitas menjadi objek nyata (`Barang`, `Transaksi`, `ItemTransaksi`, `Kasir`). |
| | **Encapsulation** | Semua atribut bermodifier `private` dan diakses menggunakan Getter/Setter (pada class `Barang`, `Transaksi`, `ItemTransaksi`). |
| | **Inheritance** | Panel-panel halaman mewarisi sifat dari `JPanel`, dan `MainFrame` mewarisi sifat dari `JFrame`. |
| **GUI & Swing** | **Swing Components** | JFrame, JPanel, JButton, JTable, JTextField, JPasswordField, JScrollPane, JSeparator, JComboBox |
| | **Layout Manager** | CardLayout, GridBagLayout, BorderLayout, GridLayout, FlowLayout |
| | **Event Listener** | MouseAdapter (untuk hover effect kartu), KeyAdapter (Enter/Escape key binding), dan ActionListener pada tombol |