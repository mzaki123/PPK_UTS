# Sistem Permintaan Surat Keterangan Mahasiswa Aktif (SKM)

Aplikasi web backend berbasis Spring Boot untuk mengelola alur permintaan Surat Keterangan Mahasiswa Aktif (SKM) di STIS, melibatkan peran Mahasiswa, Staf Kemahasisaan, dan Administrator.

---

## ✨ Fitur Utama

### Autentikasi & Otorisasi
* Registrasi pengguna baru (default role Mahasiswa).
* Login menggunakan email dan password.
* Keamanan API menggunakan JSON Web Tokens (JWT).
* Pembatasan akses endpoint berdasarkan peran (Role-Based Access Control) menggunakan Spring Security (`@PreAuthorize`).

### Manajemen Pengguna
* Pengguna dapat mengganti password sendiri.
* Admin dapat melihat daftar semua pengguna.
* Admin dapat menghapus akun pengguna (selain Admin).

### Alur Pengajuan Surat
* Mahasiswa dapat membuat pengajuan SKM baru.
* Mahasiswa dapat melihat riwayat pengajuan miliknya.
* Staf Kemahasiswaan dapat melihat semua pengajuan yang masuk.
* Staf Kemahasiswaan dapat menyetujui (SELESAI) atau menolak (DITOLAK) pengajuan.

### Manajemen Profil
* Mahasiswa dapat melihat dan mengedit detail profilnya (Nama, NIM, Kelas).
* Staf Kemahasiswaan dapat melihat dan mengedit detail profilnya (Nama, NIP).

### (Otomatis) Pembuatan Akun Admin
* Akun admin default (`admin@stis.ac.id`) dibuat secara otomatis saat aplikasi pertama kali dijalankan.

---

## 💻 Teknologi yang Digunakan

* **Backend:** Java, Spring Boot 3.x
* **Database:** MySQL
* **Akses Data:** Spring Data JPA, Hibernate
* **Keamanan:** Spring Security 6.x, JWT (jjwt library)
* **Validasi:** Jakarta Bean Validation (Hibernate Validator)
* **API Documentation:** Springdoc OpenAPI (Swagger UI)
* **Build Tool:** Maven
* **Utilities:** Lombok

---

## 🚀 Memulai Aplikasi

### Prasyarat
* Java Development Kit (JDK) 17 atau lebih baru.
* Apache Maven 3.6 atau lebih baru.
* Server Database MySQL yang sedang berjalan.

### Instalasi & Konfigurasi

1.  **Clone Repository:**
    ```bash
    git clone [git@git.stis.ac.id:222313244/222313244_3si1_uts.git]
    cd [NAMA_FOLDER_PROYEK]
    ```

2.  **Konfigurasi Database:**
    * Buat database baru di MySQL dengan nama `uts_ppk_skm`. 
    * import file database yang sudah disediakan
    * Buka file `src/main/resources/application.properties`.
    * Sesuaikan nilai `spring.datasource.url`, `spring.datasource.username`, dan `spring.datasource.password` dengan konfigurasi MySQL Anda.
        ```properties
        spring.datasource.url=jdbc:mysql://localhost:3306/uts_ppk_skm
        spring.datasource.username=root
        spring.datasource.password=password_anda
        ```

3.  **Build Aplikasi:**
    ```bash
    mvn clean install
    ```

4.  **Jalankan Aplikasi:**
    ```bash
    mvn spring-boot:run
    ```
    Atau jalankan dari IDE Anda (misal: IntelliJ IDEA). Aplikasi akan berjalan di `http://localhost:8080`.

---

## 📚 Dokumentasi API

Dokumentasi API interaktif tersedia menggunakan Swagger UI. Setelah aplikasi berjalan, akses URL berikut di browser Anda:

`http://localhost:8080/docs/swagger-ui`

---

## 👤 Peran (Roles) & Hak Akses

* **MAHASISWA:** Dapat mendaftar, login, melihat/mengedit profil sendiri, membuat pengajuan, melihat riwayat pengajuan sendiri, ganti password.
* **KEMAHASISWAAN:** Dapat login, melihat/mengedit profil sendiri, melihat semua pengajuan, mengubah status pengajuan, ganti password.
* **ADMIN:** Dapat login, melihat semua pengguna, menghapus pengguna (non-admin), melihat semua pengajuan, ganti password.

---

## 🔑 Akun Admin Default

Saat aplikasi dijalankan pertama kali, akun admin default akan dibuat secara otomatis:

* **Email:** `admin@stis.ac.id`
* **Password:** `admin123`