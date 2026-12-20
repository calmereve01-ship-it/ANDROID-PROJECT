# Architecture et choix techniques

## Objectif et périmètre actuel

Kotoba Duel est un prototype Android de quiz de vocabulaire japonais, déduit des
photos et informations fournies. Les énoncés des TP1, TP2 et TP3 n'étant pas
disponibles, les fonctionnalités définitives restent à confirmer. Le parcours
actuel est une démo locale et ne prétend pas implémenter le multijoueur décrit
par les notes.

Identifiant Android retenu pour le projet individuel :
`fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it`. Le login est
répété pour conserver le patron de package demandé ; les tirets du login GitHub
sont normalisés en `_`, seuls caractères valides dans cet identifiant.

## Technologies

- Kotlin avec Android Gradle Plugin 9.5 et Gradle Wrapper 9.6
- Jetpack Compose et Material 3
- ViewModel, Coroutines et StateFlow pour l'état de présentation
- Tests unitaires JUnit
- `minSdk 24`, `compileSdk 36`

## Organisation

```text
app/src/main/java/fr/enssat/kotobaduel/calmereve01_ship_it_calmereve01_ship_it/
├── data/repository/       # questions locales de démonstration
├── domain/model/          # modes et questions métier
├── domain/repository/     # contrat d'accès aux questions
└── ui/                    # écrans Compose, thème et GameViewModel
```

Les composables affichent l'état et transmettent les actions au ViewModel.
`GameRepository` sépare l'interface et les règles de présentation des données.
La source locale pourra être remplacée par une source réseau quand le protocole
et l'adresse du serveur seront disponibles.

## Choix de conception

- Les réponses et le score sont gérés localement pour obtenir un premier parcours
  fonctionnel sans serveur.
- Une bonne réponse vaut un point ; une partie démo comporte cinq questions.
- Les données de démonstration sont en mémoire : pas de compte, d'historique ou
  de base Room dans ce premier jalon.
- Le transport réseau n'est pas encore implémenté. Le protocole manuscrit comporte
  encore des incohérences de noms et ne donne pas les détails nécessaires pour
  garantir l'interopérabilité.

## Vérification

Le projet se compile avec `.\gradlew.bat assembleDebug`. Les tests unitaires
vérifient le choix du texte et des réponses dans les deux sens de jeu.
