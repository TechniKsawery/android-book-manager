# bookManager

🇬🇧 [English](README.md) · 🇵🇱 Polski · 🇩🇪 [Deutsch](README.de.md)

[![CI](https://github.com/TechniKsawery/android-book-manager/actions/workflows/ci.yml/badge.svg)](https://github.com/TechniKsawery/android-book-manager/actions/workflows/ci.yml)

> 📱 **[Pobierz plik APK](https://github.com/TechniKsawery/android-book-manager/actions/workflows/ci.yml?query=branch%3Amaster+is%3Asuccess):** otwórz ostatnie uruchomienie i pobierz `bookmanager-apk` z artefaktów. Wymagane jest zalogowanie do GitHuba.

Aplikacja na Androida do przeglądania książek z [Open Library](https://openlibrary.org/), napisana w Kotlinie i Jetpack Compose.

## Funkcje

- lista powieści z okładkami i autorami
- szczegóły książki: okładka, rok wydania i opis
- ulubione zapamiętywane na telefonie
- komunikat i przycisk „Spróbuj ponownie”, gdy zawiedzie połączenie

## Technologie

- Kotlin, Jetpack Compose, Material 3, Navigation Compose
- MVVM: `ViewModel` i `StateFlow`
- Retrofit i Gson do API, Coil do okładek, `SharedPreferences` do ulubionych

## Uruchomienie

Potrzebne są JDK 17 lub nowsze i Android SDK 34. Aplikacja działa od Androida 8.0 (API 26).

```bash
git clone https://github.com/TechniKsawery/android-book-manager.git
cd android-book-manager
./gradlew installDebug
```

W Android Studio wystarczy otworzyć katalog projektu i kliknąć **Run**.

## Testy

```bash
./gradlew testDebugUnitTest
```

Testy uruchamiają prawdziwe ViewModele i Retrofit, a Open Library zastępuje lokalny serwer. Sprawdzają listę, ponowienie po błędzie, oba formaty opisu i ulubione. CI uruchamia je przy każdym pull requeście i buduje APK.

## Struktura

| Folder w `app/src/main/java/com/example/bookmanager/` | Zawartość |
|---|---|
| `data/api`, `data/model` | zapytania do Open Library i modele odpowiedzi |
| `data/repository` | książki z API i zapis ulubionych |
| `viewmodel` | stan listy, szczegółów i ulubionych |
| `ui`, `MainActivity.kt` | ekrany i motyw |

## Autor

Ksawery Bloch, [@TechniKsawery](https://github.com/TechniKsawery)
