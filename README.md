# 📌 Project Specification

## Nama Project

Sistem Kasir Toko Komputer

---

# Tentang Aplikasi

Aplikasi ini merupakan aplikasi kasir sederhana yang dibuat menggunakan Java NetBeans (Java SE) tanpa database.

Seluruh data disimpan menggunakan Array sesuai materi perkuliahan.

Tujuan aplikasi adalah membantu proses transaksi penjualan barang pada toko komputer.

Project ini dibuat untuk memenuhi Ujian Akhir Semester mata kuliah Pemrograman Java.

---

# Tujuan Pembuatan

Project ini harus menerapkan seluruh materi yang telah dipelajari selama perkuliahan, yaitu:

- Variabel
- Scanner
- Operator
- If
- If Else
- Else If
- Switch Case
- For
- While
- Do While
- Array
- Method
- Class
- Object
- Encapsulation

Apabila memungkinkan, struktur project dibuat agar nantinya mudah dikembangkan menjadi GUI Swing.

---

# Konsep Program

Program menggunakan konsep menu interaktif.

Saat aplikasi dijalankan, user akan login terlebih dahulu.

Setelah berhasil login akan masuk ke Menu Utama.

Seluruh menu dipilih menggunakan Switch Case.

Setiap fitur dipisahkan menjadi Method agar kode lebih rapi.

Logika bisnis dipisahkan ke beberapa Class sesuai konsep OOP.

---

# Struktur Class

Main.java

Berfungsi menjalankan program.

Mengatur menu utama.

Mengatur alur aplikasi.

---

Barang.java

Menyimpan informasi barang.

Attribute:

- kode
- nama
- harga
- stok

Gunakan Encapsulation.

Semua attribute private.

Gunakan Getter Setter.

---

Transaksi.java

Mengelola proses transaksi.

Menghitung:

- subtotal
- diskon
- pajak
- total
- uang kembali

---

Kasir.java

Mengatur proses login.

Menampilkan menu.

Menghubungkan seluruh class.

---

Laporan.java

Menampilkan laporan transaksi.

Menggunakan perulangan.

---

# Flow Program

Login

↓

Menu Utama

↓

Tambah Barang

↓

Lihat Barang

↓

Cari Barang

↓

Transaksi

↓

Cetak Struk

↓

Laporan

↓

Logout

↓

Keluar

---

# Detail Fitur

## Login

User memasukkan username dan password.

Gunakan If Else.

Jika salah maka tampilkan pesan gagal.

Jika benar masuk Menu.

---

## Tambah Barang

Input:

- Kode
- Nama
- Harga
- Stok

Data disimpan ke Array.

---

## Lihat Barang

Menampilkan seluruh data menggunakan For.

---

## Cari Barang

Input kode.

Cari menggunakan perulangan.

Jika ditemukan tampilkan detail.

Jika tidak ditemukan tampilkan pesan.

---

## Transaksi

Input:

Kode Barang

Jumlah

Program melakukan:

- mencari barang
- mengecek stok
- menghitung subtotal
- menghitung diskon
- menghitung pajak
- menghitung total
- mengurangi stok

---

## Diskon

Jika Total >= 500000

Diskon 10%

Jika tidak

Tidak mendapat diskon.

---

## Cetak Struk

Menampilkan:

Nama Barang

Harga

Jumlah

Subtotal

Diskon

Pajak

Grand Total

Bayar

Kembalian

---

## Laporan

Menampilkan seluruh transaksi.

Menampilkan total pendapatan.

---

# Penggunaan Materi

| Materi | Digunakan Pada |
|---------|----------------|
| Scanner | Input user |
| Variabel | Seluruh program |
| If Else | Login dan Diskon |
| Else If | Validasi kondisi |
| Switch Case | Menu Utama |
| For | Menampilkan Barang |
| While | Validasi input |
| Do While | Mengulang Menu |
| Array | Menyimpan Barang |
| Method | Seluruh proses |
| OOP | Seluruh Class |
| Encapsulation | Class Barang |