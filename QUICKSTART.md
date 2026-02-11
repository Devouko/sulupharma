# Quick Start Guide - SuluFirm

## 🚀 Getting Started in 5 Minutes

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17 or later
- Android SDK 34
- Git

### Step 1: Clone & Open
```bash
git clone <repository-url>
cd EcommerceAndroidApp-main
```
Open the project in Android Studio.

### Step 2: Sync Gradle
Click "Sync Now" when prompted, or:
```
File → Sync Project with Gradle Files
```

### Step 3: Update API URL
Navigate to:
```
app/src/main/java/com/sulufirm/ecommerce/di/NetworkModule.kt
```
Update the BASE_URL:
```kotlin
private const val BASE_URL = "https://your-api-url.com/api/"
```

### Step 4: Run the App
1. Connect device or start emulator
2. Click Run (▶️) or press Shift+F10
3. Select your device
4. Wait for build to complete

## 📁 Project Structure Quick Reference

```
app/src/main/java/com/sulufirm/ecommerce/
├── domain/              # Business logic (no Android deps)
│   ├── model/          # Business entities
│   ├── repository/     # Repository contracts
│   └── usecase/        # Business operations
├── data/               # Data management
│   ├── local/         # Room database
│   ├── remote/        # API services
│   └── repository/    # Repository implementations
├── presentation/       # UI layer
│   ├── ui/           # Activities & Fragments
│   ├── viewmodel/    # State management
│   └── theme/        # Material 3 theme
├── di/                # Dependency injection
└── core/              # Utilities & helpers
```

## 🔧 Common Tasks

### Add a New Feature
1. Create domain model in `domain/model/`
2. Define repository interface in `domain/repository/`
3. Create use case in `domain/usecase/`
4. Implement repository in `data/repository/`
5. Create ViewModel in `presentation/viewmodel/`
6. Build UI in `presentation/ui/`

### Add a New API Endpoint
1. Add method to `ApiService.kt`
2. Create DTO in `data/remote/dto/`
3. Add mapper function
4. Update repository implementation

### Add a New Database Table
1. Create entity in `data/local/Entities.kt`
2. Create DAO in `data/local/Daos.kt`
3. Update database version in `SuluFirmDatabase.kt`
4. Add migration if needed

## 🎨 Customization

### Change App Name
```xml
<!-- app/src/main/res/values/strings.xml -->
<string name="app_name">Your App Name</string>
```

### Change Colors
```kotlin
// app/src/main/java/com/sulufirm/ecommerce/presentation/ui/theme/Color.kt
val Primary = Color(0xFFYourColor)
```

### Change App Icon
Replace files in:
```
app/src/main/res/drawable/app_icon.png
app/src/main/res/mipmap-*/ic_launcher.webp
```

## 🐛 Troubleshooting

### Build Fails
```bash
# Clean and rebuild
./gradlew clean
./gradlew build
```

### Hilt Errors
Ensure all activities/fragments have `@AndroidEntryPoint`
Ensure ViewModels have `@HiltViewModel`

### Room Migration Issues
```kotlin
// For development, use fallback:
.fallbackToDestructiveMigration()
```

### API Connection Issues
1. Check BASE_URL in NetworkModule
2. Verify internet permission in AndroidManifest
3. Check device/emulator internet connection

## 📚 Learn More

- [ARCHITECTURE.md](ARCHITECTURE.md) - Detailed architecture
- [MIGRATION.md](MIGRATION.md) - Migration guide
- [BUILD_CONFIG.md](BUILD_CONFIG.md) - Build configuration

## 🔑 Key Files

| File | Purpose |
|------|---------|
| `SuluFirmApp.kt` | Application class with Hilt |
| `NetworkModule.kt` | API configuration |
| `DatabaseModule.kt` | Database configuration |
| `RepositoryModule.kt` | Repository bindings |
| `UiState.kt` | State management pattern |

## 💡 Tips

1. **Use StateFlow**: Observe UI state reactively
2. **Follow Clean Architecture**: Keep layers separate
3. **Write Tests**: Start with domain layer
4. **Use Hilt**: Let DI handle dependencies
5. **Offline First**: Cache data in Room

## 🎯 Next Steps

1. ✅ Set up project
2. ✅ Update API URL
3. ⬜ Implement authentication UI
4. ⬜ Add product listing
5. ⬜ Implement cart functionality
6. ⬜ Add order management
7. ⬜ Write unit tests
8. ⬜ Add UI tests

## 📞 Support

For issues or questions:
1. Check documentation files
2. Review architecture diagrams
3. Examine example code
4. Create an issue on GitHub

---

**Happy Coding! 🎉**
