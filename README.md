# bookManager

🇬🇧 English · 🇵🇱 [Polski](README.pl.md) · 🇩🇪 [Deutsch](README.de.md)

[![CI](https://github.com/TechniKsawery/android-book-manager/actions/workflows/ci.yml/badge.svg)](https://github.com/TechniKsawery/android-book-manager/actions/workflows/ci.yml)

> 📱 **[Download the APK](https://github.com/TechniKsawery/android-book-manager/actions/workflows/ci.yml?query=branch%3Amaster+is%3Asuccess):** open the latest run and take `bookmanager-apk` from the artifacts. You must be signed in to GitHub.

An Android app for browsing books from [Open Library](https://openlibrary.org/), written in Kotlin and Jetpack Compose.

## Features

- a list of novels with covers and authors
- book details: cover, publication year and description
- favourites remembered on the phone
- an error message with a retry button when the connection fails

## Stack

- Kotlin, Jetpack Compose, Material 3, Navigation Compose
- MVVM: `ViewModel` and `StateFlow`
- Retrofit and Gson for the API, Coil for covers, `SharedPreferences` for favourites

## Running

You need JDK 17 or newer and Android SDK 34. The app supports Android 8.0 (API 26) and later.

```bash
git clone https://github.com/TechniKsawery/android-book-manager.git
cd android-book-manager
./gradlew installDebug
```

In Android Studio, open the project folder and click **Run**.

## Tests

```bash
./gradlew testDebugUnitTest
```

The tests run the real ViewModels and Retrofit against a local server that stands in for Open Library. They check the list, retrying after an error, both description formats and favourites. CI runs them on every pull request and builds the APK.

## Structure

| Folder in `app/src/main/java/com/example/bookmanager/` | Contents |
|---|---|
| `data/api`, `data/model` | Open Library requests and response models |
| `data/repository` | books from the API and saved favourites |
| `viewmodel` | state of the list, details and favourites |
| `ui`, `MainActivity.kt` | screens and theme |

## Author

Ksawery Bloch, [@TechniKsawery](https://github.com/TechniKsawery)
