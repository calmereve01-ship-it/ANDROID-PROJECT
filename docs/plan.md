# Plan — Kotoba Duel

## Hypothèses retenues pour le prototype

- Application Android Kotlin/Compose, inspirée de l'architecture du README de
  référence, mais sans ajouter Room ni une API REST inutile au MVP.
- Une partie de démonstration est jouable sans réseau.
- Le score est calculé localement : une bonne réponse vaut un point.
- La série de démonstration contient cinq questions.
- Le protocole multijoueur sera ajouté derrière `GameRepository` quand ses
  messages pourront être vérifiés.

## Jalons

1. **Socle Android** : configuration Gradle, thème Material 3, ViewModel et
   navigation entre les écrans.
2. **Démo jouable** : pseudo et choix du sens, salon, questions à choix multiples,
   validation, explication et score final.
3. **Contrat réseau** : fixer transport, enveloppe JSON, direction des événements,
   règles de timeout et de déconnexion.
4. **Multijoueur** : implémenter la session réseau, les états d'attente et les
   erreurs de connexion, sans déplacer la logique dans les composables.
5. **Validation** : tests de logique et vérification de deux clients connectés.

## Points visibles à vérifier dans les notes

- `Send_nudes` et `send_question` semblent désigner le même événement ; le premier
  est probablement une coquille.
- `enounce` devrait être remplacé par un nom explicite comme `prompt`.
- Il faut différencier les choix affichés de la réponse correcte, décider quand
  cette dernière est envoyée et préciser si plusieurs réponses sont acceptées.
- Le sens de `amount`, `grade`, `ready`, l'indexation des questions et le délai
  d'expiration ne sont pas définis sans ambiguïté.
