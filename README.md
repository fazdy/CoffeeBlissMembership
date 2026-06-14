# ☕ Coffee Bliss Membership

> Aplikasi **kartu member digital** berbasis Android untuk coffee shop *Coffee Bliss*. Pelanggan dapat mendaftar sebagai member, mengumpulkan poin di setiap transaksi, menampilkan kartu member digital beserta **QR Code**, melihat riwayat transaksi, dan menukarkan poin dengan hadiah (*reward*).

![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)
![Language](https://img.shields.io/badge/Language-Kotlin-7F52FF?logo=kotlin&logoColor=white)
![UI](https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4?logo=jetpackcompose&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-MVVM-orange)
![Database](https://img.shields.io/badge/Database-Room-green)

Mini Project — Mata Kuliah **Pemrograman Perangkat Bergerak (PPB)**.

---

## 📖 Tentang Proyek

Coffee shop *Coffee Bliss* sebelumnya menggunakan kartu member fisik yang mudah hilang, sulit diperbarui, memerlukan biaya cetak, dan tidak dapat menampilkan riwayat transaksi. Aplikasi ini hadir sebagai solusi digital yang lebih praktis, modern, dan terintegrasi.

Seluruh data disimpan **secara lokal** menggunakan Room Database (tanpa server/cloud), sehingga aplikasi tetap dapat berjalan offline.

## ✨ Fitur

- **Registrasi Member** — mendaftarkan member baru (Nama, Email, No HP) dengan validasi input.
- **Daftar Member** — menampilkan seluruh member dan total jumlah member secara real-time.
- **Kartu Member Digital** — menampilkan identitas member, status (Silver/Gold/Platinum), total poin, dan **QR Code**.
- **Tambah Transaksi** — mencatat nominal pembelian dengan perhitungan poin otomatis (**Rp10.000 = 1 Poin**).
- **Riwayat Transaksi** — daftar transaksi member terurut dari yang terbaru.
- **Redeem Reward** — menukar poin dengan hadiah; gagal bila poin tidak mencukupi.

### 🎁 Daftar Reward

| Reward | Poin |
|---|---|
| Espresso | 50 |
| Cappuccino | 100 |
| Latte Gratis | 150 |

### 🏅 Status Member

| Status | Poin |
|---|---|
| Silver | < 100 |
| Gold | 100 – 299 |
| Platinum | ≥ 300 |

## 🛠️ Teknologi

| Komponen | Teknologi |
|---|---|
| Bahasa | Kotlin 2.2.10 |
| UI | Jetpack Compose + Material 3 |
| Navigasi | Navigation Compose |
| Basis Data | Room 2.7.1 (KSP 2.3.2) |
| State | StateFlow + ViewModel |
| Arsitektur | MVVM + Repository Pattern |
| QR Code | ZXing (`com.google.zxing:core`) |
| Build | AGP 9.2.1 · Gradle Version Catalog |

## 🏗️ Arsitektur

Aplikasi menerapkan pola **MVVM** dengan aliran data satu arah:

```
UI (Composable Screens)
        │  observe StateFlow / panggil aksi
ViewModel (business logic, StateFlow)
        │
Repository (single source of truth)
        │
Room Database (Members & Transactions)
```

## 📁 Struktur Proyek

```
com.coffeebliss.membership
├── CoffeeBlissApp.kt          # Application class (DI sederhana)
├── MainActivity.kt
├── data
│   ├── local
│   │   ├── entity             # Member, Transaction
│   │   ├── dao                # MemberDao, TransactionDao
│   │   └── AppDatabase.kt
│   └── repository
│       └── CoffeeBlissRepository.kt
└── ui
    ├── theme                  # Color, Type, Theme
    ├── navigation             # Screen, AppNavigation
    ├── viewmodel              # Home, AddMember, MemberDetail + Factory
    ├── components             # QrCodeGenerator
    └── screens                # Splash, Home, AddMember, MemberCard,
                               # Transaction, Reward
```

## 🚀 Cara Menjalankan

**Prasyarat:** Android Studio (disarankan versi terbaru), JDK 17, Android SDK 35.

```bash
# 1. Clone repository
git clone https://github.com/fazdy/CoffeeBlissMembership.git
cd CoffeeBlissMembership

# 2. Build APK debug
./gradlew clean assembleDebug
```

Atau buka folder proyek di Android Studio, tunggu *Gradle sync* selesai, lalu tekan **Run ▶**.

APK hasil build berada di: `app/build/outputs/apk/debug/app-debug.apk`

## 📱 Alur Penggunaan

1. Buka aplikasi → Splash Screen.
2. Tambah member baru lewat tombol **Add Member**.
3. Pilih member untuk melihat **kartu digital + QR Code**.
4. Tambah transaksi → poin bertambah otomatis.
5. Lihat **riwayat transaksi**.
6. Tukar poin di halaman **Redeem Reward**.

## 📸 Tangkapan Layar

> Tambahkan screenshot di sini, mis. simpan ke folder `screenshots/` lalu sisipkan:
>
> `![Home](screenshots/home.png)` · `![Member Card](screenshots/card.png)` · `![Reward](screenshots/reward.png)`

## 👤 Penulis

**Faizal Aldy Armiriawan**
NRP 5025231266 · Kelas PPB - C · Teknik Informatika

## 📄 Lisensi

Proyek ini dilisensikan di bawah [MIT License](LICENSE).
