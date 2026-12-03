
# 🍽️ Resep Anak Kos — PAM Tema 20

Aplikasi resep makanan sederhana untuk anak kos yang dikembangkan menggunakan **Kotlin Multiplatform** dan **Compose Multiplatform** sebagai bagian dari tugas Pengembangan Aplikasi Mobile (PAM).

Proyek ini menargetkan platform Android dan iOS dengan menerapkan konsep pemrograman Kotlin dan arsitektur MVVM.

## 🛠️ Teknologi yang Digunakan

- **Bahasa Pemrograman:** Kotlin
- **UI Framework:** Compose Multiplatform
- **Arsitektur:** Model-View-ViewModel (MVVM)
- **Platform:** Android dan iOS
- **Version Control:** Git dan GitHub

## 📁 Struktur Proyek

```text
pam-tema20-resep-anak-kos/
├── iosApp/
│   └── iosApp/
└── shared/
    └── src/
        ├── commonMain/
        ├── androidMain/
        ├── iosMain/
        └── jvmMain/
```

- `iosApp/` berisi entry point aplikasi iOS dan kode SwiftUI.
- `commonMain/` berisi kode Kotlin yang digunakan bersama oleh berbagai platform.
- `androidMain/`, `iosMain/`, dan `jvmMain/` berisi kode khusus untuk platform masing-masing.

## 👥 Kontributor

| Nama | NIM |
|---|---|
| Aditya Kristian Novalino | 124140079 |
| Galih Sigit Satrio | 124140001 |
| Jhon Kevin Tambun | 124140073 |

---

## 📚 Progres Tugas

### Minggu 1 — Membuat Repository

Membuat repository GitHub sebagai tempat penyimpanan kode sumber dan dokumentasi proyek.

