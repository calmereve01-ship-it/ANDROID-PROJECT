# Kotoba Duel

Application Android de quiz de vocabulaire japonais : retrouver un mot à partir
d'un kanji, ou un kanji à partir d'un mot.

## État du projet

Le prototype Android en Kotlin et Jetpack Compose propose un parcours jouable en
mode démo local ; il ne se connecte pas encore à un serveur. Les énoncés des TP1,
TP2 et TP3 ne sont pas disponibles, donc les fonctionnalités de ce prototype
restent une interprétation des photos et informations partagées.

L'ancien README fourni en référence est conservé dans
[`docs/reference/ShareMyBook-README.md`](docs/reference/ShareMyBook-README.md).

## Livrables

- [Documentation d'architecture et choix](docs/architecture.md)
- [Déclaration d'utilisation de l'IA](docs/ai-usage.md)
- [Plan et hypothèses](docs/plan.md)
- [APK de démonstration](release/KotobaDuel-debug.apk)

**À finaliser avant la remise :** l'applicationId doit inclure l'appid et les
deux logins selon le format `fr.enssat.kotobaduel.<login1>_<login2>`. Comme le
projet est individuel, le login `calmereve01-ship-it` est répété ; ses tirets
sont remplacés par des `_` pour respecter la syntaxe Android. L'APK lié est
reconstruit avec cet identifiant.

## Prérequis

- Android Studio avec Android SDK 36
- JDK 17
- Android 7.0 (API 24) minimum

## Lancer l'application

Ouvrir ce dossier dans Android Studio, laisser Gradle synchroniser le projet, puis
lancer la configuration `app` sur un émulateur ou un appareil Android.

En ligne de commande :

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat test
```

## Architecture

```text
app/src/main/java/fr/enssat/kotobaduel/calmereve01_ship_it_calmereve01_ship_it/
├── data/repository/       # contenu de démonstration
├── domain/model/          # modes et questions
├── domain/repository/     # contrat d'accès aux parties
└── ui/                    # écrans Compose et GameViewModel
```

Le dépôt de données est une interface afin de pouvoir remplacer le contenu local
par une implémentation réseau sans coupler l'interface au transport.

## Protocole à confirmer par observation

La connexion multijoueur est volontairement différée. Les photos laissent encore
des ambiguïtés sur le rôle du « host », le format des réponses, le timeout, et
certains noms de messages (`Send_nudes` dans un schéma, `send_question` dans un
autre). Le prototype ne suppose donc pas encore de contrat WebSocket.

Ce projet est préparé pour le dépôt
[calmereve01-ship-it/ANDROID-PROJECT](https://github.com/calmereve01-ship-it/ANDROID-PROJECT).
L'encadrant doit être invité en lecture (`chatelgu` sur GitHub ou `g.chatelet`
sur GitLab).
