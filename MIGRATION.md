# Migration Guide: PharmaEcomApp → SuluFirm

## Overview
This document outlines the migration from the old structure to the new Clean Architecture implementation.

## Key Changes

### 1. Package Structure
**Old**: `com.example.pharmaecomapp`
**New**: `com.sulufirm.ecommerce`

### 2. Architecture Layers

#### Domain Layer (NEW)
- Pure business logic
- No Android dependencies
- Models, Repositories (interfaces), Use Cases

#### Data Layer (REFACTORED)
- Repository implementations
- Room database for local storage
- Retrofit for remote API calls
- DTOs for API communication

#### Presentation Layer (REFACTORED)
- ViewModels with StateFlow
- Hilt dependency injection
- Material 3 UI components

### 3. Dependency Injection
**Old**: Manual instantiation
**New**: Hilt for automatic DI

### 4. Database
**Old**: No local database
**New**: Room database for offline-first architecture

### 5. State Management
**Old**: LiveData
**New**: StateFlow with sealed UiState classes

## Migration Steps for Existing Code

### Step 1: Update Package References
Replace all imports from `com.example.pharmaecomapp` to `com.sulufirm.ecommerce`

### Step 2: Migrate Activities
1. Add `@AndroidEntryPoint` annotation
2. Inject ViewModels using `by viewModels()`
3. Collect StateFlow instead of observing LiveData

### Step 3: Migrate ViewModels
1. Add `@HiltViewModel` annotation
2. Use `@Inject constructor()`
3. Replace LiveData with StateFlow
4. Use Use Cases instead of direct repository calls

### Step 4: Create Use Cases
Extract business logic from ViewModels into dedicated Use Case classes

### Step 5: Update Repositories
Implement domain repository interfaces in data layer

## Code Examples

### Old ViewModel
```kotlin
class ProductViewModel : ViewModel() {
    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products
}
```

### New ViewModel
```kotlin
@HiltViewModel
class ProductViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase
) : ViewModel() {
    private val _productsState = MutableStateFlow<UiState<List<Product>>>(UiState.Idle)
    val productsState: StateFlow<UiState<List<Product>>> = _productsState
}
```

## Benefits

1. **Testability**: Each layer can be tested independently
2. **Maintainability**: Clear separation of concerns
3. **Scalability**: Easy to add new features
4. **Offline Support**: Room database caching
5. **Type Safety**: Sealed classes for state management
6. **Modern Stack**: Latest Android best practices

## Next Steps

1. Migrate existing Activities to new package structure
2. Implement UI layouts with Material 3
3. Add unit tests for Use Cases
4. Add integration tests for Repositories
5. Implement error handling and loading states
