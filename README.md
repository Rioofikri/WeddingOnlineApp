📌 1. Deskripsi Aplikasi

WeddingOnlineApp adalah aplikasi Wedding Organizer berbasis Java NetBeans yang digunakan untuk mengelola data paket wedding serta menghasilkan laporan dalam bentuk PDF menggunakan JasperReport/iReport.

Aplikasi ini memiliki fitur utama seperti pengelolaan data paket, menampilkan data dalam tabel, menghitung total biaya, serta koneksi dengan database MySQL.

📌 2. Fitur Utama

➕ Tambah data paket wedding

✏️ Edit data paket

🗑️ Hapus data paket

📋 Input data: nama_paket, harga, hari, total

🧾 Generate laporan (report) ke PDF

💾 Koneksi database MySQL

☁️ Upload & versioning menggunakan GitHub

📌 3. Struktur Folder Project
WeddingOnlineApp/
│── src/
│   └── (file .java, .form)
│── report/
│   └── laporan.jasper
│── nbproject/
│── build.xml
│── README.md
│── .gitignore

📌 4. Cara Install & Menjalankan Aplikasi
A. Persiapan Software

Pastikan kamu sudah menginstall:

Java JDK 8+

NetBeans IDE

XAMPP / MySQL Server

iReport / JasperReport plugin

Git & Git Bash (opsional)

B. Import Project ke NetBeans

Buka NetBeans

Pilih File → Open Project

Cari folder WeddingOnlineApp

Klik Open Project

C. Import Database

Buka phpMyAdmin / MySQL

Buat database:

CREATE DATABASE wedding;


Import file SQL yang ada di folder project (jika tersedia)

D. Konfigurasi Koneksi Database

Sesuaikan file koneksi (misal Koneksi.java):

String url = "jdbc:mysql://localhost/wedding";
String user = "root";
String pass = "";

E. Menjalankan Program

Tekan Shift + F6 untuk menjalankan form utama

Masukkan data paket

Klik Tambah, Hapus, atau Edit

Klik Cetak Laporan untuk generate PDF

📌 5. Cara Menggunakan Git & GitHub
A. Upload Project
git init
git add .
git commit -m "Upload WeddingOnlineApp"
git branch -M main
git remote add origin https://github.com/Rioofikri/WeddingOnlineApp.git
git push -u origin main

B. Rename File
git mv README.txt README.md
git commit -m "Rename README"
git push

C. Hapus File
git rm namafile.ext
git commit -m "Hapus file"
git push

📌 6. Link GitHub Repository
👉 https://github.com/Rioofikri/WeddingOnlineApp
