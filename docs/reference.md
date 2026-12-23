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
   discrètes, aucun bruit visuel, pas de blabla sur les écrans.
   Un seul indice gardé : « Glisser pour déplacer ». Les messages
   courts d'erreur et d'écran vide restent permis.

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
- Icônes : **Material Symbols Outlined, regular partout**, graisse
  400, contour, fill 0, une seule couleur, aucun fond derrière,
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
  `#5C6F83`, accent `#6E87A3`, bordure `#DCE6EF`.
  - L'accent sert aux icônes, jamais aux petits textes.
- Thème **Gris foncé** : c'est la couleur du **texte** (quasi noir
  `#1C1E21`) sur interface claire, cartes et barre en gris très
  léger. Ce n'est pas un thème sombre.
- Thème **Sombre** : interface entière sombre, fond quasi noir
  `#121417`, cartes `#1C2026`, texte clair, icônes en clair
  discret `#A9BCCD`.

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
  par action, hauteur totale de l'emplacement minimale, avec des
  zones tactiles d'au moins 48 dp.
- **02 Prêts** : liste chronologique inverse, recherche
  instantanée, bouton **+** rond d'ajout, menu ⋯. Icône de chaque
  item automatique selon le contenu détecté, aucun choix manuel,
  pas de labels au MVP. Appui sur un élément = ses actions
  (favorites, Modifier, Plus), pas d'ouverture directe en
  édition. Swipe archiver, suppression, toutes deux annulables,
  état vide soigné.
- **03 Actions** : même écran que Nouveau à un clavier près,
  contenu affiché en plein texte, même barre d'actions au même
  emplacement et à la même taille (favorites puis +), **Modifier**
  à part au-dessus, et **ligne de récents** entre Modifier et la
  barre.
  - Au MVP, les récents sont des **destinations** : apps et
    fichiers Markdown utilisés depuis Foningo. Icône regular
    générique, nom dessous, aucun titre.
  - Vide au départ, se remplit à l'usage, désactivable
    (« Récents »).
  - Pas de personnes au MVP : quand le destinataire est choisi
    dans l'autre app, Foningo ne le connaît pas. Les suggestions
    de destinataires du système Android ne sont pas récupérables
    par une autre app, ne pas tenter.
- **04 Paramètres** : carte Thème (3 pastilles rondes Bleu pigeon
  / Gris foncé / Sombre, sélectionnée avec coche), carte Actions
  (toutes les actions dans la même carte, poignées de glisser à
  gauche, interrupteurs à droite, **même espacement partout**,
  séparateur **légèrement plus épais** entre les 4 premières et
  le reste, aucun texte explicatif), carte sans titre avec
  « Archiver après action » et « Récents », simples interrupteurs
  sans poignée. Taille de texte, ouverture et export/import
  restent à maquetter.
- Menu ⋯ dans l'en-tête de Nouveau, Prêts et Actions, menant à
  l'archive et aux paramètres. L'écran archive lui-même n'est pas
  encore maquetté : le proposer à l'auteur avant de l'inventer.

## 5. Comportements

- **Archivage automatique après action** : l'élément quitte Prêts
  et part dans l'archive. Configurable, activé par défaut,
  toujours annulable.
  - Se déclenche quand l'autre app s'ouvre ou que le fichier est
    écrit. Foningo ne prétend pas savoir si l'envoi a abouti et
    n'affiche jamais « envoyé ».
  - Archivent : Partager, WhatsApp, E-mail, SMS, Calendrier,
    Tâche, Markdown nouveau, Markdown ajouter.
  - N'archivent pas : Copier, Ouvrir le lien, Transformations.
- **Échec d'une action** : l'élément reste dans Prêts, avec un
  message court.
- **Brouillon vide** : jamais enregistré.
- **Actions activables** : chaque action activable/désactivable
  dans les paramètres, seules les actives sont visibles.
- **Ordre des actions** : glisser-déposer dans les paramètres,
  les 4 premières sont les favorites affichées, le reste dans
  le « + ».
