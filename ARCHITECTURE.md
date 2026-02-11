# SuluFirm Architecture Documentation

## Clean Architecture Overview

```
┌─────────────────────────────────────────────────────────────┐
│                     PRESENTATION LAYER                       │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │  Activities  │  │  Fragments   │  │   Compose    │      │
│  └──────┬───────┘  └──────┬───────┘  └──────┬───────┘      │
│         │                  │                  │              │
│         └──────────────────┼──────────────────┘              │
│                            │                                 │
│                    ┌───────▼────────┐                        │
│                    │   ViewModels   │                        │
│                    │   (StateFlow)  │                        │
│                    └───────┬────────┘                        │
└────────────────────────────┼──────────────────────────────────┘
                             │
                             │ Use Cases
                             │
┌────────────────────────────▼──────────────────────────────────┐
│                       DOMAIN LAYER                            │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐       │
│  │   Models     │  │  Use Cases   │  │ Repositories │       │
│  │  (Entities)  │  │  (Business)  │  │ (Interfaces) │       │
│  └──────────────┘  └──────────────┘  └──────┬───────┘       │
└─────────────────────────────────────────────┼─────────────────┘
                                              │
                                              │ Implementation
                                              │
┌─────────────────────────────────────────────▼─────────────────┐
│                        DATA LAYER                             │
│  ┌──────────────────────────────────────────────────────┐    │
│  │           Repository Implementations                  │    │
│  └────────────────┬─────────────────┬───────────────────┘    │
│                   │                 │                         │
│         ┌─────────▼────────┐  ┌────▼──────────┐             │
│         │   Local (Room)   │  │ Remote (API)  │             │
│         │  ┌────────────┐  │  │ ┌───────────┐ │             │
│         │  │    DAOs    │  │  │ │  Retrofit │ │             │
│         │  ├────────────┤  │  │ ├───────────┤ │             │
│         │  │  Entities  │  │  │ │   DTOs    │ │             │
│         │  └────────────┘  │  │ └───────────┘ │             │
│         └──────────────────┘  └───────────────┘             │
└───────────────────────────────────────────────────────────────┘
```

## Layer Responsibilities

### 1. Presentation Layer
**Purpose**: Handle UI and user interactions

**Components**:
- **Activities/Fragments**: Android UI components
- **Compose**: Declarative UI
- **ViewModels**: UI state management
- **Theme**: Material 3 design system

**Rules**:
- No business logic
- Observe ViewModels via StateFlow
- Handle UI events
- Display data from ViewModels

### 2. Domain Layer
**Purpose**: Pure business logic (framework-independent)

**Components**:
- **Models**: Business entities (Product, User, Cart)
- **Use Cases**: Single-responsibility business operations
- **Repository Interfaces**: Data operation contracts

**Rules**:
- No Android dependencies
- Pure Kotlin
- Testable without Android framework
- Single Responsibility Principle

### 3. Data Layer
**Purpose**: Data management and persistence

**Components**:
- **Repository Implementations**: Concrete data operations
- **Local Data Source**: Room database
- **Remote Data Source**: Retrofit API
- **DTOs**: Data transfer objects
- **Mappers**: Convert between layers

**Rules**:
- Implement domain repository interfaces
- Handle data caching
- Manage API calls
- Convert DTOs to domain models

## Data Flow

### Reading Data (Bottom-Up)
```
API/Database → Repository → Use Case → ViewModel → UI
```

### Writing Data (Top-Down)
```
UI → ViewModel → Use Case → Repository → API/Database
```

## Dependency Injection (Hilt)

```
┌─────────────────────────────────────────┐
│         Application Component           │
│              (Singleton)                │
├─────────────────────────────────────────┤
│  NetworkModule                          │
│  - Retrofit                             │
│  - OkHttpClient                         │
│  - ApiService                           │
├─────────────────────────────────────────┤
│  DatabaseModule                         │
│  - Room Database                        │
│  - DAOs                                 │
├─────────────────────────────────────────┤
│  RepositoryModule                       │
│  - Repository Implementations           │
└─────────────────────────────────────────┘
         │
         ├──► ViewModels (Injected)
         ├──► Use Cases (Injected)
         └──► Repositories (Injected)
```

## State Management

### UiState Pattern
```kotlin
sealed class UiState<out T> {
    object Idle : UiState<Nothing>()
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}
```

### ViewModel Flow
```
User Action → ViewModel → Use Case → Repository
                ↓
         Update StateFlow
                ↓
         UI Observes & Reacts
```

## Key Design Patterns

1. **Repository Pattern**: Abstract data sources
2. **Use Case Pattern**: Encapsulate business logic
3. **MVVM**: Separate UI from business logic
4. **Dependency Injection**: Loose coupling
5. **Observer Pattern**: Reactive UI updates
6. **Factory Pattern**: Object creation (Hilt)
7. **Mapper Pattern**: Layer-to-layer conversion

## Benefits

### Testability
- Domain layer: Pure unit tests
- Data layer: Mock API/Database
- Presentation: Mock ViewModels

### Maintainability
- Clear separation of concerns
- Easy to locate and fix bugs
- Modular structure

### Scalability
- Add features without affecting existing code
- Easy to add new data sources
- Flexible architecture

### Reusability
- Use Cases can be shared
- Repository implementations swappable
- ViewModels reusable across screens

## Testing Strategy

```
┌─────────────────────────────────────────┐
│  Unit Tests (Domain Layer)              │
│  - Use Cases                            │
│  - Business Logic                       │
├─────────────────────────────────────────┤
│  Integration Tests (Data Layer)         │
│  - Repository Implementations           │
│  - Database Operations                  │
│  - API Calls (Mocked)                   │
├─────────────────────────────────────────┤
│  UI Tests (Presentation Layer)          │
│  - ViewModels (Mocked Use Cases)        │
│  - Compose UI Tests                     │
│  - Espresso Tests                       │
└─────────────────────────────────────────┘
```

## Best Practices

1. **Single Responsibility**: Each class has one job
2. **Dependency Inversion**: Depend on abstractions
3. **Interface Segregation**: Small, focused interfaces
4. **Open/Closed**: Open for extension, closed for modification
5. **DRY**: Don't Repeat Yourself
6. **KISS**: Keep It Simple, Stupid
7. **YAGNI**: You Aren't Gonna Need It

## Migration Path

For existing code:
1. Create domain models
2. Define repository interfaces
3. Create use cases
4. Implement repositories
5. Update ViewModels to use use cases
6. Refactor UI to observe StateFlow

---

**Architecture Version**: 1.0
**Last Updated**: 2024
**Framework**: Android + Kotlin + Jetpack
