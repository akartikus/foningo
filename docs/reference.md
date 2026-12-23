# Foningo — document de référence pour Claude

À lire en entier avant de coder. Ce document fait foi, avec la
maquette Penpot. En cas de contradiction entre un dessin et ce
document, ce document gagne et le signaler à l'auteur.

## 1. Le produit

**Foningo** (pigeon malgache, pigeon voyageur) : un seul endroit
pour noter, puis envoyer au bon endroit. Application Android
inspirée de Drafts (iOS), adaptée à Android avec ses intents.

- Ce n'est ni un lieu de sauvegarde, ni un outil de partage ou de
  collaboration. C'est une gare de triage : le texte entre vite,
  repart au bon endroit, la liste se vide.
- Formulation de l'auteur : « la fonctionnalité reste simple : on
  interface d'autres applications et fonctions à partir d'un seul
  endroit ». Foningo ne réinvente ni le mail, ni le calendrier, ni
  les tâches ; il branche, depuis un seul endroit.
- Condition principale : **simple et pratique, pas une usine à
  gaz**. Si une fonction demande un tutoriel, elle ne rentre pas.
- **Aucun service IA**, aucun coût par requête. Français d'abord,
  anglais ensuite. Ne jamais utiliser le nom « Drafts » pour l'app.
- Problème réel : l'auteur s'envoie des e-mails et messages à
  lui-même (tutoriels, vidéos d'astuces) qui se retrouvent
  enterrés dès l'envoi. Public : switchers iPhone → Android ayant
  perdu Drafts, utilisateurs qui capturent plusieurs fois par jour.
  Hors cible : capture occasionnelle, Google Keep suffit.
- Modèle économique : MVP gratuit, tout en local, aucun compte,
  aucun backend. Phase 2 : abonnement pour des services serveur
  (synchro, cloud, e-mail vers la liste, à définir). Pas d'achat
  unique. Le risque principal est l'adoption, pas la technique.

## 2. Principes non négociables

1. Noter en moins de 5 secondes, envoyer en moins de 10.
2. Écrire d'abord, décider après. Aucun dossier, aucune hiérarchie.
3. Le succès, c'est zéro élément dans « Prêts ».
4. Texte brut et liens uniquement. Pas de riche, pas d'images.
5. Données locales au MVP, texte exportable, aucun enfermement.
6. Le plus simple et épuré possible : minimum visible par défaut,
   le reste s'active dans les paramètres.
7. **Mots simples uniquement à l'écran.** Si un mot demande une
   explication, il ne rentre pas. Bannis à l'écran : « inbox »,
   « capture », « routage », « envoi ». Mots validés : **Nouveau**
   (l'éditeur), **Prêts** (la liste), **Envoyer** (l'action),
   **Modifier**, **Archiver après action**, **Récents**.
8. Interface épurée inspirée iOS, couleurs très légères et
   discrètes, aucun bruit visuel, pas de blabla sur les écrans
   (un seul indice gardé : « Glisser pour déplacer »).

## 3. Maquette Penpot

Projet Penpot **Foningo**, fichier de maquettes, deux pages :

- Page principale : les 4 écrans en thème **Bleu pigeon** (défaut).
- Page **Thèmes** : les 4 écrans en **Gris foncé** et en **Sombre**.

Connexion MCP (un seul client à la fois sur le fichier) :

```bash
claude mcp add --transport http penpot "https://design.penpot.app/mcp/stream?userToken=CLE_MCP"
```

Clé dans Penpot : Ton compte → Intégrations → MCP Server. Ne
jamais committer la clé. Fichier ouvert dans Penpot, puis
Fichier → MCP Server → Connect, onglet laissé ouvert : le MCP
agit sur la page ouverte.

### Design system

- Cadres Android 412 × 915, marges latérales 24, rayon des cartes
  16, bordures fines 1 px.
- Police : **Source Sans 3** (validée sur maquettes). Échelle :
  titre d'écran 32 semibold, texte saisi 28, item de liste 17,
  label d'action 12, secondaire 14.
- Icônes : **Material Symbols Outlined, regular partout**, trait
  fin, contour, fill 0, une seule couleur, aucun fond derrière,
  y compris les items de Prêts et les Paramètres. Jamais les
  icônes des applications : équivalent générique + label qui dit
  l'app (WhatsApp = `forum` + label « WhatsApp »).
  - Actions : SMS `sms`, E-mail `mail`, Calendrier
    `calendar_month`, Tâche `check_box`, WhatsApp `forum`,
    Copier `content_copy`, Partager `ios_share`, Markdown nouveau
    `markdown_document`, Markdown ajouter `markdown_paste`,
    Ouvrir le lien `open_in_new`, Transformations `text_fields`.
  - Interface : Modifier `edit`, Plus `add`, Récents `history`,
    Archive `archive`, Paramètres `settings`, Recherche `search`,
    Dictée `mic`, Glisser `drag_indicator`, Menu `more_horiz`,
    Retour `chevron_left`, items Prêts selon contenu détecté
    (`link`, `lightbulb`, `description`…).
- Tokens Bleu pigeon (défaut) : fond `#FFFFFF`, carte `#F2F6FA`,
  barre d'actions `#EDF2F8`, texte `#33475B`, texte secondaire
  `#7A8CA0`, accent `#6E87A3`, bordure `#DCE6EF`.
- Thème **Gris foncé** : c'est la couleur du **texte** (quasi noir
  `#1C1E21`) sur interface claire, cartes et barre en gris très
  léger. Ce n'est pas un thème sombre.
