# Virtual Mixer

Prototype Android de console de mixage virtuelle.

## Version 0.1
- Interface de mixage avec trois canaux.
- Faders et boutons Mute simulés.
- Fader Master.
- Android Kotlin + Jetpack Compose.

> Important : cette version est une maquette interactive. Elle ne traite pas encore le son, ne diffuse pas d'audio et ne contrôle pas la HK Audio SONAR 112 Xi.

## Compilation
Le workflow GitHub Actions (`.github/workflows/android.yml`) compile automatiquement l'APK de débogage à chaque push sur `main`, ou manuellement depuis l'onglet Actions.

L'APK est disponible dans les artefacts de l'exécution réussie.
