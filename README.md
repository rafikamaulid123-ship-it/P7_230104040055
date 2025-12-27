# Aplikasi Modern UI Android - Praktikum #7


---

## 📱 Screenshot Aplikasi

### Login Screen
Halaman login dengan gradient background yang cantik seperti Instagram.

![Login Screen](doc/Screenshot%202025-12-26%20135537.png)

---

### Home Screen - Light Mode
Dashboard utama dengan stats cards dan quick actions grid.

![Home Light](doc/Screenshot%202025-12-26%20135551.png)

---

### Home Screen - Dark Mode
Tampilan dashboard dalam mode gelap yang modern.

![Home Dark](doc/Screenshot%202025-12-26%20135607.png)

---

### Profile Screen - Light Mode
Halaman profil dengan layout seperti Instagram, menampilkan stats dan informasi pengguna.

![Profile Light](doc/Screenshot%202025-12-26%20135623.png)

---

### Profile Screen - Dark Mode
Tampilan profil dalam mode gelap.

![Profile Dark](doc/Screenshot%202025-12-26%20135642.png)

---

### Settings Screen - Light Mode
Halaman pengaturan dengan organisasi seperti iOS Settings.

![Settings Light](doc/Screenshot%202025-12-26%20135734.png)

---

### Settings Screen - Dark Mode
Tampilan pengaturan dalam mode gelap dengan toggle dark mode.

![Settings Dark](doc/Screenshot%202025-12-26%20135746.png)

---

## ✨ Fitur Utama

- 🎨 **Material Design 3** - Implementasi lengkap design system
- 🌓 **Dark/Light Mode** - Toggle tema dengan transisi yang smooth
- 🧭 **Navigation** - Navigasi Compose dengan bottom navigation bar
- 📱 **4 Halaman Modern**:
  - **Login**: Gradient background terinspirasi Instagram
  - **Home**: Dashboard dengan stats dan quick actions seperti Spotify/Netflix
  - **Profile**: Layout profil seperti Instagram dengan stats dan posts grid
  - **Settings**: Pengaturan terorganisir seperti iOS/Google Settings
- 🎯 **Komponen Reusable**:
  - AppButton (Primary, Secondary, Outlined, Gradient)
  - AppCard (Standard, Glass, Stats)
  - AppTextField (Outlined, Filled dengan password toggle)
  - AppTopBar (Standard, Gradient, Centered)

---

## 🏗️ Struktur Arsitektur

```
app/
├── components/          # Komponen UI yang dapat digunakan kembali
│   ├── AppButton.kt    # Tombol dengan berbagai variasi
│   ├── AppCard.kt      # Card dengan efek modern
│   ├── AppTextField.kt # Text field dengan validasi
│   └── AppTopBar.kt    # Top app bar dengan variasi
├── ui/
│   ├── screen/         # Halaman-halaman aplikasi
│   │   ├── LoginScreen.kt    # Halaman login
│   │   ├── HomeScreen.kt     # Halaman utama
│   │   ├── ProfileScreen.kt  # Halaman profil
│   │   └── SettingsScreen.kt # Halaman pengaturan
│   └── theme/          # Design system
│       ├── Color.kt    # Palet warna
│       ├── Type.kt     # Tipografi
│       ├── Shape.kt    # Bentuk/Shape
│       └── Theme.kt    # Konfigurasi tema
└── MainActivity.kt     # Activity utama dengan navigasi
```

---

## 🎨 Design System

