# 🛍️ SuluFirm - Modern E-Commerce Android App

[![Kotlin](https://img.shields.io/badge/Kotlin-1.9.0-blue.svg)](https://kotlinlang.org)
[![Android](https://img.shields.io/badge/Android-24%2B-green.svg)](https://developer.android.com)
[![Architecture](https://img.shields.io/badge/Architecture-Clean-orange.svg)](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

A modern, production-ready e-commerce Android application built with **Clean Architecture** and the latest Android development best practices.

## ✨ Features

- 🏗️ **Clean Architecture** - Domain, Data, Presentation layers
- 💉 **Hilt** - Dependency injection
- 🗄️ **Room** - Offline-first local database
- 🌐 **Retrofit** - REST API integration
- ⚡ **Coroutines & Flow** - Reactive async programming
- 🎨 **Material 3** - Modern UI design
- 🚀 **Jetpack Compose** - Declarative UI
- 📱 **MVVM** - Architecture pattern with StateFlow

## 🏗️ Architecture

```
┌─────────────────────────────────────┐
│      Presentation Layer             │
│   (UI, ViewModels, Compose)         │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│       Domain Layer                  │
│  (Use Cases, Models, Interfaces)    │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│        Data Layer                   │
│  (Repositories, Room, Retrofit)     │
└─────────────────────────────────────┘
```

## 🛠️ Tech Stack

- **Language**: Kotlin 1.9.0
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **DI**: Hilt 2.48
- **Database**: Room 2.6.1
- **Networking**: Retrofit 2.9.0 + OkHttp
- **Async**: Coroutines 1.7.3
- **UI**: Jetpack Compose + Material 3
- **Architecture**: MVVM + Clean Architecture

## 📦 Project Structure

```
com.sulufirm.ecommerce/
├── domain/              # Business logic
│   ├── model/          # Entities
│   ├── repository/     # Interfaces
│   └── usecase/        # Use cases
├── data/               # Data sources
│   ├── local/         # Room database
│   ├── remote/        # API services
│   └── repository/    # Implementations
├── presentation/       # UI layer
│   ├── ui/           # Activities/Compose
│   ├── viewmodel/    # ViewModels
│   └── theme/        # Material theme
├── di/                # Dependency injection
└── core/              # Utilities
```

## 🚀 Quick Start

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17+
- Android SDK 34

### Setup

1. **Clone the repository**
```bash
git clone https://github.com/yourusername/sulufirm.git
cd sulufirm
```

2. **Open in Android Studio**
```
File → Open → Select project folder
```

3. **Update API URL**
```kotlin
// di/NetworkModule.kt
private const val BASE_URL = "https://your-api-url.com/api/"
```

4. **Sync & Run**
```
Click "Sync Now" → Run ▶️
```

## 📚 Documentation

- [📖 Quick Start Guide](QUICKSTART.md)
- [🏗️ Architecture Details](ARCHITECTURE.md)
- [🔄 Migration Guide](MIGRATION.md)
- [🔧 Build Configuration](BUILD_CONFIG.md)
- [📝 Changelog](CHANGELOG.md)

## 🎯 Key Components

### Domain Layer
- **Models**: Product, User, Category, CartItem
- **Repositories**: Interfaces for data operations
- **Use Cases**: Business logic encapsulation

### Data Layer
- **Room Database**: Offline-first caching
- **Retrofit API**: REST client
- **Repositories**: Data source implementations

### Presentation Layer
- **ViewModels**: State management with StateFlow
- **Activities**: Hilt-injected UI components
- **Theme**: Material 3 design system

## 🧪 Testing

```bash
# Unit tests
./gradlew test

# Instrumented tests
./gradlew connectedAndroidTest
```

## 🔐 Security

- ✅ ProGuard rules configured
- ✅ No hardcoded credentials
- ✅ Secure API communication
- ✅ Token-based authentication

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🤝 Contributing

Contributions are welcome! Please read [CONTRIBUTING.md](CONTRIBUTING.md) for details.

## 👥 Authors

- **SuluFirm Team** - *Initial work*

## 🙏 Acknowledgments

- Clean Architecture by Robert C. Martin
- Android Architecture Components
- Material Design 3

---

**Built with ❤️ using Clean Architecture**
