# bookManager

[![CI](https://github.com/TechniKsawery/android-book-manager/actions/workflows/ci.yml/badge.svg)](https://github.com/TechniKsawery/android-book-manager/actions/workflows/ci.yml)

> 📱 **Plik APK do zainstalowania na telefonie / APK to install:** [Actions → CI](https://github.com/TechniKsawery/android-book-manager/actions/workflows/ci.yml?query=branch%3Amaster+is%3Asuccess) → ostatnie uruchomienie / the latest run → `bookmanager-apk`

## Polski

Aplikacja na Androida do przeglądania książek z [Open Library](https://openlibrary.org/). Napisana w Kotlinie i Jetpack Compose.

### Co potrafi
- pokazuje listę powieści z okładkami i autorami,
- otwiera szczegóły książki: okładkę, rok wydania i opis,
- zapamiętuje ulubione na telefonie,
- po zerwanym połączeniu pokazuje komunikat i przycisk „Spróbuj ponownie”.

### Technologie
- Kotlin, Jetpack Compose, Material 3, Navigation Compose
- MVVM: `ViewModel` + `StateFlow`
- Retrofit i Gson do API, Coil do okładek, `SharedPreferences` do ulubionych

### Uruchomienie
Potrzebne są JDK 17 lub nowsze i Android SDK 34. Aplikacja działa od Androida 8.0 (API 26).

```bash
git clone https://github.com/TechniKsawery/android-book-manager.git
cd android-book-manager
./gradlew installDebug
```

W Android Studio wystarczy otworzyć katalog projektu i kliknąć **Run**.

### Testy
```bash
./gradlew testDebugUnitTest
```

Testy uruchamiają prawdziwe ViewModele i Retrofit, a Open Library zastępuje lokalny serwer. Sprawdzają listę, ponowienie po błędzie, oba formaty opisu i ulubione. CI uruchamia je przy każdym pull requeście i buduje APK.

### Struktura
| Folder w `app/src/main/java/com/example/bookmanager/` | Zawartość |
| --- | --- |
| `data/api`, `data/model` | zapytania do Open Library i modele odpowiedzi |
| `data/repository` | książki z API i zapis ulubionych |
| `viewmodel` | stan listy, szczegółów i ulubionych |
| `ui`, `MainActivity.kt` | ekrany i motyw |

---

## English

An Android app for browsing books from [Open Library](https://openlibrary.org/), written in Kotlin and Jetpack Compose.

### Features
- a list of novels with covers and authors,
- book details: cover, publication year and description,
- favourites remembered on the phone,
- an error message with a retry button when the connection fails.

### Stack
- Kotlin, Jetpack Compose, Material 3, Navigation Compose
- MVVM: `ViewModel` + `StateFlow`
- Retrofit and Gson for the API, Coil for covers, `SharedPreferences` for favourites

### Running
You need JDK 17 or newer and Android SDK 34. The app supports Android 8.0 (API 26) and later.

```bash
git clone https://github.com/TechniKsawery/android-book-manager.git
cd android-book-manager
./gradlew installDebug
```

### Tests
```bash
./gradlew testDebugUnitTest
```

The tests run the real ViewModels and Retrofit against a local server that stands in for Open Library. CI runs them on every pull request and builds the APK.
