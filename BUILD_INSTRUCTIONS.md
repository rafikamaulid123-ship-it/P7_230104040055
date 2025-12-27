# 🔧 Build & Run Instructions

## ⚠️ Important: Build di Android Studio

Karena command line Gradle menggunakan JDK 25 (yang incompatible), **build HARUS dilakukan di Android Studio**.

## 📋 Steps untuk Build & Run:

### 1. **Sync Gradle di Android Studio**

Setelah file `build.gradle.kts` ter-update (compileSdk = 36), lakukan:

```
File → Sync Project with Gradle Files
```

Atau klik icon 🐘 "Sync Project with Gradle Files" di toolbar.

### 2. **Verify JDK Setting**

Pastikan Android Studio menggunakan JDK 17:

```
File → Settings → Build, Execution, Deployment → Build Tools → Gradle
→ Gradle JDK: Pilih JDK 17 atau "Embedded JDK"
```

### 3. **Clean & Rebuild**

Di Android Studio:

```
Build → Clean Project
Build → Rebuild Project
```

### 4. **Run Application**

```
Run → Run 'app'  (atau tekan Shift+F10)
```

Pilih emulator atau physical device.

## ✅ Verify Installation

Aplikasi akan terbuka dengan **Login Screen** (gradient purple-pink-orange).

### Testing Checklist:

1. ✅ **Login Screen**: 
   - Gradient background tampil
   - Input email & password
   - Klik "Sign In" → Navigate ke Home

2. ✅ **Home Screen**:
   - Stats cards tampil (Total Views, Engagement)
   - Quick Actions grid (6 items)
   - Bottom navigation (Home, Profile, Settings)

3. ✅ **Profile Screen**:
   - Profile picture & stats (Posts, Followers, Following)
   - About section
   - Posts grid

4. ✅ **Settings Screen**:
   - **Toggle Dark Mode** 🌓
   - Semua sections tampil
   - Dark mode apply ke semua screens

5. ✅ **Navigation**:
   - Bottom nav berfungsi
   - Switch between screens

## 🎨 Testing Dark Mode

1. Buka **Settings Screen**
2. Toggle **Dark Mode** switch
3. Lihat semua screens berubah ke dark theme
4. Status bar color juga berubah

## 📸 Screenshot & Video

Setelah app berjalan:

### Screenshot (untuk dikumpulkan):
1. Login Screen (Light mode)
2. Home Screen (Light mode)  
3. Profile Screen (Light mode)
4. Settings Screen (Light mode)

Optional: Dark mode versions

### Demo Video (1 menit):
1. Open app → Login screen
2. Navigate: Home → Profile → Settings
3. Toggle Dark Mode ON
4. Show semua screens dalam dark mode
5. Explain: "Aplikasi dengan Material 3, 4 screens modern, dan dark/light mode"

## 🐛 Troubleshooting

### Jika Gradle Sync Gagal:
```
File → Invalidate Caches / Restart → Invalidate and Restart
```

### Jika Build Error muncul:
1. Pastikan Android SDK 36 terinstall:
   ```
   Tools → SDK Manager → SDK Platforms
   → Check "Android 15.0 (V)" atau yang terbaru
   ```

2. Update Android Studio ke versi terbaru jika perlu

### Jika Emulator tidak ada:
```
Tools → Device Manager → Create Device
Pilih: Pixel 6 atau device lain dengan API 34+
```

## 📦 Build APK (Optional)

Untuk build APK:

```
Build → Build Bundle(s) / APK(s) → Build APK(s)
```

APK akan tersimpan di: `app/build/outputs/apk/debug/app-debug.apk`

## ✨ Success Indicators

Build berhasil jika:
- ✅ Gradle sync selesai tanpa error
- ✅ Rebuild project SUCCESS
- ✅ App terbuka di emulator/device
- ✅ Login screen dengan gradient tampil
- ✅ Navigation berfungsi
- ✅ Dark mode toggle berfungsi

## 🚀 Next: Submission

Setelah testing selesai:

1. ✅ Capture 4 screenshots (Login, Home, Profile, Settings)
2. ✅ Record demo video 1 menit
3. ✅ Submit via Google Form yang diberikan dosen

---

**Status**: Build configuration sudah di-update ke compileSdk 36 ✅

**Ready to build in Android Studio!** 🎉