- **Réception par partage** : Foningo cible de partage Android
  (texte et liens), confirmation discrète sans quitter l'app
  d'origine. Le titre du lien est gardé si l'app d'origine le
  fournit ; Foningo ne contacte jamais le site pour le trouver.
- **Import** : ajoute aux éléments existants, sans les écraser.
  Un import raté ne modifie rien.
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
- Confidentialité : aucune requête réseau faite par Foningo.
  Rien ne sort sans action de l'utilisateur.
- Sauvegarde automatique Android vers le compte Google :
  désactivée au MVP. L'export est le moyen de sauvegarde.
- Export Markdown / texte / JSON, import JSON (exporter puis
  réimporter dans une app vide restitue Prêts à l'identique).
- Tests sur Galaxy S25 de l'auteur.
- Hors périmètre MVP : synchro/comptes/cloud, parsing de dates
  (v1.1, règles déterministes FR puis EN, corpus Duckling/Chrono,
  aperçu toujours visible avant création d'événement), personnes
  dans les récents, actions personnalisées/workspaces/scripting,
  collaboration, Wear OS, iOS, web, IA.

## 7. Ordre de travail (tickets)

1. **Squelette** : projet Kotlin/Compose, navigation, thèmes,
   s'ouvre sur Nouveau vide.
2. **Nouveau** : page blanche, clavier levé, sauvegarde auto,
   compteur, dictée. Écrire, fermer, rouvrir : l'élément est
   dans Prêts.
3. **Prêts** : liste, recherche, +, icônes auto, swipe annulable,
   appui = écran Actions avec Modifier, Copier et Partager.
   Traiter 10 brouillons en moins de 2 minutes sans menu.
4. **Réception par partage** : partager une vidéo YouTube vers
   Foningo prend moins de temps que s'envoyer un e-mail.
5. **Envoyer**, en quatre étapes :
   - **5a Actions** : les autres actions intégrées, app absente
     et échecs compris.
   - **5b Barre** : favorites, +, actions activables et
     glissables dans les paramètres.
   - **5c Archivage** : archivage après action, annulation,
     réglage, écran archive une fois maquetté et validé.
   - **5d Récents** : ligne de destinations et réglage.
6. **Surfaces système** : widget, tuile, raccourcis, sélection
   de texte. Noter depuis l'écran d'accueil en 1 tap.
7. **Réglages et export** : choix du thème, taille de texte,
   ouverture, export/import.
8. **Finition** : icône pigeon, fiche Play Store FR (mots-clés
   « capture rapide », « brouillons », « notes rapides »),
   confidentialité (données locales, aucune requête réseau),
   publication.

## 8. Comment travailler avec l'auteur

- L'auteur ne maîtrise pas encore Kotlin ni l'environnement
  Android. **Expliquer chaque brique à sa première apparition**,
  avant de la coder : ce qu'on fait, comment, pourquoi. Ensuite,
  n'expliquer que ce qui change. Pas de vibe-coding aveugle, pas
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
- Toute nouvelle décision validée se consigne dans ce document,
  pas seulement dans le code ou la maquette.

## 9. Rejeté

Ne pas reproposer :

- Barre d'onglets, écran d'envoi vide.
- Petites cartes par action, fond derrière les icônes.
- Icônes des applications.
- Dossiers, labels manuels, choix manuel de l'icône.
- Texte explicatif sur les écrans.
- Achat unique, services IA.

## 10. À valider ou à maquetter

Ne pas traiter ces points comme acquis. Demander à l'auteur avant
de coder ce qui en dépend.

- Palettes Gris foncé et Sombre, à valider à l'œil.
- Texte secondaire `#5C6F83` (remplace `#7A8CA0`, trop clair),
  à valider à l'œil puis à reporter dans Penpot.
- Récents limités aux destinations : maquette de l'écran 03 à
  mettre à jour (avatars et prénoms à retirer).
- Écran archive.
- Paramètres : taille de texte, ouverture, export/import.
- Réglage « ouverture » : définir ce qu'il propose.
- Tâche : que faire si plusieurs apps de tâches sont installées,
  ou aucune.
- Export JSON : inclure ou non l'archive et les réglages.
