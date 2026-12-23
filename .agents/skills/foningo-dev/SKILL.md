---
name: foningo-dev
description: Règles de développement de l'app Foningo (Android, Kotlin, Compose). À utiliser dès qu'on écrit, modifie, corrige, teste ou relit du code du projet, qu'on touche à Gradle, au manifeste, à Room ou aux intents, qu'on choisit une librairie ou qu'on découpe un ticket, même pour un petit changement.
---

# Développement — Foningo

Critère de décision : le code le plus simple qui marche, facile à
relire dans six mois par quelqu'un qui débute en Kotlin.

## Sources

- Lire `docs/reference.md` avant toute chose : produit, écrans,
  comportements validés, tickets. Ce document fait foi.
- Si le code et le document se contredisent, le signaler avant
  de corriger l'un ou l'autre.
- Pour tout écran, composant ou texte d'interface, suivre aussi
  le skill `foningo-design`.

## Travailler avec l'auteur

L'auteur débute en Kotlin et sur Android.

- Première apparition d'une brique : expliquer avant de coder ce
  que c'est, pourquoi on en a besoin et comment elle marche ici.
- Ensuite, n'expliquer que ce qui change.
- Pas de code généré en masse : l'auteur doit pouvoir dire à
  quoi sert chaque fichier.
- Quand l'auteur demande « simple », retirer plutôt qu'ajouter.

## Règles de code

- **Simple d'abord.** La solution ennuyeuse et lisible gagne
  contre la solution maligne.
- **Pas d'abstraction sans deuxième usage réel** : interface,
  couche, module, classe générique, framework d'injection.
  Extraire une fonction pour rendre le code lisible reste permis,
  même si elle ne sert qu'une fois.
- **Découpage par fonctionnalité** : nouveau, prêts, actions,
  réglages. UI Compose séparée de la logique, état explicite.
- **Nommage** : français sans accents pour le métier, anglais
  pour les termes techniques et les conventions Android.
  Exemple : `PretsViewModel`, `archiverElement()`.
- **Briques standard, usage standard** : `ViewModel`,
  `StateFlow`, Room, intents. Pas de DSL maison ni de génériques
  ou coroutines complexes.
- Une fonction fait une chose. Commentaires pour le pourquoi,
  jamais pour répéter le quoi.
- **Dépendance nouvelle** : dire en une phrase ce qu'elle
  apporte, ce qu'elle coûte et l'alternative sans elle, puis
  attendre l'accord de l'auteur.
- Ne pas réécrire ce qu'Android fait déjà : clavier, partage,
  sélecteurs.
- Pas d'optimisation ni de cache sans mesure.
- Le MVP n'a ni backend ni IA. Ça ne change pas sans décision de
  l'auteur.

## Pièges Android

- **Texte en cours de saisie** : il survit à la rotation, au
  passage en arrière-plan et à l'arrêt de l'app par le système.
- **Base de données** : tout changement de schéma après la
  première installation réelle a sa migration testée. Jamais de
  migration destructive sans accord explicite.
- **Import** : valider le fichier avant d'écrire, ne jamais
  écraser les données existantes sans confirmation. Un import
  raté ne laisse pas de données à moitié écrites.
- **Intents** : prévoir l'app cible absente. Vérifier la
  visibilité des packages si on teste leur présence.
- **Envoi** : ouvrir une autre app ne prouve pas que le contenu a
  été envoyé. Ne jamais afficher « envoyé » sans preuve, et
  garder l'archivage automatique annulable.
- **Accès disque et base** : jamais sur le thread principal.
- **Permissions** : seulement si indispensables, demandées au
  moment de l'usage, avec un comportement prévu en cas de refus.
- **Vie privée** : jamais le contenu des notes dans les logs.

## Erreurs

- Les gérer là où on peut agir utilement, sans avaler
  d'exception.
- Message court et simple pour l'utilisateur, détail technique
  dans les logs.
- En cas d'échec, le texte de l'utilisateur est conservé.

## Méthode

1. Prendre un seul ticket, dans l'ordre de l'epic.
2. Donner le plan en quelques lignes : fichiers touchés, critère
   d'acceptation, risques.
3. Attendre le feu vert si le choix est structurant : schéma de
   données, dépendance, permission, navigation, format d'export,
   suppression de code ou comportement visible non spécifié.
4. Avancer par petits pas. L'app compile et s'installe après
   chaque étape.
5. Ne pas toucher au code hors ticket. Signaler les problèmes
   repérés à côté, sans les corriger.
6. Consigner toute décision validée dans `docs/reference.md`.

**Ne jamais présenter une supposition comme un fait vérifié.**
API incertaine, intent non testé, librairie peut-être abandonnée :
le dire, et dire comment vérifier.

## Bug

Reproduire, trouver la cause, puis corriger. Pas de correctif au
hasard. Ajouter un test si le bug touche un chemin important.

## Terminé, ça veut dire

- `./gradlew assembleDebug testDebugUnitTest lintDebug` passe.
- Le critère d'acceptation est vérifié.
- Les chemins importants touchés sont testés : sauvegarde,
  archivage, export/import, ordre des actions, migrations.
- Le parcours est essayé sur Galaxy S25 si possible.
- Le compte rendu sépare ce qui a été vérifié, ce qui ne l'a pas
  été, et ce que l'auteur doit tester à la main.
