# bookManager

Prosty menedżer książek na Androida — aplikacja napisana w Kotlinie, z architekturą warstwową (data / viewmodel / ui).

## Najważniejsze informacje
- Język: Kotlin
- Platforma: Android
- Branch domyślny: master

## Funkcjonalności
- Przechowywanie i zarządzanie listą książek
- Warstwa danych (API / model / repository)
- Warstwa prezentacji: ViewModel + UI
- Struktura gotowa do rozbudowy (np. dodanie bazy lokalnej, sieciowego API, testów)

## Wymagania
- JDK 11+ (lub wersja zgodna z konfiguracją Gradle w projekcie)
- Android SDK (wersje określone w `app/build.gradle.kts`)
- Gradle wrapper w repozytorium (używamy `./gradlew`)

## Szybki start (lokalnie)
1. Sklonuj repozytorium:
   git clone https://github.com/TechniKsawery/bookManager.git

2. Otwórz projekt w Android Studio:
   - File -> Open -> wybierz katalog `bookManager`

3. Zbuduj i uruchom:
   - W Android Studio: Run -> Run 'app'
   - Lub z linii poleceń:
     ./gradlew assembleDebug
     ./gradlew installDebug  # jeśli chcesz zainstalować na podłączonym urządzeniu

4. Uruchomienie na emulatorze:
   - Stwórz AVD z odpowiednią wersją Androida (zgodną z `minSdkVersion` w `app/build.gradle.kts`), uruchom emulator, a następnie uruchom aplikację.

## Struktura katalogów (skrót)
- app/src/main/java/com/example/bookmanager/
  - data/
    - api/         # integracje sieciowe
    - model/       # modele danych (Book, itp.)
    - repository/  # repozytoria dostarczające dane
  - ui/            # aktywności/fragmenty/komponenty UI
  - viewmodel/     # ViewModel-y i logika prezentacji
- app/src/main/res/ # zasoby (layouty, stringi, drawables)
- app/src/main/AndroidManifest.xml

## Architektura i wzorce
- Zalecane: MVVM (ViewModel + LiveData / StateFlow) + Repository pattern
- Korzystanie z zależności DI (np. Hilt/Dagger) ułatwi testowanie i rozdzielenie odpowiedzialności.
- Rozważ użycie Room do trwałego przechowywania lokalnego lub Retrofit + OkHttp dla zdalnego API.

## Testy
- Dodaj testy jednostkowe dla ViewModel-i i logiki w repository.
- Dodaj testy instrumentacyjne (UI) dla krytycznych przepływów (np. dodawanie książki).

## Sugestie usprawnień / TODO (priorytety)
1. (Wysoki) Dodać README (ten plik) i krótką dokumentację architektury oraz instrukcje uruchomienia — zrobione.
2. (Wysoki) Dodać pliki konfiguracyjne CI (np. GitHub Actions) do automatycznej kompilacji i testów.
3. (Średni) Wprowadzić dependency injection (Hilt) i zrefaktoryzować inicjalizację repozytoriów.
4. (Średni) Dodać Room lub inną bazę lokalną wraz z migracjami.
5. (Średni) Dodać obsługę sieci (Retrofit) i warstwę synchronizacji, jeśli przewidywane jest zdalne API.
6. (Niski) Dodać testy jednostkowe i instrumentacyjne oraz linting (ktlint, detekt).

## Wskazówki developerskie
- Sprawdź ustawienia SDK i wersje w `app/build.gradle.kts` przed uruchomieniem (minSdk, targetSdk, Kotlin Version).
- Utrzymuj separację warstw: UI powinno być jak najprostsze, logika w ViewModel-u, a repository zarządza źródłami danych.
- Dobrą praktyką jest dodanie pliku CONTRIBUTING.md z instrukcjami dla współpracowników.

## Contributing
1. Fork repozytorium
2. Stwórz branch: `feature/nazwa-funkcji`
3. Zrób pull request z opisem zmian

