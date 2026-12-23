# foningo

Application Android en Kotlin + Jetpack Compose (Material 3). Pour l'instant: une page vide avec "Foningo", qui sert à valider la chaîne d'outils.

## Stack
- Kotlin 2.2.20, Android Gradle Plugin 8.13.0, Gradle 8.14.3 (wrapper)
- JDK 17, compileSdk/targetSdk 36, minSdk 26
- Package: `dev.sitraka.foningo` (à renommer pour un vrai projet)

## Environnement
Les gros fichiers sont sur SATA1 dans `/media/sitraka/SATA1/Android/`:

| Dossier | Contenu |
|---|---|
| `Sdk/` | SDK Android (`ANDROID_HOME`) |
| `avd/` | Émulateurs (`ANDROID_AVD_HOME`) |
| `gradle/` | Cache Gradle (`GRADLE_USER_HOME`) |
| `jdk-17/` | JDK 17 complet avec `javac` (`JAVA_HOME`) |

Les variables sont exportées dans `~/.bashrc`. Lancer Zed depuis un terminal (`zed .`) pour qu'il en hérite.

## Commandes
```bash
./gradlew assembleDebug      # compiler -> app/build/outputs/apk/debug/app-debug.apk
./gradlew installDebug       # installer sur l'émulateur / le téléphone connecté
./gradlew clean              # nettoyer

emulator -avd Pixel_Fold_API_35 -no-snapshot-save &   # lancer l'émulateur
adb wait-for-device
adb shell am start -n dev.sitraka.foningo/.MainActivity # lancer l'app
adb logcat --pid=$(adb shell pidof dev.sitraka.foningo) # logs de l'app
```
Le premier démarrage de l'émulateur et de l'app est lent (plusieurs secondes).

## Structure
```
app/src/main/
  AndroidManifest.xml
  kotlin/dev/sitraka/foningo/MainActivity.kt   # point d'entrée Compose
  res/values/strings.xml
```

## Notes
- Les dépendances AndroidX récentes exigent compileSdk 36.
- Sur l'AVD Pixel Fold, `adb exec-out screencap -p` préfixe le PNG d'un message d'avertissement: retirer tout ce qui précède `\x89PNG`.
