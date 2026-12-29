# Foningo — document de référence pour Claude

À lire en entier avant de coder. Si un dessin Penpot contredit ce
document, suivre ce document et signaler l'écart à l'auteur.

## 1. Le produit

**Foningo** (pigeon malgache, pigeon voyageur) : un seul endroit
pour noter, puis envoyer au bon endroit. Application Android
inspirée de Drafts (iOS), adaptée aux intents Android. Ne jamais
utiliser le nom « Drafts » pour l'app.

- **Une gare de triage** : le texte entre vite, repart au bon
  endroit, la liste se vide. Ni lieu de sauvegarde, ni outil de
  partage ou de collaboration.
- **Foningo branche, il ne réinvente pas** : il interface d'autres
  applications et fonctions, sans refaire le mail, le calendrier ou
  les tâches.
- **Problème réel** : l'auteur s'envoie des e-mails et messages à
  lui-même (tutoriels, vidéos d'astuces), enterrés dès l'envoi.
- **Public** : switchers iPhone → Android ayant perdu Drafts,
  personnes qui notent plusieurs fois par jour. Hors cible :
  usage occasionnel, Google Keep suffit.
- **Langues** : interface en anglais (par défaut) et en français,
  selon la langue du téléphone. Parsing de dates : français
  d'abord, anglais ensuite.
- **Modèle** : MVP gratuit. Phase 2 : abonnement pour des services
  serveur (synchro, cloud, e-mail vers la liste, à définir).
- Le risque principal est l'adoption, pas la technique.

## 2. Principes non négociables

1. Noter en moins de 5 secondes, envoyer en moins de 10. Chaque
   action aboutit en 1 à 2 taps depuis un brouillon ouvert.
2. Écrire d'abord, décider après.
3. Le succès, c'est zéro élément dans « Prêts ».
4. **Simple et pratique, pas une usine à gaz.** Si une fonction
   demande un tutoriel, elle ne rentre pas. Minimum visible par
   défaut, le reste s'active dans les paramètres.
5. Texte brut et liens uniquement. Pas de riche, pas d'images.
6. **Tout reste local au MVP** : ni compte, ni backend, ni requête
   réseau, ni analytics, ni crash reporting. Rien ne sort sans
   action de l'utilisateur. Changer cela demande une décision
   explicite de l'auteur et une politique de confidentialité à jour.
7. **Aucun service IA**, aucun coût par requête.
8. Texte exportable, aucun enfermement.
9. **Mots simples à l'écran.** Si un mot demande une explication,
   il ne rentre pas.
   - Bannis : « inbox », « capture », « routage », « envoi ».
   - Validés : **Nouveau** (l'éditeur), **Prêts** (la liste),
     **Envoyer** (l'action), **Modifier**, **Archiver après
     action**, **Récents**.
10. **Interface épurée inspirée iOS**, couleurs très légères et
    discrètes, aucun bruit visuel. Seuls textes d'aide permis :
    l'indice de Nouveau, « Glisser pour déplacer » et les messages courts d'erreur ou
    d'écran vide.

## 3. Design

### Maquette Penpot

Projet **Foningo**, un fichier, deux pages : la principale (les 4
écrans en Bleu pigeon) et **Thèmes** (les 4 écrans en Gris foncé
et en Sombre).

```bash
claude mcp add --transport http penpot "https://design.penpot.app/mcp/stream?userToken=CLE_MCP"
```

- Clé : Ton compte → Intégrations → MCP Server. Ne jamais la
  committer.
- Sans MCP (accès bloqué ou Penpot fermé) : lire le dossier
  `docs/penpot/`, **seulement quand on travaille sur le design**
  (écran, couleur, texte, icône, maquette). Sinon, ne pas l'ouvrir.
  `Maquettes.penpot` est la source complète (zip de JSON : couleurs,
  polices, mesures, composants). Les 4 SVG (`01 Nouveau`, `02 Prêts`,
  `03 Actions`, `04 Paramètres`) donnent le rendu des écrans de la
  page principale. Ces fichiers ne se mettent pas à jour seuls :
  l'auteur les réexporte à la demande, et Claude doit lui demander
  de le faire quand la maquette a changé.
- Connexion : ouvrir le fichier, puis Fichier → MCP Server →
  Connect, et laisser l'onglet ouvert. Le MCP agit sur la page
  ouverte, avec un seul client à la fois sur le fichier.

### Mesures et texte

- Cadres Android 412 × 915, marges latérales 24, bordures 1 px.
- Rayons (ceux de la maquette) : 8 pour les boutons d'action, 14
  pour les interrupteurs, 16 pour les cartes.
- **Source Sans 3** : titre d'écran 32 semibold, texte saisi 28,
  item de liste 17, secondaire 14, label d'action 12.

### Icônes

**Material Symbols Outlined, regular partout**, y compris dans
Prêts et Paramètres : graisse 400, contour, fill 0, une seule
couleur, aucun fond derrière. Une app est représentée par une icône
générique et un label qui la nomme, jamais par sa propre icône.

- Actions : voir le tableau de la section 5.
- Interface : Modifier `edit`, Plus `add`, Récents `history`,
  Archive `archive`, Paramètres `settings`, Recherche `search`,
  Dictée `mic`, Glisser `drag_indicator`, Menu `more_horiz`,
  Retour `chevron_left`.
- Items de Prêts : automatique selon le contenu détecté (`link`,
  `lightbulb`, `description`…), jamais choisie à la main.

### Logo

- Icône de l'app : pigeon plein avec ses pattes, sans le nom.
- Logo avec le nom : `docs/logo/foningo-logo-final.svg`.
- En-tête de Nouveau : petit pigeon à côté de « Foningo », dans la
  couleur d'accent du thème.
- Écran de démarrage : fond sombre avec le thème Sombre, à partir
  d'Android 13. Blanc sinon.

### Thèmes

Mêmes écrans, seules les couleurs changent.

Valeurs relevées dans `docs/penpot/Maquettes.penpot` (23/12/2026).

| Rôle | Bleu pigeon (défaut) | Gris foncé | Sombre |
|---|---|---|---|
| Fond | `#FFFFFF` | `#FFFFFF` | `#121417` |
| Carte | `#F2F6FA` | `#F4F4F5` | `#1C2026` |
| Barre d'actions | `#EDF2F8` | `#ECECEE` | `#1A1E24` |
| Bordure | `#DCE6EF` | `#E3E3E6` | `#2A3038` |
| Texte | `#33475B` | `#1C1E21` | `#EEF1F5` |
| Texte secondaire | `#5C6F83` (*) | `#6B7280` | `#9AA6B5` |
| Icônes (accent) | `#2F6FB7` (**) | `#3F454D` | `#A9BCCD` |
| Suppression (rouge) | `#C62828` | `#C62828` | `#FF8A80` |
| « go » du titre (jaune ambre) | `#F5B83D` | `#F5B83D` | `#F5B83D` |

- (*) La maquette a encore `#7A8CA0`, trop clair : à reporter dans
  Penpot. Les autres valeurs de Gris foncé et Sombre sont identiques
  dans la maquette et dans le code (vérifié le 23/12/2026).
- (**) Bleu plus vif, choisi par l'auteur (28/12/2026). La maquette a
  encore `#6E87A3`.
- Jaune ambre (décision de l'auteur, 28/12/2026) : seulement le
  « go » du titre « Foningo », dans les trois thèmes. Le pigeon,
  l'icône de l'app et le logo restent sans jaune.
- Bleu pigeon : l'accent sert aux icônes, jamais aux petits textes.
- Suppression : seule l'icône corbeille (balayage) et le bouton de
  confirmation « Vider » sont en rouge, jamais de fond rouge. Contraste
  calculé : 4,8 à 5,2 en clair, 7,2 en Sombre.
- Interrupteur éteint : contour et rond en texte secondaire, pour
  rester visible (3:1).
- Trois thèmes choisis à la main : Foningo ne suit pas le thème du
  système pour le moment (décision de l'auteur).
- Gris foncé : interface claire, texte quasi noir.
- Sombre : interface entière sombre.

### Accessibilité

- Libellé TalkBack pour chaque icône seule.
- Contraste vérifié sur les trois thèmes.
- Taille de texte système respectée.
- Zones tactiles d'au moins 48 dp.

## 4. Écrans et navigation

Navigation type app mail. On envoie toujours depuis un texte saisi
ou un élément choisi. Le menu ⋯ en en-tête de Nouveau, Prêts et
Actions mène à l'archive et aux paramètres.

**Barre d'actions**, identique sur Nouveau et Actions (même place,
même taille) : les 4 favorites puis **+** pour le reste, icône et
label dessous, fin séparateur au-dessus, fond très léger, hauteur
minimale. Avec de gros caractères, les libellés de la barre arrêtent
de grandir à 1,3 fois : cinq côte à côte ne tiennent pas au-delà
(décision de l'auteur, 28/12/2026).

- **01 Nouveau** : l'app s'ouvre sur une page blanche, clavier
  levé. Sauvegarde automatique à chaque frappe, compteur de mots
  discret, dictée système, retour ← vers Prêts. La barre se pose
  au-dessus du clavier système et descend en bas quand il se ferme.
- **02 Prêts** : liste chronologique inverse, recherche
  instantanée, bouton **+** rond d'ajout, rempli avec la couleur
  d'accent, état vide soigné, sans barre de recherche. Appui
  sur un élément = écran Actions, jamais l'édition directe. Swipe
  pour archiver, suppression, toutes deux annulables.
- **03 Actions** : comme Nouveau, sans clavier. Contenu en plein
  texte, puis **Modifier** à part, la **ligne de récents** et la
  barre d'actions.
  - Récents = **destinations** utilisées depuis Foningo : apps,
    fichiers Markdown et **personnes**. Aucun titre. Vide au départ,
    se remplit à l'usage.
  - Personnes (décision de l'auteur, 23/12/2026) : pour SMS, E-mail
    et WhatsApp, un tap propose « Un contact » (liste des contacts
    d'Android, sans permission) ou « Autre personne » (l'app s'ouvre
    sans destinataire, rien n'est gardé). Pour un contact, Foningo
    ouvre ensuite l'app adressée à la personne et la garde en récent : rond avec l'initiale, petite icône de
    l'action, prénom dessous. Un tap dessus envoie directement. Les
    20 derniers sont gardés. Pas de photo, pas de lecture du carnet.
  - Apps et fichiers : icône générique, nom dessous (Calendrier,
    Tâche, Markdown).
- **04 Paramètres**, cartes dans cet ordre : Actions, Thème, Taille
  du texte, Options avancées.
  - Carte Actions : toutes dans la même carte, icônes alignées avec
    celles des autres cartes, poignée de glisser puis interrupteur
    à droite, même espacement partout,
    séparateur légèrement plus épais après les 4 premières.
  - Carte Thème : 3 pastilles rondes, coche sur la sélection.
  - Carte Taille du texte : une seule ligne discrète, Petit, Normal,
    Grand, le choix actif en gras, les autres en gris.
  - Carte « Options avancées » : accordéon fermé par défaut avec
    « Ouvrir sur Prêts », « Archiver après action » et « Récents »,
    simples interrupteurs sans poignée.
  - Carte Échange : Exporter (Markdown, texte, JSON) et Importer
    (JSON). Masquée pour le moment (décision de l'auteur,
    28/12/2026).
- **05 Archive** (proposée puis validée par l'auteur) : balayer à
  droite restaure vers Prêts, à gauche supprime (icône rouge), « Vider »
  demande confirmation. Seul geste non annulable : vider.

## 5. Comportements

### Actions du MVP

| Action | Icône | Précision | Archive |
|---|---|---|---|
| SMS | `sms` | contact choisi ou autre personne | oui |
| E-mail | `mail` | 1re ligne = objet ; contact choisi ou autre personne | oui |
| Calendrier | `calendar_month` | sélecteur de date classique | oui |
| Tâche | `check_box` | partage ciblé vers l'app de tâches installée | oui |
| WhatsApp | `forum` | contact choisi ou autre personne | oui |
| Partager | `ios_share` | | oui |
| Nouveau Markdown | `markdown_document` | crée un fichier | oui |
| Ajouter au Markdown | `markdown_paste` | ajoute à un fichier | oui |
| Copier | `content_copy` | | non |
| Ouvrir le lien | `open_in_new` | | non |
| Transformations | `text_fields` | transformations de texte simples | non |

- **Choix et ordre** : chaque action s'active et se déplace dans
  les paramètres. Seules les actives sont visibles, les 4 premières
  sont les favorites. Par défaut : SMS, E-mail, Calendrier, Tâche.
- **Archivage après action** : l'élément quitte Prêts pour
  l'archive quand l'autre app s'ouvre ou que le fichier est écrit.
  Activé par défaut, désactivable, toujours annulable. Foningo ne
  sait pas si l'envoi a abouti et n'affiche jamais « envoyé ».
- **Échec** : l'élément reste dans Prêts, avec un message court.

### Cas particuliers

En place, essayés par l'auteur sur le Galaxy S25 (28/12/2026).

- **Tâche** : une seule app installée, elle s'ouvre ; plusieurs,
  liste d'Android ; aucune, message « Aucune app de tâches installée ».
- **WhatsApp absent** : message court.
- **E-mail** : une première ligne de plus de 80 caractères est coupée
  dans l'objet, et tout le texte va dans le corps.
- **Ouvrir le lien** : le premier s'il y en a plusieurs ; sans lien,
  « Aucun lien trouvé ».
- **Transformations** : MAJUSCULES, minuscules, une seule ligne,
  retirer les espaces en trop, liste à puces. Annulable.
- **Markdown** : « nouveau » demande où créer le fichier ;
  « ajouter » demande le fichier une fois puis le retient.

### Prêts et Nouveau

- Indice de Nouveau : « Écrire d'abord,
  décider après… ». Prêts vide : pigeon
  plein et « Rien à traiter ».
- Ordre par création, la plus récente en haut. Pas de date affichée.
- Recherche sans accents ni majuscules.

### Entrée et sortie du texte

- **Brouillon vide** : jamais enregistré.
- **Réception par partage** : texte et liens, confirmation discrète
  sans quitter l'app d'origine. Le titre du lien est gardé si cette
  app le fournit, jamais cherché sur le site. Le même texte encore
  dans Prêts n'est pas ajouté deux fois.
- **Export** : Markdown et texte (Prêts seulement), JSON (Prêts et
  archive, sans les réglages).
- **Import JSON** : ajoute aux éléments existants sans les écraser.
  Un import raté ne modifie rien. Exporter puis réimporter dans une
  app vide restitue Prêts à l'identique.

## 6. Parsing de dates en langage naturel (v1.1)

Hors MVP, mais fonction centrale du produit : une phrase écrite
comme on parle devient un événement ou une tâche datée, sans
formulaire. Dès le MVP, l'architecture des actions doit permettre
ce pré-remplissage sans refonte.

- « Dentiste demain 14h » → demain 14:00, titre « Dentiste ».
- « Appeler Mathieu vendredi à 9h30 » → vendredi 9:30.
- « Réunion le 12 janvier de 10h à 11h30, bureau » → date, début,
  fin, lieu.
- « Payer le loyer tous les 1ers du mois » → récurrence mensuelle.
- « Dans 3 jours, relancer le devis » → date relative.

Règles :

- **Déterministe** : règles écrites et testables, même entrée =
  même sortie, hors ligne.
- **Base possible** : corpus et règles de Duckling (BSD) et Chrono
  (MIT) pour amorcer. Couche produit à écrire pour les lieux, les
  récurrences, les fautes d'orthographe et les cas négatifs : une
  phrase sans date ne doit rien inventer.
- **Aperçu toujours visible** : titre, date, heure, lieu et
  récurrence se corrigent avant d'ouvrir l'autre app. Jamais de
  création silencieuse.
- **Le parsing propose**, il ne réécrit pas la note.

## 7. Technique

- **Kotlin natif + Jetpack Compose**, stockage Room, recherche
  plein texte.
- **`applicationId` `dev.sitraka.foningo`** (définitif après
  publication), `minSdk 26`, `targetSdk 36`.
- **Navigation** : un simple état et un `when`, sans librairie de
  navigation.
- **Icônes dans Compose** : une icône = un fichier XML Android
  (vector drawable) dans `res/drawable/`, téléchargé avec les
  réglages de la section 3. Affichage avec
  `Icon(painter = painterResource(...))`, teinté à la couleur du
  thème. Ni police d'icônes, ni `material-icons-extended`, ancienne
  bibliothèque non maintenue.
- **Surfaces système** : widget d'accueil Glance (Nouveau + Prêts,
  couleurs du thème choisi, police du système),
  tuile Quick Settings (TileService), raccourcis appui long,
  « Nouveau » dans le menu de sélection de texte. Intent filters
  pour le partage et les raccourcis.
- **Sauvegarde automatique Android** vers le compte Google :
  désactivée au MVP. L'export, qui la remplaçait, est masqué : les
  notes ne passent pas d'un téléphone à l'autre.
- **Tests** sur le Galaxy S25 de l'auteur.
- **Aussi hors MVP** : actions personnalisées, workspaces,
  scripting, collaboration, Wear OS, iOS, web.

## 8. Ordre de travail (tickets)

1. **Squelette** : projet, navigation, thèmes. L'app s'ouvre sur
   Nouveau vide.
2. **Nouveau** : l'écran 01 sans la barre d'actions. Écrire,
   fermer, rouvrir : l'élément est dans Prêts.
3. **Prêts** : l'écran 02, et l'écran Actions avec Modifier, Copier
   et Partager. Traiter 10 brouillons en moins de 2 minutes sans
   menu.
4. **Réception par partage** : partager une vidéo YouTube vers
   Foningo prend moins de temps que s'envoyer un e-mail.
5. **Envoyer** :
   - **5a Actions** : les autres actions, app absente et échecs
     compris.
   - **5b Barre** : favorites, +, activation et ordre dans les
     paramètres.
   - **5c Archivage** : après action, annulation, réglage, écran
     archive une fois validé.
   - **5d Récents** : ligne de destinations et réglage.
6. **Surfaces système** : noter depuis l'écran d'accueil en 1 tap.
7. **Réglages et export** : choix du thème, taille de texte,
   ouverture, export/import.
8. **Finition** : icône pigeon, fiche Play Store FR (mots-clés
   « capture rapide », « brouillons », « notes rapides »),
   politique de confidentialité, publication.
9. **Retours après essai** : détail dans `docs/tasks.md`.

## 9. Rejeté

Ne pas reproposer :

- Barre d'onglets.
- Petites cartes par action.
- Dossiers, hiérarchie, labels manuels (au MVP).
- Achat unique.

## 10. À trancher

Rien ici n'est acquis. Demander à l'auteur avant de coder ce qui en
dépend, puis déplacer la décision dans la section concernée.

**Avant la publication**

- Clé de signature Play Store : où elle est gardée, qui y a accès.
- Politique de confidentialité : texte et lieu d'hébergement.
