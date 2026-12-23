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
(tout tranché, voir Décisions)

- [x] Écran 02 Prêts : liste, recherche, bouton +, état vide
- [x] Écran Actions : Modifier, Copier, Partager
- [x] Écran 03 : pas d'avatars ni de prénoms dans l'app (la ligne de
  récents arrive au 5d). La maquette Penpot les montre encore.
- [!] Critère : 10 brouillons traités en moins de 2 minutes, sans menu.
  Ne se vérifie qu'avec l'archivage (5c) : sans lui, la liste ne se
  vide pas.

### 4. Réception par partage

Skills : `foningo-dev`

- [x] Intent filter texte et liens, confirmation discrète
- [x] Critère : partager vers Foningo = ouvrir le partage Android, un
  tap sur Foningo, c'est fini (2 taps). Vérifié avec un partage
  simulé par `adb` : l'app d'origine reste devant, le titre est gardé,
  le doublon est ignoré. Le temps réel avec YouTube reste à essayer
  sur le Galaxy S25.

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
- [ ] Écran 03 : retirer avatars et prénoms des récents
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

### Ticket 3

- **Ordre de Prêts : par création, du plus récent au plus ancien.**
  Une note modifiée ne saute pas en haut de la liste. La liste reste
  stable pendant le tri.
- **Pas de date affichée** : la maquette n'en montre pas, et le but
  est de vider la liste, pas de la consulter.
- **Recherche sans accents ni majuscules**, faite en Kotlin plutôt
  qu'en SQL : SQLite ne sait pas ignorer les accents. Pour des
  centaines de notes, c'est instantané.
- **Prêts vide : icône coche + « Rien à traiter »** (trois mots). Le
  succès est une liste vide. Je n'ai pas écrit « envoyé »,
  que l'app ne peut jamais prouver.
- **Recherche sans résultat : icône loupe + « Aucun résultat ».**
- **Icône d'un élément** : lien si le texte contient `http://`,
  `https://` ou `www.` ; note (document) si le texte a plusieurs
  lignes ou dépasse 80 caractères ; sinon ampoule. La maquette
  ne dit pas la règle, c'est la plus simple qui reproduit ses trois
  exemples sauf « Article : intents Android », qui serait une ampoule.
- **Titre d'un élément** : sa première ligne non vide, sur une ligne.
- **Barre d'actions provisoire** : Copier et Partager seulement.
  Le composant `BarreActions` prend déjà une liste, il sera
  réutilisé tel quel au ticket 5.
- **Copier** : message « Copié » seulement avant Android 13, car
  Android 13 et plus affiche déjà sa propre confirmation.
- **Partager** : feuille de partage Android standard, aucune
  permission, aucune liste d'apps à déclarer.
- **Modifier** : rouvre le même élément dans Nouveau (pas de copie).
  Retour depuis Nouveau ramène à Prêts.

### Ticket 4

- **Activité sans écran** (`PartageActivity`, thème transparent) :
  la référence veut une confirmation « sans quitter l'app d'origine ».
  Ouvrir Foningo en entier ferait quitter l'app d'origine.
- **Message court « Ajouté à Prêts »** (un `Toast`) : discret, rien à
  fermer. « Déjà dans Prêts » si le texte existe.
- **Un seul élément pour un lien partagé deux fois** : le but est de
  vider Prêts, deux copies identiques ne servent à rien. Seuls les
  éléments encore dans Prêts comptent, un élément archivé peut donc
  être ajouté à nouveau.
- **Titre gardé s'il est fourni** : le titre donné par l'autre app
  (`EXTRA_SUBJECT`, sinon `EXTRA_TITLE`) devient la première ligne,
  sauf s'il est déjà dans le texte. Rien n'est cherché sur le site.
- **Texte brut seulement** (`text/plain`) : pas d'images ni de
  fichiers, comme le dit la référence (principe 5).
- **Hors de la liste des apps récentes** (`excludeFromRecents`,
  `taskAffinity` vide) : un partage ne doit pas laisser une
  vignette Foningo vide dans le sélecteur d'apps.
