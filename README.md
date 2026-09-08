# bookManager

## Polski

Prosty menedżer książek na Androida — aplikacja napisana w Kotlinie, z architekturą warstwową (data / viewmodel / ui).

### Najważniejsze informacje
- Język: Kotlin
- Platforma: Android
- Branch domyślny: `master`

### Funkcjonalności
- Przechowywanie i zarządzanie listą książek
- Warstwa danych (API / model / repository)
- Warstwa prezentacji: ViewModel + UI
- Struktura gotowa do rozbudowy, np. o lokalną bazę danych, sieciowe API i testy

### Wymagania
- JDK 11+ lub wersja zgodna z konfiguracją Gradle w projekcie
- Android SDK zgodny z ustawieniami w `app/build.gradle.kts`
- Gradle Wrapper w repozytorium — używaj `./gradlew`

### Szybki start
1. Sklonuj repozytorium:
   ```bash
   git clone https://github.com/TechniKsawery/bookManager.git
   ```

2. Otwórz projekt w Android Studio:
   - `File` → `Open` → wybierz katalog `bookManager`

3. Zbuduj i uruchom:
   - W Android Studio: `Run` → `Run 'app'`
   - Lub z linii poleceń:
   ```bash
   ./gradlew assembleDebug
   ./gradlew installDebug
   ```

4. Uruchomienie na emulatorze:
   - Utwórz AVD z wersją Androida zgodną z `minSdk` w `app/build.gradle.kts`
   - Uruchom emulator i aplikację

### Struktura katalogów
- `app/src/main/java/com/example/bookmanager/`
  - `data/`
    - `api/` — integracje sieciowe
    - `model/` — modele danych
    - `repository/` — źródła danych
  - `ui/` — aktywności, fragmenty, komponenty UI
  - `viewmodel/` — ViewModel-e i logika prezentacji
- `app/src/main/res/` — zasoby: layouty, stringi, drawables
- `app/src/main/AndroidManifest.xml`

### Architektura i wzorce
- Zalecane: MVVM (ViewModel + LiveData / StateFlow) + Repository Pattern
- DI, np. Hilt/Dagger, ułatwia testowanie i rozdzielenie odpowiedzialności
- Warto rozważyć Room do lokalnego przechowywania danych lub Retrofit + OkHttp do zdalnego API

### Testy
- Dodaj testy jednostkowe dla ViewModel-i i logiki w repository
- Dodaj testy instrumentacyjne dla kluczowych przepływów, np. dodawania książki

### Sugestie usprawnień / TODO
1. Dodać CI, np. GitHub Actions do automatycznej kompilacji i testów
2. Wprowadzić dependency injection, np. Hilt
3. Dodać Room lub inną lokalną bazę danych
4. Dodać obsługę sieci, np. Retrofit
5. Dodać testy oraz linting, np. ktlint i detekt

### Wskazówki developerskie
- Sprawdź ustawienia SDK i wersje w `app/build.gradle.kts`
- Utrzymuj separację warstw: UI jak najprostsze, logika w ViewModel, dane w repository
- Rozważ dodanie `CONTRIBUTING.md` dla współpracowników

### Contributing
1. Fork repozytorium
2. Stwórz branch: `feature/nazwa-funkcji`
3. Zrób pull request z opisem zmian

---

## English

A simple Android book manager — an app written in Kotlin with a layered architecture (data / viewmodel / ui).

### Key information
- Language: Kotlin
- Platform: Android
- Default branch: `master`

### Features
- Store and manage a list of books
- Data layer (API / model / repository)
- Presentation layer: ViewModel + UI
- Structure ready for extension, e.g. local database, network API, and tests

### Requirements
- JDK 11+ or the version compatible with the Gradle configuration in the project
- Android SDK matching the settings in `app/build.gradle.kts`
- Gradle Wrapper included in the repository — use `./gradlew`

### Quick start
1. Clone the repository:
   ```bash
   git clone https://github.com/TechniKsawery/bookManager.git
   ```

2. Open the project in Android Studio:
   - `File` → `Open` → choose the `bookManager` folder

3. Build and run:
   - In Android Studio: `Run` → `Run 'app'`
   - Or from the command line:
   ```bash
   ./gradlew assembleDebug
   ./gradlew installDebug
   ```

4. Run on an emulator:
   - Create an AVD with an Android version compatible with `minSdk` in `app/build.gradle.kts`
   - Start the emulator and launch the app

### Project structure
- `app/src/main/java/com/example/bookmanager/`
  - `data/`
    - `api/` — network integrations
    - `model/` — data models
    - `repository/` — data sources
  - `ui/` — activities, fragments, UI components
  - `viewmodel/` — ViewModels and presentation logic
- `app/src/main/res/` — resources: layouts, strings, drawables
- `app/src/main/AndroidManifest.xml`

### Architecture and patterns
- Recommended: MVVM (ViewModel + LiveData / StateFlow) + Repository Pattern
- DI, such as Hilt/Dagger, helps with testing and separation of concerns
- Consider using Room for local persistence or Retrofit + OkHttp for a remote API

### Tests
- Add unit tests for ViewModels and repository logic
- Add instrumentation tests for critical flows, such as adding a book

### Suggested improvements / TODO
1. Add CI, e.g. GitHub Actions for automated build and tests
2. Introduce dependency injection, e.g. Hilt
3. Add Room or another local database
4. Add networking support, e.g. Retrofit
5. Add tests and linting, e.g. ktlint and detekt

### Developer notes
- Check SDK settings and versions in `app/build.gradle.kts`
- Keep layers separated: UI should stay simple, logic in ViewModel, data in repository
- Consider adding `CONTRIBUTING.md` for contributors

### Contributing
1. Fork the repository
2. Create a branch: `feature/your-feature-name`
3. Open a pull request with a description of your changes