- Thème **Sombre** : interface entière sombre, fond quasi noir
  `#121417`, cartes `#1C2026`, texte clair, icônes en clair
  discret `#A9BCCD`.
- Les palettes Gris foncé et Sombre sont des propositions
  cohérentes, à faire valider à l'œil par l'auteur.

## 4. Écrans et navigation

Navigation type app mail, **pas de barre d'onglets**. L'envoi
n'est pas un onglet : on envoie depuis un texte saisi ou un
élément choisi, jamais un écran d'envoi vide.

- **01 Nouveau** : l'app s'ouvre sur page blanche, clavier levé,
  sauvegarde automatique à chaque frappe, compteur de mots
  discret, dictée système. Retour ← vers Prêts, menu ⋯ en
  en-tête. **Barre d'actions basse et fine** au-dessus du clavier
  système (le clavier n'est pas à nous, c'est Gboard ou autre ;
  on pose notre barre sur sa hauteur, elle descend au bas quand
  le clavier se ferme) : favorites SMS, E-mail, Calendrier,
  Tâche, puis **+**, icône regular + label dessous, fin
  séparateur au-dessus, fond très léger, **pas de petites cartes**
  par action, hauteur totale de l'emplacement minimale.
- **02 Prêts** : liste chronologique inverse, recherche
  instantanée, bouton **+** rond d'ajout, menu ⋯. Icône de chaque
  item automatique selon le contenu détecté, aucun choix manuel,
  pas de labels au MVP. Appui sur un élément = ses actions
  (favorites, Modifier, Plus), pas d'ouverture directe en
  édition. Swipe archiver, suppression, état vide soigné.
- **03 Actions** : même écran que Nouveau à un clavier près,
  contenu affiché en plein texte, même barre d'actions au même
  emplacement et à la même taille (favorites puis +), **Modifier**
  à part au-dessus, et **ligne de récents** propre à Foningo
  entre Modifier et la barre : destinataires/destinations
  fréquents appris de l'usage dans l'app, avatars initiales +
  badge regular de l'app, prénom dessous, aucun titre. Vide au
  départ, se remplit à l'usage, désactivable (« Récents »). Les
  suggestions de destinataires du système Android ne sont pas
  récupérables par une autre app, ne pas tenter.
- **04 Paramètres** : carte Thème (3 pastilles rondes Bleu pigeon
  / Gris foncé / Sombre, sélectionnée avec coche), carte Actions
  (toutes les actions dans la même carte, poignées de glisser à
  gauche, interrupteurs à droite, **même espacement partout**,
  séparateur **légèrement plus épais** entre les 4 premières et
  le reste, aucun texte explicatif), carte sans titre avec
  « Archiver après action » et « Récents », simples interrupteurs
  sans poignée.
- Menu ⋯ dans l'en-tête de Nouveau, Prêts et Actions, menant à
  l'archive et aux paramètres. L'écran archive lui-même n'est pas
  encore maquetté : le proposer à l'auteur avant de l'inventer.

## 5. Comportements validés

