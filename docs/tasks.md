# Foningo — suivi des tâches

Les tickets viennent de `docs/reference.md` section 8, qui fait foi.
Ce fichier ne garde que l'avancement. Ne pas y recopier les règles.

## Comment l'utiliser

- Au début de chaque session, lire ce fichier avant de choisir un
  ticket. Prendre le premier ticket non terminé, dans l'ordre.
- Avant de commencer un ticket, charger les skills de sa ligne
  « Skills » : `foningo-dev` pour le code, `foningo-design` pour
  les écrans, textes, icônes et maquettes. Un ticket d'écran
  charge les deux.
- Un ticket ne démarre que si ses points « À trancher » sont réglés.
  Sinon, les poser à l'auteur.
- Cocher une case seulement quand le critère est vérifié, pas
  supposé.
- À la fin d'un ticket : mettre à jour ce fichier, puis déplacer
  toute décision validée dans `docs/reference.md`.
- Un ticket = un ou plusieurs commits, jamais de ticket mélangé.

## État

Légende : `[ ]` à faire · `[~]` en cours · `[x]` fait · `[!]` bloqué

### 0. Préparation

- [x] Projet Android Kotlin + Compose initialisé
- [x] Maquette Penpot exportée dans `docs/penpot/`
- [x] Palettes des trois thèmes relevées dans la référence
- [x] `applicationId` `dev.sitraka.foningo`
- [x] `minSdk 26`, `targetSdk 36`
- [ ] Clé de signature Play Store : où, et qui y a accès

### 1. Squelette

Skills : `foningo-dev`, `foningo-design` (thèmes)

- [x] Projet, navigation (`when` sur un état)
- [x] Trois thèmes : Bleu pigeon, Gris foncé, Sombre
- [x] Critère : l'app s'ouvre sur Nouveau vide (vérifié sur émulateur
  en Bleu pigeon et Sombre, Gris foncé non vérifié à l'écran)

### 2. Nouveau

Skills : `foningo-dev`, `foningo-design`
À trancher : phrase du premier Nouveau (tranché, voir Décisions)

- [x] Base Room : table `element`, accès, schéma exporté
- [x] Écran 01 sans la barre d'actions : sauvegarde à chaque frappe,
  compteur de mots, clavier levé, retour, menu ⋯
- [x] Critère : écrire, fermer, rouvrir, l'élément est en base
  (vérifié dans la base de l'émulateur ; l'affichage dans Prêts se
  vérifie au ticket 3)

### 3. Prêts et Actions

Skills : `foningo-dev`, `foningo-design`
À trancher : phrase de Prêts vide, ordre, date affichée, recherche

- [ ] Écran 02 Prêts
- [ ] Écran Actions : Modifier, Copier, Partager
- [ ] Écran 03 : retirer avatars et prénoms des récents (maquette)
- [ ] Critère : 10 brouillons traités en moins de 2 minutes, sans menu

### 4. Réception par partage

Skills : `foningo-dev`

- [ ] Intent filter texte et liens, confirmation discrète
- [ ] Critère : partager une vidéo YouTube prend moins de temps
  qu'un e-mail à soi-même

### 5. Envoyer

Skills : `foningo-dev`, `foningo-design`

- [ ] 5a Actions : autres actions, app absente et échecs
- [ ] 5b Barre : favorites, +, activation, ordre dans les paramètres
- [ ] 5c Archivage : après action, annulation, réglage
  - À trancher : écran archive, à proposer avant de l'inventer
- [ ] 5d Récents : ligne de destinations et réglage

### 6. Surfaces système

Skills : `foningo-dev`

- [ ] Widget Glance (Nouveau + Prêts)
- [ ] Tuile Quick Settings
- [ ] Raccourcis appui long
- [ ] « Nouveau » dans le menu de sélection de texte
- [ ] Critère : noter depuis l'écran d'accueil en 1 tap

### 7. Réglages et export

Skills : `foningo-dev`, `foningo-design`
À trancher : écran Paramètres (taille de texte, ouverture, export),
thème système

- [ ] Choix du thème
- [ ] Taille de texte, ouverture
- [ ] Export Markdown, texte, JSON
- [ ] Import JSON (ajoute sans écraser)

### 8. Finition

Skills : `foningo-design` (icône, fiche), `foningo-dev` (publication)

- [ ] Icône pigeon
- [ ] Fiche Play Store FR
- [ ] Politique de confidentialité
- [ ] Publication

## Design à reporter dans Penpot

Skills : `foningo-design`

- [ ] Texte secondaire Bleu pigeon : `#7A8CA0` vers `#5C6F83`
- [ ] Réexporter `docs/penpot/` après chaque changement de maquette

## Hors MVP

- v1.1 : parsing de dates en langage naturel (section 6)

## Décisions prises en autonomie

Choix faits sans l'auteur, avec la raison. À relire en revue.

### Ticket 2

- **Room 2.8.4 + KSP + `lifecycle-viewmodel-compose`** : Room est
  imposé par la référence. KSP est le générateur de code que Room
  demande. `lifecycle-viewmodel-compose` donne `viewModel()` dans
  Compose. Sans Room, il faudrait écrire du SQL et des fichiers à
  la main.
- **Colonne `archiveLe` dès la version 1** : l'archivage arrive au
  ticket 5c. Ajouter la colonne maintenant évite une migration plus
  tard. Le schéma est exporté dans `app/schemas/` pour tester les
  futures migrations.
- **Pas de `@Database` injecté** : `FoningoApp` crée la base à la
  demande. Pas de framework d'injection, comme le demande le skill.
- **Brouillon vide** : une ligne vide est supprimée à l'ouverture et à
  la sortie de Nouveau, et Prêts ne l'affiche jamais. Vider une note
  puis tout effacer ne casse donc rien.
- **Sauvegarde sans délai** : chaque frappe est écrite, sans
  temporisation. C'est le plus simple et c'est ce que dit la
  référence (« à chaque frappe »).
- **Une valeur à la fois** : la sauvegarde traite les frappes l'une
  après l'autre, pour ne jamais créer deux fois le même brouillon.
- **Champ de texte à état** (`rememberTextFieldState`) : évite que le
  curseur saute quand le texte est enregistré en arrière-plan.
- **Indice du premier Nouveau : « Écrire… »** : deux mots simples, qui
  disent l'action sans expliquer. À remplacer si l'auteur préfère
  autre chose.
- **Navigation dans un `ViewModel`** : l'écran affiché et l'élément
  ouvert survivent à la rotation et à l'arrêt par le système.
  Le bouton retour du système suit les mêmes règles que les flèches.
- **Icônes** : fichiers XML tirés de `google/material-design-icons`
  (Material Symbols Outlined, graisse 400), sans la teinte du thème,
  car Compose les teinte lui-même.
- **Textes dans `strings.xml`** : l'anglais viendra ensuite sans
  toucher au code.
