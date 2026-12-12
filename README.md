# Phantom Prank

Application Android de blague (« prank ») : une fois armée, elle affiche un écran d'épouvante avec son et vibrations dès que quelqu'un déverrouille le téléphone.

- **Package / applicationId :** `com.liliagame.scarewhotouchme` (inchangé, pour rester compatible avec la fiche Play Store existante)
- **Langues :** anglais, français, arabe
- **Android :** `minSdk 24` (Android 7.0), `targetSdk 36`, `compileSdk 36`

> **Avertissement :** ne jamais utiliser l'application sur des personnes sensibles, des enfants ou des personnes âgées. Le message figure aussi dans l'application.

## Fonctionnement

1. L'écran d'accueil (`TutoActivity`) explique le principe.
2. Sur l'écran principal (`MainActivity`), toucher le fantôme arme ou désarme la blague.
3. Armer la blague démarre `ServiceScaryPhone`, un service de premier plan (notification permanente) qui enregistre un `BroadcastReceiver` sur `USER_PRESENT` (déverrouillage).
4. Au déverrouillage, `ReceiverScaryPhone` lance `ActiveScreenLocker` : image plein écran, son à volume maximum et vibrations. Le bouton retour l'arrête.

| Classe | Rôle |
|---|---|
| `TutoActivity` | Écran d'explication, lien vers la politique de confidentialité |
| `MainActivity` | Bouton armer/désarmer, demande des permissions, lien de notation |
| `ServiceScaryPhone` | Service de premier plan qui écoute le déverrouillage |
| `ReceiverScaryPhone` | Lance l'écran d'épouvante au déverrouillage |
| `ActiveScreenLocker` | Écran d'épouvante (image, son, vibrations) |
| `Constant` | Lien du store et de la politique de confidentialité |

## Permissions

| Permission | Pourquoi |
|---|---|
| `SYSTEM_ALERT_WINDOW` | Depuis Android 10, une app en arrière-plan ne peut lancer une activité qu'avec ce droit. L'app renvoie l'utilisateur vers le réglage « Affichage par-dessus d'autres applis ». |
| `FOREGROUND_SERVICE` + `FOREGROUND_SERVICE_SPECIAL_USE` | Garder le service actif écran verrouillé. |
| `POST_NOTIFICATIONS` | Afficher la notification du service (Android 13+). |
| `VIBRATE` | Vibrations de l'écran d'épouvante. |

L'application n'utilise ni Internet ni publicité.

## Compiler

Prérequis : JDK 17 ou plus récent, Android SDK avec la plateforme 36.

```bash
# Indiquer le SDK (ou créer local.properties avec sdk.dir=...)
export ANDROID_HOME=/chemin/vers/Android/Sdk

./gradlew assembleDebug      # app/build/outputs/apk/debug/app-debug.apk
./gradlew assembleRelease    # app/build/outputs/apk/release/app-release-unsigned.apk
```

Versions : Android Gradle Plugin 9.5.3, Gradle 9.9.4 (wrapper). Le build release n'est pas signé : ajoutez votre propre signature (les fichiers `*.jks` et `*.keystore` sont ignorés par git) avant de publier.

## Design

Thème « horreur sombre » : bouton fantôme on/off, cartes et boutons en drawables XML vectoriels. Palette dans `app/src/main/res/values/color.xml`. L'icône du lanceur est l'icône d'origine (`drawable-*dpi/ic_launcher.png`). `horror1.jpg` (image d'épouvante) et `raw/deusiemeson.mp3` (son) sont des fichiers média externes.

## Publication sur le Play Store

À préparer avant l'envoi :

- Déclaration du service de premier plan `specialUse` et de la permission d'affichage par-dessus les autres applis dans la Play Console, avec une justification claire.
- Section « Sécurité des données » et « Publicités : Non ».
- Politique de confidentialité à jour (le lien actuel est dans `Constant.POLICY` ; elle mentionne probablement encore l'ancienne publicité).
- Vérifier les droits d'utilisation de l'image et du son d'épouvante.
- Google peut juger l'app selon ses règles sur le comportement trompeur et l'abus de l'appareil : l'acceptation n'est pas garantie.

## Limites connues

- Le démarrage automatique au redémarrage du téléphone n'est pas géré : il faut réarmer la blague après un reboot.
- Le son est forcé au volume maximum pendant l'écran d'épouvante.
