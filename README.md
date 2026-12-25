# Kotlin Leap Year

[![CI](https://github.com/halilozel1903/KotlinLeapYear/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/KotlinLeapYear/actions/workflows/ci.yml)

A **Leap Year** is a year that is evenly divisible by 4, except for years that are divisible by 100 but not by 400. This means that the year 2000 was a leap year, but 1900 was not.

This project demonstrates **Clean Architecture** principles in Kotlin, showcasing how to structure a simple application with proper separation of concerns.

## 🏗️ Clean Architecture

This project follows Clean Architecture principles with clear separation of layers:

### Architecture Layers

```
┌─────────────────────────────────────────────┐
│         Presentation Layer                  │
│  ┌──────────┐  ┌───────────┐  ┌─────────┐ │
│  │   View   │  │ ViewModel │  │ UIState │ │
│  └──────────┘  └───────────┘  └─────────┘ │
└─────────────────────────────────────────────┘
                    ↓
┌─────────────────────────────────────────────┐
│            Domain Layer                     │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐ │
│  │ Use Case │  │ Entity   │  │Repository│ │
│  │          │  │ (Model)  │  │Interface │ │
│  └──────────┘  └──────────┘  └──────────┘ │
└─────────────────────────────────────────────┘
                    ↓
┌─────────────────────────────────────────────┐
│             Data Layer                      │
│  ┌──────────────┐  ┌──────────────────────┐│
│  │ Repository   │  │    Data Source       ││
│  │Implementation│  │                      ││
│  └──────────────┘  └──────────────────────┘│
└─────────────────────────────────────────────┘
```

### Layer Responsibilities

#### 📱 Presentation Layer (`presentation/`)
- **View**: Renders UI and handles user interactions (console-based)
- **ViewModel**: Manages presentation logic and transforms domain data to UI state
- **UIState**: Represents possible UI states (Success, Error)

#### 💼 Domain Layer (`domain/`)
- **Use Cases**: Contains business logic (e.g., `IsLeapYearUseCase`)
- **Entities/Models**: Core business models with validation (`Year`)
- **Repository Interfaces**: Abstractions for data access

#### 💾 Data Layer (`data/`)
- **Repository Implementation**: Concrete implementation of domain repositories
- **Data Sources**: Handle data retrieval (console input, API, database, etc.)

#### 🔧 Dependency Injection (`di/`)
- **DependencyContainer**: Manages object creation and dependency injection

### Key Principles

1. **Dependency Rule**: Dependencies point inward. Inner layers know nothing about outer layers.
2. **Single Responsibility**: Each class has one reason to change.
3. **Dependency Inversion**: High-level modules don't depend on low-level modules; both depend on abstractions.
4. **Interface Segregation**: Use focused interfaces (`YearDataSource`, `YearRepository`).

## 🚀 Usage

### Running the Application

You need JDK 21. The Gradle wrapper downloads Gradle 9.9.4 and Kotlin 2.5.0.

```bash
./gradlew run --console=plain
```

### Example Interaction

```text
Enter favorite year: 2024
2024 is a leap year.
```

```text
Enter favorite year: 2023
2023 is not a leap year.
```

### Input Validation

The application validates input and provides meaningful error messages:

```text
Enter favorite year: abc
Error: Invalid input
```

```text
Enter favorite year: -5
Error: Year must be a positive number
```

## 📝 Code Example

The leap year rule lives in the domain entity, [Year.kt](src/main/kotlin/com/example/leapyear/domain/model/Year.kt):

```kotlin
data class Year(val value: Int) {
    init {
        require(value > 0) { "Year must be a positive number" }
    }

    fun isLeapYear(): Boolean =
        (value % 4 == 0) && (value % 100 != 0 || value % 400 == 0)
}
```

A year must be divisible by 4. If it is also divisible by 100, it must be divisible by 400 too.

## 🧪 Testing

```bash
./gradlew test
```

- `YearTest` checks the leap year rule and the validation.
- `IsLeapYearUseCaseTest` checks the use case, including invalid years.
- `LeapYearViewModelTest` runs typed input through the data source, the repository and the view model.

See [ARCHITECTURE.md](ARCHITECTURE.md) for more about the layers.

## Donation 💸

You can support by buying a coffee. ☕️

[!["Buy Me A Coffee"](https://www.buymeacoffee.com/assets/img/custom_images/orange_img.png)](https://www.buymeacoffee.com/halilozel1903)


## License

MIT. See [LICENSE](LICENSE).
