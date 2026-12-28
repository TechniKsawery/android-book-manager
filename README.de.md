# bookManager

🇬🇧 [English](README.md) · 🇵🇱 [Polski](README.pl.md) · 🇩🇪 Deutsch

[![CI](https://github.com/TechniKsawery/android-book-manager/actions/workflows/ci.yml/badge.svg)](https://github.com/TechniKsawery/android-book-manager/actions/workflows/ci.yml)

> 📱 **[APK herunterladen](https://github.com/TechniKsawery/android-book-manager/actions/workflows/ci.yml?query=branch%3Amaster+is%3Asuccess):** den letzten Lauf öffnen und `bookmanager-apk` aus den Artefakten laden. Dafür ist eine Anmeldung bei GitHub nötig.

Eine Android-App zum Stöbern in Büchern aus [Open Library](https://openlibrary.org/), geschrieben in Kotlin und Jetpack Compose.

## Funktionen

- Liste von Romanen mit Covern und Autoren
- Buchdetails: Cover, Erscheinungsjahr und Beschreibung
- Favoriten, die auf dem Smartphone gespeichert bleiben
- Fehlermeldung mit Schaltfläche zum erneuten Versuch bei Verbindungsproblemen

## Technologien

- Kotlin, Jetpack Compose, Material 3, Navigation Compose
- MVVM: `ViewModel` und `StateFlow`
- Retrofit und Gson für die API, Coil für Cover, `SharedPreferences` für Favoriten

## Starten

Benötigt werden JDK 17 oder neuer und Android SDK 34. Die App läuft ab Android 8.0 (API 26).

```bash
git clone https://github.com/TechniKsawery/android-book-manager.git
cd android-book-manager
./gradlew installDebug
```

In Android Studio den Projektordner öffnen und auf **Run** klicken.

## Tests

```bash
./gradlew testDebugUnitTest
```

Die Tests führen die echten ViewModels und Retrofit aus, ein lokaler Server ersetzt Open Library. Geprüft werden die Liste, der erneute Versuch nach einem Fehler, beide Beschreibungsformate und die Favoriten. Die CI führt sie bei jedem Pull Request aus und baut die APK.

## Struktur

| Ordner in `app/src/main/java/com/example/bookmanager/` | Inhalt |
|---|---|
| `data/api`, `data/model` | Anfragen an Open Library und Antwortmodelle |
| `data/repository` | Bücher aus der API und gespeicherte Favoriten |
| `viewmodel` | Zustand von Liste, Details und Favoriten |
| `ui`, `MainActivity.kt` | Ansichten und Design |

## Autor

Ksawery Bloch, [@TechniKsawery](https://github.com/TechniKsawery)
