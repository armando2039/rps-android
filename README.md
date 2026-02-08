# RPS Android

App Android en Kotlin + Jetpack Compose que consume el backend de "Piedra, Papel o Tijeras" vía HTTP GET.

## Requisitos
- Android Studio (Giraffe o superior)
- JDK 17
- Emulador o dispositivo Android

## Configuración de Backend
Por defecto la app usa:
- `BuildConfig.BASE_URL = http://10.0.2.2:8080/`

Si el backend corre en otra URL, cambia el valor de `BASE_URL` en `app/build.gradle.kts`.

## Ejecutar
1. Abre el proyecto en Android Studio.
2. Sincroniza Gradle.
3. Ejecuta la app.

Si tu `java` por defecto no es 17, configura JDK 17 en Android Studio:
`File > Project Structure > SDK Location`.

# Build
```bash
./gradlew assembleDebug
```

# Nota Wrapper
Si el wrapper falla por clases faltantes, regenera con Gradle instalado:
```bash
gradle wrapper --gradle-version 8.7
```

# Tests
```bash
./gradlew test
```

## Flujo
- Catálogo muestra el juego "Piedra, Papel o Tijeras".
- La pantalla RPS requiere elegir una jugada antes de jugar.
- Se realiza GET `/api/rps/play?move=ROCK|PAPER|SCISSORS`.
- Estados UI: Idle, Loading, Success, Error.

## Estructura
- DTOs: `app/src/main/kotlin/com/example/rps/data/model/RpsModels.kt`
- ApiService: `app/src/main/kotlin/com/example/rps/data/remote/RpsApiService.kt`
- Repository: `app/src/main/kotlin/com/example/rps/data/repository/RpsRepository.kt`
- ViewModel: `app/src/main/kotlin/com/example/rps/viewmodel/RpsViewModel.kt`
- Pantallas Compose: `app/src/main/kotlin/com/example/rps/ui/screens/`
- Navegación: `app/src/main/kotlin/com/example/rps/ui/navigation/AppNavHost.kt`
