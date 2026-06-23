# Aplikasi Klinik - Java Swing MVC

Aplikasi Klinik adalah aplikasi desktop sederhana berbasis **Java Swing** yang dibuat menggunakan **NetBeans** dan terhubung dengan database **MySQL/MariaDB** melalui **JDBC**. Aplikasi ini menggunakan pola arsitektur **MVC + DAO** agar struktur kode lebih rapi dan mudah dikembangkan.

## Identitas

- **Nama:** Muhammad Najhan Tsaani
- **NIM:** 231011403288
- **Kelas:** 06TPLE013

---

## Contoh Tampilan

### Dashboard

![Dashboard](assets/screenshots/dashboard.png)

### Data Pasien

![Data Pasien](assets/screenshots/data_pasien.png)

## Teknologi yang Digunakan

- Java
- Java Swing
- NetBeans IDE
- MySQL / MariaDB
- JDBC
- MariaDB Connector/J
- PreparedStatement
- Arsitektur MVC + DAO

---

## Fitur Aplikasi

Aplikasi ini memiliki beberapa fitur utama, yaitu:

1. Login admin
2. Dashboard menu utama
3. CRUD data pasien
4. CRUD data dokter
5. CRUD data obat
6. Data pemeriksaan pasien
7. Status pemeriksaan:
   - Sedang Menunggu
   - Sedang Diperiksa
   - Menunggu Obat
   - Selesai

8. Resep obat
9. Pengurangan stok obat otomatis
10. Update biaya pemeriksaan dari resep obat
11. Fitur pencarian data pada table
12. Laporan pemeriksaan
13. Filter laporan berdasarkan tanggal dan status
14. Cetak laporan pemeriksaan

---

## Struktur Project

Struktur utama project menggunakan konsep **MVC + DAO**:

```text
AplikasiKlinik
├── src
│   └── aplikasiklinik
│       ├── AplikasiKlinik.java
│       │
│       ├── config
│       │   └── Koneksi.java
│       │
│       ├── model
│       │   ├── User.java
│       │   ├── Pasien.java
│       │   ├── Dokter.java
│       │   ├── Obat.java
│       │   ├── Pemeriksaan.java
│       │   └── Resep.java
│       │
│       ├── dao
│       │   ├── UserDAO.java
│       │   ├── PasienDAO.java
│       │   ├── DokterDAO.java
│       │   ├── ObatDAO.java
│       │   ├── PemeriksaanDAO.java
│       │   ├── ResepDAO.java
│       │   └── LaporanPemeriksaanDAO.java
│       │
│       ├── controller
│       │   ├── LoginController.java
│       │   ├── PasienController.java
│       │   ├── DokterController.java
│       │   ├── ObatController.java
│       │   ├── PemeriksaanController.java
│       │   ├── ResepController.java
│       │   └── LaporanPemeriksaanController.java
│       │
│       └── view
│           ├── LoginForm.java
│           ├── MenuUtama.java
│           ├── DashboardPanel.java
│           ├── PasienPanel.java
│           ├── DokterPanel.java
│           ├── ObatPanel.java
│           ├── PemeriksaanPanel.java
│           ├── ResepPanel.java
│           └── LaporanPemeriksaanPanel.java
│
├── database
│   ├── db_klinik_231011403288 DATA.sql
│   └── db_klinik_231011403288 SCHEMA.sql
│
└── README.md
```

---

## Persiapan Awal

Sebelum menjalankan aplikasi, pastikan sudah menginstall:

1. NetBeans IDE
2. JDK
3. XAMPP / MariaDB / MySQL Server
4. MariaDB Connector/J atau MySQL Connector/J

---

## Cara Setup Project

### 1. Clone Repository

```bash
git clone https://github.com/username/nama-repository.git
```

Masuk ke folder project:

```bash
cd nama-repository
```

---

### 2. Buka Project di NetBeans

Buka NetBeans, lalu pilih:

```text
File > Open Project
```

Pilih folder project aplikasi klinik.

---

### 3. Jalankan MySQL / MariaDB

Pastikan service database sudah aktif.

Jika menggunakan XAMPP:

```text
Buka XAMPP Control Panel
Klik Start pada Apache
Klik Start pada MySQL
```

---

