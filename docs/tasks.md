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
À trancher : phrase du premier Nouveau

- [ ] Écran 01 sans la barre d'actions
- [ ] Critère : écrire, fermer, rouvrir, l'élément est dans Prêts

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