![Progres Minggu 1](https://github.com/user-attachments/assets/48f8f82b-8e04-421a-8901-07b64c47a75d)

### Minggu 2 — Membuat Data Class

Membuat data class untuk merepresentasikan struktur data resep yang digunakan dalam aplikasi.

![Progres Minggu 2](https://github.com/user-attachments/assets/f1c09d52-4126-4ffc-8f06-b8ea241e4d79)

### Minggu 3 — Membuat Layar Laporan

Membuat antarmuka menggunakan Composable, `Modifier`, dan `LazyColumn` untuk menampilkan daftar data pada aplikasi.

![Progres Minggu 3](https://github.com/user-attachments/assets/8290beab-2c51-4da3-b3f6-937f3d4d4b64)

### Minggu 4 — Implementasi MVVM

Mengimplementasikan arsitektur Model-View-ViewModel (MVVM) untuk memisahkan pengelolaan data, logika aplikasi, dan antarmuka pengguna.

#### 1. Kondisi Awal

Tampilan awal formulir sebelum pengguna memasukkan data resep.

![Kondisi Awal](https://github.com/user-attachments/assets/576031c6-0e27-4aa8-8727-2488b267b5bb)

#### 2. Kondisi Pengisian

Tampilan formulir ketika pengguna memasukkan data resep.

![Kondisi Pengisian](https://github.com/user-attachments/assets/53706aa5-6864-436c-bfd5-9623e82a4fa6)

#### 3. Kondisi Akhir

Tampilan setelah pengguna menyelesaikan proses pengisian data resep.

![Kondisi Akhir](https://github.com/user-attachments/assets/8b3e6f02-d7e4-4e7c-8a34-6cb05c9f9f14)

### Minggu 5 — Navigasi Antar Layar

### 1. Tampilan Home.

<img width="720" height="1576" alt="WhatsApp Image 2026-12-01 at 20 22 05" src="https://github.com/user-attachments/assets/3d68f350-d166-4ecd-bd8c-9e9895793a2a" />

### 2. Tampilan Tambah Resep.

<img width="720" height="1576" alt="WhatsApp Image 2026-12-01 at 20 21 24" src="https://github.com/user-attachments/assets/f6a305c8-4d74-48cf-b24a-d23dcd84dd17" />

### 3. Tampilan Detail Resep.

<img width="720" height="1576" alt="WhatsApp Image 2026-12-01 at 20 21 24 (1)" src="https://github.com/user-attachments/assets/0e95da5c-a15a-4d70-b10d-cfa76b2d8e8b" />


## 🎯 Tujuan Proyek

Mengembangkan aplikasi resep makanan yang terstruktur dan mudah digunakan dengan menerapkan konsep pemrograman Kotlin, pengembangan aplikasi multiplatform, pengelolaan data, serta arsitektur MVVM.

## 🎓 Informasi Akademik

- **Mata Kuliah:** Pengembangan Aplikasi Mobile (PAM)
- **Program Studi:** Teknik Informatika
- **Institusi:** Institut Teknologi Sumatera (ITERA)

## Checkpoint Minggu 7: Offline-first

Layar daftar membaca data melalui `Flow` dari SQLDelight. Jaringan hanya digunakan untuk menyegarkan isi database setelah permintaan berhasil, sehingga data tersimpan terakhir tetap tampil saat offline. Isian form tambah resep disimpan otomatis sebagai draf dan dipulihkan saat form dibuka kembali.

File SQLDelight:

- `shared/src/commonMain/sqldelight/com/example/pam_tema20_resep_anak_kos/db/ResepEntity.sq`
- `shared/src/commonMain/sqldelight/com/example/pam_tema20_resep_anak_kos/db/Draf.sq`

Driver dibuat melalui `DriverFactory` expect/actual di `shared/src/commonMain`, `shared/src/androidMain`, dan `shared/src/iosMain`.

Tangkapan layar daftar resep saat mode pesawat (isi setelah pengujian manual):

![Daftar resep saat mode pesawat](docs/screenshots/offline-daftar.png)

## Checkpoint Minggu 8: 

### Perizinan Akses Camera
<img width="385" height="796" alt="WhatsApp Image 2026-12-02 at 20 33 40" src="https://github.com/user-attachments/assets/8ced477d-90f1-447f-9902-6e4a22d85807" />

## Checkpoint Minggu 9: 

### Penggunaan AI dalam sistem rekomendasi Resep
<img width="336" height="717" alt="WhatsApp Image 2026-12-02 at 21 04 05" src="https://github.com/user-attachments/assets/bfa9a491-d86f-4e70-ba79-3f5766a28a93" />

## Checkpoint Minggu 10: Pengujian & Dependency Injection (Koin)

Project ini mengimplementasikan Dependency Injection menggunakan **Koin** (`modulData`, `modulUi`, dan `modulUji`) serta pengujian otomatis yang dijalankan melalui `:shared:desktopTest` tanpa bergantung pada koneksi jaringan asli.

### 1. Implementasi Fake Data Source
- **Fake Sumber Data Utama (Resep):** Menyediakan data resep tiruan di memori beserta properti kontrol gagal untuk menyimulasikan respons sukses maupun error jaringan.
- **Fake Sumber Data Fitur AI (Asisten):** Menyediakan respons tiruan asisten AI beserta properti kontrol gagal untuk menguji penanganan error pada fitur AI.

### 2. Rincian Hasil Pengujian (`:shared:desktopTest`)
Total **15 pengujian** berhasil dijalankan dengan tingkat keberhasilan **100% (0 failures)** dalam waktu **7.969 detik**:

| Kelas Pengujian | Package | Jumlah Test | Durasi | Status | Cakupan Pengujian |
| :--- | :--- | :---: | :---: | :---: | :--- |
| `FormResepUiStateTest` | `com.example.pam_tema20_resep_anak_kos.ui` | 4 | 0.003s | ✅ Passed | Validasi input form, aturan simpan, dan perubahan state UI. |
| `FormResepViewModelTest` | `com.example.pam_tema20_resep_anak_kos.ui` | 3 | 0.028s | ✅ Passed | Alur state `Memuat`, `Berhasil`, dan `Gagal` pada penyimpanan/data resep. |
| `AsistenViewModelTest` | `com.example.pam_tema20_resep_anak_kos.ui` | 3 | 0.500s | ✅ Passed | Pengiriman prompt AI berhasil, penanganan error saat gagal, dan validasi input. |
| `ComposeUiTest` | `com.example.pam_tema20_resep_anak_kos.ui` | 3 | 5.517s | ✅ Passed | Pengujian antarmuka (`runComposeUiTest`) pada Layar Form, Layar Daftar, dan Layar AI. |
| `KoinModuleTest` | `com.example.pam_tema20_resep_anak_kos.ui` | 1 | 0.007s | ✅ Passed | Verifikasi resolusi dependency Koin menggunakan modul uji. |
| `SharedCommonTest` | `com.example.pam_tema20_resep_anak_kos` | 1 | 0.022s | ✅ Passed | Verifikasi dasar modul shared multiplatform. |

![Hasil Uji ] <img width="1600" height="952" alt="WhatsApp Image 2026-12-03 at 21 47 56 (1)" src="https://github.com/user-attachments/assets/9974bc88-009a-46be-acca-6669541857e5" />



### 3. Cara Menjalankan Test
```bash
./gradlew :shared:desktopTest --rerun-tasks
