# Build Configuration

## Gradle Configuration

### Project-level build.gradle.kts
- Android Gradle Plugin: 8.2.1
- Kotlin: 1.9.0
- Hilt: 2.48

### App-level build.gradle.kts

#### Application ID
- **Old**: com.example.pharmaecomapp
- **New**: com.sulufirm.ecommerce

#### SDK Versions
- compileSdk: 34
- minSdk: 24
- targetSdk: 34

#### Build Features
- ViewBinding: Enabled
- DataBinding: Enabled
- Compose: Enabled

## Dependencies

### Core Android
- androidx.core:core-ktx:1.13.1
- androidx.appcompat:appcompat:1.7.0
- com.google.android.material:material:1.12.0

### Architecture Components
- androidx.lifecycle:lifecycle-runtime-ktx:2.8.4
- androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.4
- androidx.lifecycle:lifecycle-livedata-ktx:2.8.4

### Dependency Injection
- com.google.dagger:hilt-android:2.48
- com.google.dagger:hilt-compiler:2.48 (kapt)

### Networking
- com.squareup.retrofit2:retrofit:2.9.0
- com.squareup.retrofit2:converter-gson:2.9.0
- com.squareup.okhttp3:logging-interceptor:4.11.0

### Database
- androidx.room:room-runtime:2.6.1
- androidx.room:room-ktx:2.6.1
- androidx.room:room-compiler:2.6.1 (kapt)

### Coroutines
- org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3
- org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3

### UI
- androidx.compose.ui:ui
- androidx.compose.material3:material3
- com.github.bumptech.glide:glide:4.16.0
- com.facebook.shimmer:shimmer:0.5.0
- com.github.ibrahimsn98:SmoothBottomBar:1.7.9

### Navigation
- androidx.navigation:navigation-fragment-ktx:2.7.7
- androidx.navigation:navigation-ui-ktx:2.7.7

## ProGuard Rules

Add these rules to proguard-rules.pro for release builds:

```proguard
# Retrofit
-keepattributes Signature, InnerClasses, EnclosingMethod
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations
-keepclassmembers,allowshrinking,allowobfuscation interface * {
    @retrofit2.http.* <methods>;
}

# Gson
-keepattributes Signature
-keepattributes *Annotation*
-keep class com.sulufirm.ecommerce.data.remote.dto.** { *; }

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-dontwarn androidx.room.paging.**

# Hilt
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-keep class * extends dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper
```

## Build Variants

### Debug
- Debuggable: true
- Minify: false
- Logging: Enabled

### Release
- Debuggable: false
- Minify: true
- Shrink Resources: true
- ProGuard: Enabled

## Signing Configuration

For release builds, configure signing in local.properties:

```properties
RELEASE_STORE_FILE=path/to/keystore.jks
RELEASE_STORE_PASSWORD=your_store_password
RELEASE_KEY_ALIAS=your_key_alias
RELEASE_KEY_PASSWORD=your_key_password
```