### 4. Buat Database

Buka phpMyAdmin melalui browser:

```text
http://localhost/phpmyadmin
```

Lalu buat database dengan nama:

```text
db_klinik_231011403288
```

---

### 5. Import Database Schema

Import file SQL schema yang ada di folder:

```text
database/db_klinik_231011403288 SCHEMA.sql
```

File ini berisi struktur tabel seperti:

- users
- pasien
- dokter
- obat
- pemeriksaan
- resep_obat

---

### 6. Import Data Dummy

Setelah schema berhasil diimport, lanjut import file:

```text
database/db_klinik_231011403288 DATA.sql
```

File ini berisi data contoh untuk:

- data pasien
- data dokter
- data obat
- data pemeriksaan
- data resep obat

---

### 7. Tambahkan JDBC Connector

Karena project ini menggunakan database MySQL/MariaDB, tambahkan file connector ke Libraries.

Di NetBeans:

```text
Klik kanan Libraries
Pilih Add JAR/Folder
Pilih file mariadb-java-client-x.x.x.jar
Klik Open
```

Contoh file connector:

```text
mariadb-java-client-3.x.x.jar
```

---

### 8. Cek Konfigurasi Database

Buka file:

```text
src/aplikasiklinik/config/Koneksi.java
```

Pastikan konfigurasi database sesuai dengan komputer kamu.

Contoh:

```java
String url = "jdbc:mariadb://localhost:3306/db_klinik_231011403288";
String user = "root";
String pass = "";
```

Jika MySQL/MariaDB kamu menggunakan password, ubah bagian:

```java
String pass = "";
```

menjadi password database kamu.

---

### 9. Jalankan Aplikasi

Di NetBeans:

```text
Klik kanan project
Pilih Clean and Build
Lalu klik Run Project
```

Pastikan main class mengarah ke:

```text
aplikasiklinik.AplikasiKlinik
```

---

## Akun Login Default

Gunakan akun berikut untuk login:

```text
Username: admin
Password: admin
```

---

## Alur Penggunaan Aplikasi

### 1. Login

User login terlebih dahulu menggunakan akun admin.

### 2. Kelola Data Master

User dapat mengelola data dasar seperti:

- Pasien
- Dokter
- Obat

### 3. Kelola Pemeriksaan

User dapat menambahkan data pemeriksaan pasien. Status awal pemeriksaan adalah:

```text
Sedang Menunggu
```

Status pemeriksaan dapat diubah bertahap menjadi:

```text
Sedang Menunggu
↓
Sedang Diperiksa
↓
Menunggu Obat
↓
Selesai
```

### 4. Kelola Resep Obat

Saat status pemeriksaan sudah menjadi:

```text
Menunggu Obat
```

maka data pemeriksaan akan muncul di menu Resep Obat.

Pada menu Resep Obat, user dapat:

- memilih pemeriksaan
- memilih obat
- mengisi jumlah obat
- mengisi aturan pakai
- menghitung subtotal
- menyimpan resep

Setelah resep disimpan:

- stok obat otomatis berkurang
- biaya pemeriksaan bertambah sesuai subtotal resep
- status pemeriksaan berubah menjadi Selesai

### 5. Laporan Pemeriksaan

Menu laporan digunakan untuk melihat dan mencetak data pemeriksaan pasien.

Fitur laporan:

- filter berdasarkan tanggal
- filter berdasarkan status
- pencarian data laporan
- cetak laporan menggunakan fitur print Java Swing

---

## Catatan

- Pastikan database sudah diimport sebelum aplikasi dijalankan.
- Pastikan JDBC connector sudah ditambahkan ke Libraries.
- Pastikan nama database di `Koneksi.java` sama dengan database yang dibuat.
- Jika table tidak muncul data, cek kembali file SQL dummy dan koneksi database.
- Jika combo box resep kosong, pastikan ada data pemeriksaan dengan status `Menunggu Obat`.

---

## Status Project

Project ini dibuat untuk memenuhi tugas aplikasi desktop Java berbasis GUI dengan ketentuan:

- Java + Swing
- Database MySQL/MariaDB
- JDBC + PreparedStatement
- MVC + DAO
- CRUD
- Login
- Search data
- Validasi input
- Laporan dan cetak data
