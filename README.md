# Foningo

Application Android en Kotlin + Jetpack Compose : noter vite, puis
envoyer la note vers une autre application.

- Produit et règles : `docs/reference.md`
- Avancement et reprise : `docs/tasks.md`
- Textes de l'app : `app/src/main/res/values/` (anglais, par défaut)
  et `values-fr/` (français). Tout texte ajouté va dans les deux.

Toutes les commandes se lancent dans un terminal, depuis la racine du
projet.

## Installer sur mon téléphone

### Préparer le téléphone (une seule fois)

1. Paramètres > À propos du téléphone > Informations sur le logiciel :
   toucher 7 fois « Numéro de version ».
2. Paramètres > Options de développement : activer « Débogage USB ».
3. Brancher le câble, puis accepter « Autoriser le débogage USB » sur
   le téléphone.

### Installer

1. Vérifier que le téléphone est vu :

   ```bash
   adb devices -l
   ```

   Exemple : `RFGL22WE8PY  device … model:SM_S931B`. Le premier mot
   est le numéro de série du téléphone.

2. Compiler et installer (remplacer le numéro de série si besoin) :

   ```bash
   ANDROID_SERIAL=RFGL22WE8PY ./gradlew installDebug
   ```

   `ANDROID_SERIAL` vise le téléphone seul, même si l'émulateur tourne.
   La mise à jour garde les notes.

3. Ouvrir l'application (ou toucher son icône) :

   ```bash
   adb -s RFGL22WE8PY shell am start -n dev.sitraka.foningo/.MainActivity
   ```

### Sans câble (Wi-Fi)

Sur le téléphone : Options de développement > Débogage sans fil. La
première fois, associer l'ordinateur avec `adb pair` (code affiché par
le téléphone). Ensuite, avec l'adresse et le port affichés :

```bash
adb connect 192.168.1.25:33287
ANDROID_SERIAL=192.168.1.25:33287 ./gradlew installDebug
```

Le port change souvent : reprendre celui de l'écran.

### En cas de problème

| Ce qui s'affiche | Quoi faire |
|---|---|
| Aucun appareil dans la liste | Changer de câble ou de port. Sur Samsung, vérifier que le « Bloqueur automatique » ne bloque pas les commandes USB. |
| `unauthorized` | Déverrouiller le téléphone et accepter la demande de débogage. |
| `INSTALL_FAILED_UPDATE_INCOMPATIBLE` | L'application installée a été signée avec une autre clé. Il faut la désinstaller, ce qui **efface les notes**. |

C'est une version de debug. La version du Play Store sera signée avec
une autre clé : il faudra désinstaller celle-ci avant, et les notes
seront perdues (l'export est masqué pour le moment).

## Émulateur

```bash
emulator -avd Pixel_7_API_35 &
adb wait-for-device
ANDROID_SERIAL=emulator-5554 ./gradlew installDebug
adb -s emulator-5554 shell am start -n dev.sitraka.foningo/.MainActivity
adb -s emulator-5554 emu kill     # l'éteindre
```

Le premier démarrage est lent.

## Autres commandes

```bash
./gradlew assembleDebug    # compiler, APK dans app/build/outputs/apk/debug/
./gradlew testDebugUnitTest lintDebug    # tests et vérifications
./gradlew clean            # nettoyer

# logs de l'application (elle doit être ouverte)
adb -s RFGL22WE8PY logcat --pid=$(adb -s RFGL22WE8PY shell pidof dev.sitraka.foningo)
```

## Environnement

Le SDK, le JDK 17, le cache Gradle et les émulateurs sont dans
`/media/sitraka/SATA1/Android/`. Les variables (`ANDROID_HOME`,
`JAVA_HOME`, `GRADLE_USER_HOME`, `ANDROID_AVD_HOME`) et le `PATH` sont
définis dans `~/.bashrc`.

- Versions : Kotlin 2.2.20, Android Gradle Plugin 8.13.0, Gradle 8.14.3
- `minSdk 26`, `targetSdk 36`, identifiant `dev.sitraka.foningo`
