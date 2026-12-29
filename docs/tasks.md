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

## Reprendre ici (29/12/2026)

**Où on en est** : tout le MVP (tickets 1 à 9) est fait et installé
sur le Galaxy S25. Reste la publication (section 10).

**Git** : travail sur `feature/mvp`. Vérifier `git status` : à cette
date, les derniers commits ne sont pas poussés. `feature/mvp` n'est
pas fusionnée dans `master`, qui a aussi 6 commits non poussés.

**À confirmer par l'auteur** sur le téléphone : les nouveaux textes,
l'anglais, le « go » jaune.

**Pas encore vu à l'écran** en anglais ni avec les nouveaux textes :
widget, tuile, menu de sélection, messages d'erreur.

**Prochaine étape** : section 10, en commençant par la clé de
signature (décision de l'auteur).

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
- [x] Écran 03 : sans récents à ce stade (arrivés au 5d, avec les
  personnes).
- [x] Critère : 10 brouillons traités en moins de 2 minutes, sans menu.
  Vérifié par l'auteur sur le Galaxy S25 (28/12/2026).

### 4. Réception par partage

Skills : `foningo-dev`

- [x] Intent filter texte et liens, confirmation discrète
- [x] Critère : partager vers Foningo = ouvrir le partage Android, un
  tap sur Foningo, c'est fini (2 taps). Vérifié avec un partage
  simulé par `adb` : l'app d'origine reste devant, le titre est gardé,
  le doublon est ignoré. Partage depuis YouTube vérifié par l'auteur
  sur le Galaxy S25 (28/12/2026).

### 5. Envoyer

Skills : `foningo-dev`, `foningo-design`

- [x] 5a Actions : les 11 actions, app absente et échecs
- [x] 5b Barre : favorites, +, activation, ordre dans les paramètres
- [x] 5c Archivage : après action, annulation, réglage, écran Archive
  (écran validé, voir la référence)
- [x] 5d Récents : ligne de destinations et réglage

Vérifié sur l'émulateur : SMS ouvre Messages, E-mail ouvre la
composition Gmail, WhatsApp absent donne un message court,
archivage après E-mail, annulation après retour de l'autre app,
glisser-déposer des actions, migration 1 vers 2 avec des données.
Non vérifié : Calendrier (date puis agenda), Tâche (aucune app de
tâches sur l'émulateur), Markdown (choix de fichier), Ouvrir le lien,
Transformer (feuille et annulation).
Vérifié ensuite par l'auteur sur le Galaxy S25 (28/12/2026) : ces cinq
actions et WhatsApp.

### 6. Surfaces système

Skills : `foningo-dev`

- [x] Widget Glance (Nouveau + Prêts)
- [x] Tuile Quick Settings
- [x] Raccourcis appui long
- [x] « Nouveau » dans le menu de sélection de texte
- [x] Critère : noter depuis l'écran d'accueil en 1 tap. Vérifié sur
  l'émulateur : un tap sur le widget ouvre une page blanche avec le
  clavier, le texte est enregistré. Même chose avec la tuile, le
  raccourci et la sélection de texte (simulée avec `adb`).
  Non vérifié : tuile sur Android 13 ou moins, redimensionnement du
  widget, widget sur un fond sombre, appui long réel sur l'icône.
  Vérifié ensuite par l'auteur sur le Galaxy S25 (28/12/2026) : widget
  (fond sombre, redimensionnement) et appui long sur l'icône.

### 7. Réglages et export

Skills : `foningo-dev`, `foningo-design`
À trancher : écran Paramètres (taille de texte, ouverture, export),
thème système (voir Décisions du ticket 7)

- [x] Choix du thème
- [x] Taille de texte, ouverture
- [x] Export Markdown, texte, JSON
- [x] Import JSON (ajoute sans écraser)

Vérifié sur l'émulateur : les 3 thèmes à l'écran (dont Gris foncé, resté
à voir jusque-là), le choix survit à un redémarrage, les 3 tailles de
texte, « Ouvrir sur Prêts » (lancement par l'icône) tandis que le
raccourci ouvre toujours une page blanche, export JSON et Markdown par
le vrai sélecteur de fichiers, import du même fichier (rien en double),
import d'un fichier avec une note nouvelle (ajoutée), import d'un fichier
dont une note est cassée (tout refusé, base inchangée). La police système
agrandie a été vérifiée au ticket 9.
Non vérifié : export Texte (même code que Markdown, testé en unitaire),
import après un export fait sur un autre téléphone, très gros fichier.

### 8. Finition

Skills : `foningo-design` (icône, fiche), `foningo-dev` (publication)

- [x] Icône pigeon (dessinée par moi : **à relire**, voir Décisions)
- [x] Fiche Play Store FR (`docs/play-store.md`, brouillon à relire)
- [x] Politique de confidentialité (`docs/confidentialite.md`, brouillon,
  hébergement à choisir)
- [!] Publication : **impossible depuis ici**, voir ci-dessous

Ce qui est prêt : un build de publication réduit (`bundleRelease`,
`assembleRelease`), non signé. Essayé sur l'émulateur, signé avec la clé
de debug jetable : saisie, partage, sélection de texte et paramètres
marchent, aucun plantage.

Ce qu'il reste à faire à la main, dans l'ordre :
1. Créer la clé de signature (`keytool -genkeypair ...`) et la garder
   hors du dépôt, avec une copie de secours. C'est la question encore
   ouverte de la phase 0 : sans cette clé, plus aucune mise à jour n'est
   possible. Avec « Play App Signing », Google garde la clé finale et
   vous gardez une clé d'envoi.
2. Créer le compte Play Console (frais d'inscription uniques).
3. Héberger la politique de confidentialité sur une page publique, et
   mettre l'adresse e-mail de contact dedans.
4. Prendre les captures d'écran sur le Galaxy S25.
5. Générer l'AAB signé et l'envoyer en test interne d'abord.
6. Remplir la fiche avec `docs/play-store.md` (dont « Sécurité des
   données »).
Pour les comptes personnels récents, Google demande un test fermé avec
des testeurs avant la production : à vérifier dans la console.

### 9. Retours après essai (28/12/2026)

Skills : `foningo-dev`, `foningo-design`
À trancher : rien (poignée à droite et 3 s, décidés le 28/12/2026)

- [x] 9a Paramètres : masquer la carte Échange (Exporter, Importer).
  La sauvegarde cloud étant coupée, l'utilisateur n'aura plus aucun
  moyen de récupérer ses notes sur un autre téléphone. Mettre à jour
  `docs/reference.md`, `docs/play-store.md` (ligne « Export ») et
  `docs/confidentialite.md`.
- [x] 9b Paramètres, carte Actions : icônes alignées à gauche avec
  celles des autres cartes. La poignée (48 dp) passe à droite, juste
  avant l'interrupteur.
- [x] 9c Message « Annuler » après archivage ou suppression : 3 s au
  lieu de 6 (`ui/Bandeau.kt`). Plus long seulement si le réglage
  d'accessibilité d'Android le demande.
- [x] 9d E-mail : objet et corps non pré-remplis. Attendu : ligne 1 =
  objet, le reste = corps. Cause probable, non vérifiée : objet et
  corps sont passés en extras d'un `mailto:`, que certaines apps
  ignorent. Les mettre aussi dans l'adresse `mailto:`. Critère : vu
  dans l'app de courrier du Galaxy S25, avec contact et sans.
- [x] 9e Paramètres : ordre Actions, Thème, Taille du texte, puis les
  interrupteurs dans un accordéon « Options avancées », fermé.
- [x] 9f Paramètres : plus de texte coupé avec de gros caractères (les
  lignes grandissent, « Taille du texte » passe à la ligne). Vu sur
  l'émulateur avec la police système à 2.
- [x] 9g Titre « Foningo » et barre du bas : plus de texte coupé avec de
  gros caractères (libellés de la barre limités à 1,3). Vu sur
  l'émulateur à la largeur du S25, police système à 2 et « Grand ».
- [x] 9h Prêts : bouton + rempli avec la couleur d'accent. Vu sur
  l'émulateur dans les trois thèmes.
- [x] 9i Prêts vide : pas de barre de recherche. Vu sur l'émulateur.
- [x] 9j Prêts vide : pigeon au trait à la place de la coche. Vu sur
  l'émulateur.
- [x] 9k Icône de l'app : pigeon plein avec pattes (logo dans
  `docs/logo/`). Vu sur l'émulateur.
- [x] 9l Prêts vide : pigeon plein. Vu sur l'émulateur.
- [x] 9m Écran de démarrage sombre avec le thème Sombre (Android 13 et
  plus). Vu sur l'émulateur.
- [x] 9n Nouveau : petit pigeon à côté du titre. Vu sur l'émulateur.
- [x] 9o Bleu pigeon : accent plus vif (`#2F6FB7`), icône de l'app et
  logo compris. Vu sur l'émulateur.
- [x] 9p Jaune ambre : le « go » du titre, dans les trois thèmes. Vu
  sur l'émulateur.
- [x] 9q Anglais et français, textes revus. Vu sur l'émulateur.

Validés par l'auteur (28/12/2026) : thèmes Gris foncé et Sombre, texte
secondaire `#5C6F83`, écran Archive.

Vérifié sur l'émulateur (thème Sombre) : carte Échange absente, icônes
alignées, glisser-déposer, message « Annuler » affiché puis disparu
(moins de 6 s, durée non chronométrée). E-mail sans contact : Gmail
reçoit l'objet et le corps dans l'adresse.
Confirmé par l'auteur sur le Galaxy S25 : l'e-mail est pré-rempli.
Non vérifié : réglage d'accessibilité qui allonge le message, thèmes
clairs.

### 10. Publication (prévue à la fin, décision de l'auteur)

Skills : `foningo-dev`, `foningo-design`

- [ ] Clé de signature (section 0 et référence section 10)
- [ ] Politique de confidentialité : relire `docs/confidentialite.md`,
  choisir où l'héberger
- [ ] Relire `docs/play-store.md`, fournir l'adresse de contact
- [ ] Fiche Play en anglais (l'app est traduite, pas la fiche)
- [ ] Captures d'écran, icône 512×512, image 1024×500
- [ ] AAB signé, puis test interne

## Design à reporter dans Penpot

Skills : `foningo-design`

- [ ] Texte secondaire Bleu pigeon : `#7A8CA0` vers `#5C6F83`
- [ ] Accent Bleu pigeon : `#6E87A3` vers `#2F6FB7`
- [ ] 02 Prêts : bouton + rempli, pas de recherche quand c'est vide
- [ ] 04 Paramètres : ordre des cartes, accordéon, poignée à droite,
  carte Échange retirée, interrupteurs éteints
- [x] Écran 03 : avatars et prénoms gardés (décision du 23/12/2026), rien à changer
- [ ] Réexporter `docs/penpot/` après chaque changement de maquette

## Hors MVP

- v1.1 : parsing de dates en langage naturel (section 6)
- v1.1 : reconnaître plus de types dans Prêts (date, etc.), avec la
  partie déterministe. Aujourd'hui : lien, note, idée seulement
  (`prets/TypeElement.kt`). Un lien avec l'ampoule serait un bug.

## Idées proposées, non décidées

- Fermeture animée de la ligne archivée ou supprimée
- Vibration légère au balayage

## Décisions prises en autonomie

Choix faits sans l'auteur, avec la raison. Journal d'époque : en cas
d'écart, la référence fait foi.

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

### Ticket 5

- **Pile de navigation** (retour vers l'écran d'où l'on vient) : Actions,
  Archive et Paramètres s'ouvrent depuis plusieurs écrans. Chaque visite a
  un numéro (`ordre`) : sans lui, « + » rouvrait la note précédente au lieu
  d'une page blanche (bug trouvé à l'émulateur, test ajouté).
  Cela change aussi la décision du ticket 3 : le retour depuis Modifier
  ramène à Actions, pas à Prêts.
- **Réglages dans `SharedPreferences`**, sans DataStore : quelques
  valeurs, pas de dépendance de plus.
- **Actions actives par défaut** : toutes sauf les deux Markdown (qui
  demandent un fichier). Cela donne la maquette (WhatsApp actif,
  Markdown éteint) et laisse Copier et Partager joignables via « + ».
  Les quatre favorites restent SMS, E-mail, Calendrier, Tâche.
  Ordre : SMS, E-mail, Calendrier, Tâche, WhatsApp, Partager, Copier,
  Ouvrir le lien, Transformer, Markdown nouveau, Markdown ajouter.
- **Barre cachée tant que Nouveau est vide** : on n'envoie jamais à
  vide (règle du skill de design). Elle apparaît à la première lettre.
- **« + » ouvre une feuille en bas** (liste simple, icône et nom). Le
  bouton n'apparaît que s'il reste des actions actives.
- **Pas de test « l'app existe » avant d'ouvrir** : on lance l'intent et
  on attrape l'échec (`ActivityNotFoundException`). Plus simple et sans
  déclaration de visibilité des paquets.
- **E-mail** : première ligne = objet. Si elle dépasse 80 caractères,
  l'objet est coupé avec « … » et tout le texte va dans le corps, pour
  ne rien perdre. Sinon le corps est le reste.
- **Calendrier** : sélecteur de date Android classique, puis événement
  « toute la journée » dans l'agenda du téléphone (titre = première
  ligne, description = le reste). L'heure se règle dans l'agenda.
  Le sélecteur garde son thème Android : en thème Sombre il sera clair.
- **Tâche** : liste fixe d'apps connues (Google Tasks, Microsoft To Do,
  Todoist, TickTick, Samsung Reminder, Any.do). Une seule installée :
  ouverture directe. Plusieurs : liste Android limitée à elles. Aucune :
  message « Aucune app de tâches ». Seule cette liste de paquets doit
  être déclarée au système (`<queries>`).
- **Ouvrir le lien** : s'il y en a plusieurs, le premier. Sans lien :
  message « Pas de lien ».
- **Transformer** (liste exacte) : MAJUSCULES, minuscules, une seule
  ligne, retirer les espaces en trop, liste à puces. Le texte est
  remplacé sur place, avec « Annuler ».
- **Markdown** : « nouveau » demande où créer le fichier (nom tiré de la
  première ligne). « Ajouter » demande le fichier la première fois, puis
  le retient (accès permanent Android). Ajout = ligne vide puis la note.
  Si le fichier a disparu, il est oublié et le message
  « Fichier inaccessible » s'affiche : la note reste dans Prêts.
- **Archive après action** : l'élément quitte Prêts quand l'autre app
  s'ouvre (ou que le fichier est écrit), jamais en cas d'échec. Copier,
  Ouvrir le lien et Transformer n'archivent pas (tableau de la référence).
- **Message « Annuler » commun**, gardé dans l'application : il survit à
  l'aller-retour vers l'autre app, et son compte à rebours (6 s, 3 s depuis le 9c) ne
  tourne que quand Foningo est à l'écran.
- **Écran Archive (non validé)** : même liste que Prêts, sans recherche
  ni bouton +. Balayer vers la droite = restaurer, vers la gauche =
  supprimer, les deux annulables. « Vider » en haut à droite demande
  confirmation, car c'est le seul geste non annulable. Toucher un
  élément ouvre ses actions. À maquetter dans Penpot si vous aimez.
- **Prêts** : balayer vers la droite = archiver, vers la gauche =
  supprimer, avec « Annuler ». Les mêmes gestes existent comme actions
  TalkBack, car le balayage n'est pas accessible autrement.
- **Récents** : seulement les destinations qu'on connaît vraiment : apps
  de SMS, e-mail et agenda par défaut (si une seule app répond),
  WhatsApp, l'app de tâches (si une seule), fichiers Markdown. Jamais
  pour Partager (l'app choisie est inconnue). Un fichier Markdown
  récent sert toujours à **ajouter**, jamais à écraser. Quatre au
  maximum, du plus récent. Table `destination` (migration 1 vers 2
  testée avec des données).
- **Glisser les actions** : poignée à gauche (à droite depuis le 9b),
  aucun paquet externe.
  Pour TalkBack : actions « Monter » et « Descendre ».

### Ticket 6

- **Une seule porte d'entrée** : raccourcis, tuile et widget envoient
  la même demande (`NOUVEAU` ou `PRETS`) à `MainActivity`, qui passe
  en `singleTask` pour la recevoir même si l'app est déjà ouverte.
  « Nouveau » ouvre toujours une page **blanche** avec Prêts derrière :
  ce qui était en cours est déjà enregistré.
- **Raccourcis d'appui long** : Nouveau et Prêts.
- **Sélection de texte** : le menu s'appelle « Nouveau dans Foningo »
  (« Nouveau » seul est incompréhensible au milieu des autres apps).
  Il enregistre le texte comme un partage, sans ouvrir l'app, avec le
  même message discret. La référence ne dit pas si Foningo doit
  s'ouvrir : j'ai gardé le même comportement que le partage.
- **Tuile** : un tap ferme le volet et ouvre une page blanche.
  Sur Android 14 et plus, il faut passer un `PendingIntent` : les deux
  chemins existent (lint signale l'ancien, supprimé volontairement, car
  `minSdk` est 26).
- **Widget : dépendance `glance-appwidget` 1.1.1** (bibliothèque
  officielle Google). Elle apporte la façon de dessiner un widget avec
  Compose. Sans elle, il faut des `RemoteViews` en XML, plus long et
  plus fragile. Contenu : bouton « Nouveau » puis les 3 derniers
  éléments de Prêts. Toucher la liste ouvre Prêts.
- **Widget : limites connues** : il reste en Bleu pigeon quel que soit
  le thème choisi dans l'app (à relier au ticket 7), il utilise la
  police système (Glance ne charge pas Source Sans 3 simplement), et
  l'aperçu dans le sélecteur de widgets est une icône par défaut.
- **Widget à jour** : redessiné à chaque changement de Prêts tant que
  l'app tourne, sans mise à jour périodique (économie de batterie).

### Ticket 7

- **Thème** : 3 pastilles rondes, la coche sur le thème choisi. L'anneau
  de chaque pastille prend la couleur d'accent de son thème (sans cela,
  Gris foncé était presque invisible sur la carte). Rien dans la
  référence ne dit où poser le choix : première carte de Paramètres
  (deuxième depuis le 9e).
- **Thème système : non fait.** La question reste ouverte dans la
  référence. Les trois thèmes sont choisis à la main, Bleu pigeon par
  défaut. Si vous voulez « suivre le système », il faudra décider quel
  thème clair prend la place (Bleu pigeon ou Gris foncé).
- **Taille du texte** (réglage que la référence n'a pas défini) :
  Petit, Normal, Grand = 0,9 / 1 / 1,2 fois la taille choisie dans
  Android. On multiplie, on ne remplace jamais : « taille de texte
  système respectée » reste vrai. Les 3 boutons s'affichent à leur
  propre taille pour que le choix se voie.
- **Ouverture** (réglage que la référence n'a pas défini) : « Ouvrir sur
  Prêts » (interrupteur, éteint par défaut = page blanche, comme la
  maquette 01). Il ne touche que le lancement par l'icône : raccourci,
  tuile, widget et partage gardent leur écran.
- **Export** : Exporter ouvre une feuille avec trois choix, puis le
  sélecteur de fichiers d'Android. Pas de permission de stockage.
  - Markdown et Texte : seulement Prêts (ce qu'on veut relire).
  - JSON : Prêts **et archive**, pour tout retrouver. Les réglages ne
    sont pas dedans : ils dépendent du téléphone (fichiers Markdown
    mémorisés, apps installées).
  - Nom proposé : `foningo-AAAA-MM-JJ.json`.
- **Format JSON** : `format`, `version`, puis `elements` avec texte, date
  de création, de modification et d'archivage. La version permet de
  changer le format plus tard sans casser les anciens fichiers.
- **Import** : le fichier est lu et vérifié en entier avant d'écrire
  quoi que ce soit. Une seule note invalide refuse tout le fichier. Les
  notes entrent dans une seule transaction : toutes ou aucune. Une note
  déjà là (même texte, même date de création) n'est pas ajoutée deux
  fois, donc réimporter le même fichier ne double rien. Pas de
  confirmation avant d'ajouter, puisque l'import n'écrase jamais rien.
  Message : « Ajoutés : 1, déjà là : 8 ».
- **Dépendance de test `org.json:json`** : le `org.json` d'Android est
  vide dans les tests sur ordinateur. Sans elle, le lire/écrire JSON ne
  se teste pas. Elle n'est pas dans l'app. Alternative : écrire un
  lecteur JSON à la main, plus long et plus risqué.
- **Messages en Toast** et non dans le bandeau Annuler : on est sur
  l'écran Paramètres, il n'y a rien à annuler.
- **Pas fait** : le flash blanc au lancement en thème Sombre (écran de
  démarrage Android avant que l'app dessine) et le sélecteur de date
  qui reste clair en thème Sombre (voir ticket 5). Corriger l'un ou
  l'autre demande des choix de design : à décider.

### Ticket 8

- **Icône** : un pigeon blanc, de profil, sur le bleu d'accent du thème
  Bleu pigeon (`#6E87A3`). Dessiné à la main en vecteur, donc simple. Elle
  se lit bien en petit sur l'émulateur, mais je ne suis pas dessinateur :
  c'est le point à regarder en premier. Une version monochrome existe
  pour les icônes thématiques d'Android 13. Le fichier de dessin est
  `ic_launcher_pigeon.xml`, facile à remplacer par un vrai dessin.
- **Sauvegarde cloud désactivée** (`allowBackup=false`). La règle 6 de la
  référence dit que rien ne sort sans action de l'utilisateur : la
  sauvegarde automatique d'Android envoyait les notes vers Google sans
  qu'on le demande. Conséquence : changer de téléphone ne restaure plus
  les notes toute seule. Le remède était l'export JSON puis l'import,
  masqué depuis le 9a. Pour
  revenir en arrière, remettre `true` dans le manifeste.
- **Build réduit** (R8 et ressources) : 2,3 Mo au lieu de 14,9 Mo. Essayé
  sur l'émulateur, aucune règle spéciale n'a été nécessaire. Le fichier
  de règles est vide exprès, avec la consigne d'y ajouter une règle
  seulement quand un plantage le demande.
- **Permissions** : l'app ne demande aucune permission sensible et pas
  `INTERNET`. Mais le manifeste fusionné contient 4 permissions
  techniques venues de la bibliothèque du widget (voir
  `docs/play-store.md`). J'ai d'abord écrit « aucune permission » dans la
  politique, puis corrigé après avoir lu le manifeste final. Je ne les ai
  pas retirées : elles servent au widget, et le retirer pourrait le casser
  sans que je puisse le prouver ici.
- **Textes** : écrits dans l'esprit de la référence (mots simples, pas
  de promesse que l'app ne tient pas). La fiche dit « Sans compte » et
  « Aucun accès à Internet », vrais aujourd'hui. Elle ne dit jamais
  « envoyé ».
- **Public** : 13 ans et plus, non destiné aux enfants. C'est mon choix
  par défaut, à confirmer par l'auteur.

### Retours de l'auteur (après revue)

- **Rouge pour la suppression** : seule l'icône corbeille est rouge
  (geste de balayage), sans fond rouge. La règle du design dit « une
  seule couleur, aucun fond derrière » pour les icônes. Le bouton
  « Vider » de la confirmation est aussi en rouge. Le bouton « Vider » en
  haut de l'écran Archive reste neutre : il ouvre seulement la
  confirmation. Couleur ajoutée aux trois thèmes : `#C62828` en clair,
  `#FF8A80` en Sombre (contraste calculé : 4,8 à 5,2 en clair, 7,2 en Sombre,
  donc au-dessus de 4,5:1 ; vu à l'écran sur Bleu pigeon seulement).
- **Taille du texte** : une seule ligne, comme le thème. Le choix actif
  est en gras, les autres en gris. Plus de trois gros boutons.
- **Icône, thème** : inchangés, à la demande de l'auteur. L'icône
  définitive sera fournie plus tard.
- **Récents** : des personnes sont ajoutées (voir la section suivante).

### Récents avec des personnes

Demande de l'auteur : « SMS avec Annah » dans les récents, comme sur la
maquette 03 (rond avec initiale, petite icône, prénom). La référence
disait « pas de personnes au MVP » : elle est mise à jour.

- **Comment Foningo connaît Annah** : SMS, E-mail et WhatsApp ouvrent le
  sélecteur de contacts d'Android. Il ne demande aucune permission et ne
  donne que le contact choisi. Choix de l'auteur parmi trois options. Lire
  l'historique des SMS a été écarté : permission sensible, refusée par
  Google sans raison forte.
- **Coût** : un tap de plus la première fois pour une personne. Ensuite,
  un tap sur son prénom envoie directement.
- **Autre personne** (demandé ensuite par l'auteur) : un tap sur SMS,
  E-mail ou WhatsApp ouvre une feuille « Un contact » ou « Autre
  personne ». Le second ouvre l'app sans destinataire : l'utilisateur y
  tape le numéro. Rien n'est gardé en récent. Foningo n'a pas de champ de
  saisie de numéro : l'autre app en a déjà un, donc rien à ajouter ici.
  Vu sur l'émulateur avec SMS (« New conversation », champ « To » vide).
  Coût : un tap de plus, même pour un contact.
- **Stockage** : table `destination` existante, pas de migration. La clé
  est `contact:` + numéro ou adresse, le nom est le nom complet. Seuls les
  20 derniers sont gardés. Les anciens récents SMS/E-mail/WhatsApp (qui
  gardaient une app) ne sont plus affichés.
- **WhatsApp** : le numéro est mis au format international avec le pays
  du téléphone, puis ouvert par `wa.me`. Si le numéro ne peut pas être
  converti, WhatsApp s'ouvre sans destinataire. Non testé : pas de
  WhatsApp sur l'émulateur.
- **Vie privée** : nom et numéro restent sur le téléphone. Politique de
  confidentialité mise à jour.
- **Vérifié** : émulateur, contact « Annah Rakoto », SMS puis récent
  « Annah » puis envoi direct en un tap. Non vérifié : E-mail, WhatsApp,
  thèmes sombres, plusieurs numéros pour un même contact.

### Finitions sans intervention de l'auteur

- **Flash blanc au lancement en Sombre** : la couleur de fond de la fenêtre
  suit maintenant le thème choisi, avant le premier dessin de l'écran
  (`MainActivity`). Limite : l'écran de démarrage d'Android 12+ garde la
  couleur du thème XML (blanc). Le changer demanderait la bibliothèque
  `core-splashscreen` et un thème par réglage : pas fait, à décider. Non vu
  à l'œil : l'émulateur est trop lent pour voir un flash d'une image.
- **Sélecteur de date en Sombre** : un style sombre (`DialogueSombre`) est
  utilisé seulement quand le thème est Sombre. Vu sur l'émulateur. En
  clair, le sélecteur reste celui du système.
- **Widget** : il prend les couleurs du thème choisi et se redessine quand
  on change de thème. Non vu à l'écran : placer le widget dans le lanceur de
  l'émulateur par adb est trop fragile. La police reste celle du système
  (Glance ne sait pas charger Source Sans 3).
- **Gris foncé et Sombre contre la maquette** : j'ai lu les couleurs des 8
  écrans de la page Thèmes dans `Maquettes.penpot`. Les couleurs de fond,
  carte, barre, bordure, texte, texte secondaire et icônes sont les mêmes
  que dans `Couleurs.kt` pour les deux thèmes. Non comparés : les
  espacements et les tailles. Reste à valider à l'œil par l'auteur
  (section 10 de la référence).
- **Vérifié ensuite sur l'émulateur** : E-mail avec un contact (la liste
  montre l'adresse, Gmail s'ouvre, la base garde `contact:` + adresse et le
  nom) ; la feuille « Un contact / Autre personne » en thème Sombre ; les
  paramètres en Sombre ; l'interrupteur Récents coupé cache la ligne. Gmail
  s'est ouvert sur son écran d'accueil (pas de compte sur l'émulateur) : le
  destinataire dans le message n'a donc pas pu être vu. Toujours non testés :
  WhatsApp, export Texte à l'écran, plusieurs numéros pour un contact.