### Warna
- **Primary**: Indigo (#6366F1) - Warna utama aplikasi
- **Secondary**: Pink (#EC4899) - Warna aksen
- **Tertiary**: Teal (#14B8A6) - Warna pelengkap
- **Gradient**: Purple → Pink → Orange untuk login screen

### Tipografi
Skala tipografi Material 3 lengkap:
- **Display** (Large/Medium/Small) - Untuk heading utama
- **Headline** (Large/Medium/Small) - Untuk section headers
- **Title** (Large/Medium/Small) - Untuk judul card
- **Body** (Large/Medium/Small) - Untuk konten teks
- **Label** (Large/Medium/Small) - Untuk label dan tombol

### Bentuk (Shapes)
- **Small**: 8dp - Untuk chips
- **Medium**: 12dp - Untuk buttons dan text fields
- **Large**: 16dp - Untuk cards
- **Extra Large**: 28dp - Untuk modal

---

## 🚀 Cara Menggunakan

### Prasyarat

- Android Studio Hedgehog atau lebih baru
- JDK 17 atau JDK 21 (direkomendasikan)
- Android SDK 36
- Kotlin 2.0+

### Instalasi

1. **Buka Project di Android Studio**
   ```
   File → Open → Pilih folder project
   ```

2. **Sync Gradle**
   ```
   Klik "Sync Project with Gradle Files" atau icon 🐘
   ```

3. **Clean & Rebuild**
   ```
   Build → Clean Project
   Build → Rebuild Project
   ```

4. **Run Aplikasi**
   ```
   Run → Run 'app' (atau tekan Shift+F10)
   ```

---

## 📦 Dependencies

```kotlin
// Material 3
implementation("androidx.compose.material3:material3")

// Navigation Compose
implementation("androidx.navigation:navigation-compose:2.7.6")

// Material Icons Extended
implementation("androidx.compose.material:material-icons-extended:1.5.4")

// Jetpack Compose
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.ui:ui-graphics")
implementation("androidx.compose.ui:ui-tooling-preview")
```

---

## 🎯 Cara Menggunakan Komponen

### Toggle Dark Mode

```kotlin
// Di Settings Screen
var darkTheme by remember { mutableStateOf(false) }

P7_230104040055Theme(darkTheme = darkTheme) {
    // Konten aplikasi Anda
}
```

### Navigasi Antar Halaman

```kotlin
// Navigasi ke halaman lain
navController.navigate("profile")
navController.navigate("settings")
navController.navigate("home")
```

### Menggunakan Komponen Custom

```kotlin
// Gradient Button
GradientButton(
    text = "Sign In",
    onClick = { /* aksi */ }
)

// App Card
AppCard(onClick = { /* aksi */ }) {
    // Konten card
}

// App TextField dengan password
AppTextField(
    value = password,
    onValueChange = { password = it },
    label = "Password",
    isPassword = true
)
```

---

## 🧪 Testing Aplikasi

### 1. **Test Login Screen**:
   - ✅ Gradient background tampil dengan baik
   - ✅ Form input berfungsi (email, password)
   - ✅ Password toggle show/hide berfungsi
   - ✅ Tombol Sign In navigasi ke Home

### 2. **Test Home Screen**:
   - ✅ Stats cards tampil dengan warna berbeda
   - ✅ Featured content card dapat diklik
   - ✅ Quick actions grid tampil 3x2
   - ✅ Bottom navigation berfungsi

### 3. **Test Profile Screen**:
   - ✅ Profile picture dan info tampil
   - ✅ Stats row tampil (Posts, Followers, Following)
   - ✅ About section dengan icons tampil
   - ✅ Posts grid tampil

### 4. **Test Settings Screen**:
   - ✅ Dark mode toggle berfungsi ⭐
   - ✅ Semua sections terorganisir
   - ✅ Toggle switches berfungsi
   - ✅ Logout button tampil

### 5. **Test Dark/Light Mode**:
   - ✅ Toggle di Settings mengubah tema
   - ✅ Semua screens beradaptasi ke dark mode
   - ✅ Warna berubah konsisten
   - ✅ Text contrast tetap bagus
   - ✅ Status bar color berubah

---

## 📋 Requirements Checklist

Berdasarkan PDF Praktikum #7:

| Requirement | Status | Keterangan |
|------------|--------|------------|
| Material Design 3 | ✅ | Implementasi lengkap MD3 |
| Color Scheme | ✅ | Palet Light & Dark |
| Typography | ✅ | Skala tipografi lengkap |
| Shape System | ✅ | Rounded corners |
| Theme Files | ✅ | Modular & reusable |
| 3 Reusable Components | ✅ | 4 komponen dibuat |
| Login Screen | ✅ | Gradient seperti Instagram |
| Home Screen | ✅ | Dashboard seperti Spotify/Netflix |
| Profile Screen | ✅ | Layout seperti Instagram |
| Settings Screen | ✅ | Seperti iOS/Google Settings |
| Dark/Light Mode | ✅ | Toggle dengan persistence |
| Navigation | ✅ | Compose Navigation |

---

## 🎨 Referensi Design

- **Login**: Instagram gradient login
- **Home**: Spotify dashboard + Netflix grid layout  
- **Profile**: Instagram profile layout
- **Settings**: iOS Settings + Google Settings
- **Material Design**: Google Material 3 guidelines

---

## �‍💻 Developer

**Febi Novia Putri**
- NIM: 230104040055
- Praktikum Mobile Programming #7
- Topik: Material Design 3, Style, Theme, & Modern UI Principles
- Tools: Android Studio, Jetpack Compose
- Dosen: Muhayat, M.IT

---

## 📝 Catatan Penting

- ✅ Semua fitur sudah diimplementasikan sesuai PDF Praktikum #7
- ✅ Code mengikuti Material 3 best practices
- ✅ Komponen modular dan dapat digunakan kembali
- ✅ Theme system fleksibel untuk customization
- ✅ Siap untuk production dengan minor adjustments

### Build Configuration
- **compileSdk**: 36
- **targetSdk**: 36
- **minSdk**: 24
- **Kotlin**: 2.0+
- **Gradle**: 8.13

---

## 📄 Lisensi

Educational Project - Praktikum Mobile Programming

---

## 🙏 Acknowledgments

- Material Design 3 Guidelines
- Jetpack Compose Documentation
- Android Developer Documentation
- Inspirasi design: Instagram, Spotify, Netflix, Google


---

**⚡ Quick Start**: Buka project di Android Studio → Sync Gradle → Run App

**🎯 Tujuan**: Aplikasi Android modern dengan Material 3 design system dan dukungan dark/light mode.

