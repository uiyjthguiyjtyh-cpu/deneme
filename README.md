# Sadece Biz - Couples App

A romantic couples application built with Android Java that provides secure pairing and authentication features.

## Features

### Current Features (Phase 1)
- **QR Code Pairing**: Secure device pairing using QR code scanning
- **Biometric Authentication**: Fingerprint/face recognition for secure login
- **Modern UI**: Clean and intuitive interface design

### Planned Features
- **Daily Love Notes**: Scheduled notifications with WorkManager
- **AR Star System**: Augmented reality features for romantic gestures
- **Love Quiz Game**: Interactive quiz for couples
- **Secret Messaging**: Encrypted messaging between partners

## Project Structure

```
app/
├── src/main/
│   ├── java/com/example/sadecebiz/
│   │   ├── GirisActivity.java      # Login and pairing screen
│   │   └── AnaActivity.java        # Main activity after authentication
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_giris.xml  # Login screen layout
│   │   │   └── activity_ana.xml    # Main screen layout
│   │   └── values/
│   │       ├── strings.xml         # String resources
│   │       ├── colors.xml          # Color definitions
│   │       └── themes.xml          # App themes
│   └── AndroidManifest.xml         # App configuration and permissions
└── build.gradle                    # Dependencies and build configuration
```

## Dependencies

- **AndroidX Biometric**: For fingerprint/face authentication
- **ZXing Android Embedded**: For QR code scanning
- **Material Design**: For modern UI components
- **AndroidX Libraries**: Core Android support libraries

## Setup Instructions

1. Open the project in Android Studio
2. Sync Gradle files
3. Build and run on Android device (API 24+)
4. Grant camera and biometric permissions when prompted

## Usage

1. **Pairing**: Tap "QR Kod ile Eşleştir" and scan the QR code "SIFRELE123"
2. **Login**: After successful pairing, tap "Eşleştirilmişsen Devam Et" and use biometric authentication
3. **Main Screen**: Access the main app features after successful authentication

## Technical Details

- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 34 (Android 14)
- **Language**: Java
- **Architecture**: Standard Android Activities

## Next Phase

The next development phase will focus on implementing the daily love notes feature with WorkManager for scheduled notifications.