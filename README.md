# Sadece Biz - Çiftler İçin Özel Uygulama

## 📱 Proje Açıklaması
"Sadece Biz", çiftlerin özel anlarını paylaşabileceği, güvenli ve romantik bir Android uygulamasıdır.

## 🏗️ Proje Yapısı
```
/workspace/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/sadecebiz/
│   │       │   ├── GirisActivity.java       # Giriş ve eşleştirme ekranı
│   │       │   └── AnaActivity.java         # Ana ekran
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_giris.xml   # Giriş ekranı tasarımı
│   │       │   │   └── activity_ana.xml     # Ana ekran tasarımı
│   │       │   └── values/
│   │       │       ├── strings.xml          # Metin kaynakları
│   │       │       └── colors.xml           # Renk tanımları
│   │       └── AndroidManifest.xml          # Uygulama manifest dosyası
│   └── build.gradle                         # Modül bağımlılıkları
├── build.gradle                             # Proje yapılandırması
└── settings.gradle                          # Proje ayarları
```

## ✅ Tamamlanan Özellikler

### 1. Giriş ve Eşleştirme Modülü
- ✅ **QR Kod Tarama**: Çiftlerin birbirlerine eşleşebilmesi için QR kod okuyucu
- ✅ **Biyometrik Kimlik Doğrulama**: Parmak izi ile güvenli giriş
- ✅ **Giriş Ekranı (GirisActivity)**:
  - QR kod tarayıcı butonu
  - Eşleştikten sonra devam etme butonu
  - Eşleşme kontrolü (QR kod: "SIFRELE123")
- ✅ **Ana Ekran (AnaActivity)**: Başarılı giriş sonrası karşılama ekranı

## 🔧 Teknik Detaylar

### Kullanılan Teknolojiler
- **Dil**: Java
- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 34
- **Paket Adı**: com.example.sadecebiz

### Bağımlılıklar
```gradle
- androidx.biometric:biometric:1.1.0           # Biyometrik kimlik doğrulama
- com.journeyapps:zxing-android-embedded:4.3.0 # QR kod okuma
- androidx.appcompat:appcompat:1.6.1
- com.google.android.material:material:1.9.0
- androidx.constraintlayout:constraintlayout:2.1.4
```

### İzinler
- `VIBRATE` - Geri bildirim titreşimi için
- `USE_BIOMETRIC` - Parmak izi doğrulama için
- `CAMERA` - QR kod tarama için

## 🎯 Özellik Özeti

### GirisActivity
1. **QR Kod Tarama**
   - ZXing kütüphanesi kullanılarak QR kod okuma
   - Doğru kod: "SIFRELE123"
   - Başarılı eşleşme bildirimi

2. **Biyometrik Giriş**
   - Sadece eşleşmiş kullanıcılar için aktif
   - Parmak izi ile kimlik doğrulama
   - Başarılı giriş sonrası AnaActivity'ye yönlendirme

### AnaActivity
- Hoş geldin ekranı
- Gelecek özellikler için temel yapı

## 🚀 Sonraki Adımlar

### Planlanmış Özellikler
1. **Günlük Aşk Notları** (WorkManager ile zamanlanmış bildirimler)
2. **AR Yıldız Sistemi** (ARCore entegrasyonu)
3. **Aşk Quiz Oyunu**
4. **Gizli Mesajlaşma Sistemi**

## 📋 Geliştirme Durumu
- [x] Proje yapısı oluşturuldu
- [x] Giriş ve eşleştirme modülü tamamlandı
- [ ] Günlük aşk notları modülü
- [ ] AR yıldız sistemi
- [ ] Quiz oyunu
- [ ] Mesajlaşma sistemi

## 🔨 Derleme ve Çalıştırma

```bash
# Projeyi derleyin
./gradlew build

# Uygulamayı cihaza yükleyin
./gradlew installDebug

# Veya Android Studio'da açın ve Run'a basın
```

## 📝 Notlar
- QR kod eşleştirme için test kodu: **SIFRELE123**
- Biyometrik kimlik doğrulama için cihazda parmak izi kayıtlı olmalıdır
- Kamera izni çalışma zamanında otomatik olarak istenir

---
**Geliştirici**: Mobil Programlama Projesi  
**Versiyon**: 1.0  
**Branch**: cursor/setup-login-and-pairing-screen-5f43