- **Archivage automatique après action** : une fois partagé/
  envoyé, l'élément quitte Prêts et part dans l'archive.
  Configurable, activé par défaut.
- **Actions activables** : chaque action activable/désactivable
  dans les paramètres, seules les actives sont visibles.
- **Ordre des actions** : glisser-déposer dans les paramètres,
  les 4 premières sont les favorites affichées, le reste dans
  le « + ».
- **Réception par partage** : Foningo cible de partage Android
  (texte et liens), confirmation discrète sans quitter l'app
  d'origine, titre du lien récupéré si possible.
- Actions intégrées MVP : copier, partager, WhatsApp, e-mail
  (1re ligne = objet), SMS, événement calendrier (sélecteur de
  date classique), tâche (partage ciblé vers l'app de tâches
  installée), nouveau fichier Markdown, ajouter à un fichier
  Markdown, ouvrir les liens, transformations de texte simples.
  Chaque action aboutit en 1 à 2 taps depuis un brouillon ouvert.

## 6. Technique

- **Kotlin natif + Jetpack Compose**. Stockage local Room,
  recherche plein texte. Widgets Glance, tuile Quick Settings
  TileService, intent filters pour le partage et les raccourcis.
- Aucun backend au MVP. Surfaces système : widget écran
  d'accueil (Nouveau + Prêts), tuile Quick Settings, raccourcis
  appui long, « Nouveau » dans le menu de sélection de texte.
- Export Markdown / texte / JSON, import JSON (exporter puis
  réimporter restitue Prêts à l'identique).
- Tests sur Galaxy S25 de l'auteur.
- Hors périmètre MVP : synchro/comptes/cloud, parsing de dates
  (v1.1, règles déterministes FR puis EN, corpus Duckling/Chrono,
  aperçu toujours visible avant création d'événement), actions
  personnalisées/workspaces/scripting, collaboration, Wear OS,
  iOS, web, IA.

## 7. Ordre de travail (tickets)

1. **Squelette** : projet Kotlin/Compose, navigation, thèmes,
   s'ouvre sur Nouveau vide.
2. **Nouveau** : page blanche, clavier levé, sauvegarde auto,
   compteur, dictée. Écrire, fermer, rouvrir : l'élément est
   dans Prêts.
3. **Prêts** : liste, recherche, +, icônes auto, appui = actions,
   swipe. Traiter 10 brouillons en moins de 2 minutes sans menu.
4. **Réception par partage** : partager une vidéo YouTube vers
   Foningo prend moins de temps que s'envoyer un e-mail.
5. **Envoyer** : actions intégrées, barre favorites, activables,
   glissables, archivage configurable, ligne de récents.
6. **Surfaces système** : widget, tuile, raccourcis, sélection
   de texte. Noter depuis l'écran d'accueil en 1 tap.
7. **Réglages et export** : thèmes, taille de texte, ouverture,
   Archiver après action, Récents, export/import.
8. **Finition** : icône pigeon, fiche Play Store FR (mots-clés
   « capture rapide », « brouillons », « notes rapides »),
   confidentialité (données locales, rien ne sort), publication.

## 8. Comment travailler avec l'auteur

- L'auteur ne maîtrise pas encore Kotlin ni l'environnement
  Android. **Expliquer chaque brique avant de la coder** : ce
  qu'on fait, comment, pourquoi. Pas de vibe-coding aveugle, pas
  de résultats sans compréhension. Valider un point à la fois.
- Réponses en français, directes, sans préambule inutile.
- **Ne jamais présenter une supposition comme un fait vérifié.**
  Dire ce qui est prouvé, ce qui ne l'est pas, et ce qui
  permettrait de vérifier. Vaut pour le code, les API Android et
  les disponibilités (marque, domaine).
- Nom Foningo verrouillé le 23 décembre 2026. Contrôles directs
  déjà faits : INPI 0, EUIPO/TMview 0, pas d'app exacte sur le
  Play Store FR, foningo.app et foningo.fr affichés disponibles
  chez Gandi, foningo.com indisponible, rien acheté ni déposé.
  Ce n'est pas une clearance juridique (marques similaires ou
  phonétiques non exclues) : recherche d'antériorité avant
  engagement public, achat du domaine non fait.
- Toute nouvelle décision validée se consigne dans les specs,
  pas seulement dans le code ou la maquette.
