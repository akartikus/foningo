---
name: foningo-design
description: Règles de design et d'UX de l'app Foningo. À utiliser dès qu'on crée, modifie ou relit un écran, un composant Compose, une icône, une couleur, un texte d'interface ou une maquette Penpot, même si le mot « design » n'est pas prononcé.
---

# Design & UX épurés — Foningo

Critère de décision : si ça peut s'enlever sans perdre de sens
ni d'accessibilité, ça s'enlève.

## Sources

Lire `docs/reference.md` avant toute chose : écrans, navigation,
comportements validés, tokens, tailles, propositions rejetées.

- Le document fait foi pour les valeurs et les comportements,
  ce skill pour les principes et la méthode.
- La maquette Penpot (projet Foningo, page principale Bleu
  pigeon, page Thèmes pour Gris foncé et Sombre) montre ; le
  document dit les règles.
- En cas de contradiction, suivre le document et signaler
  l'écart à l'auteur.

## Principes UX

- **Simple et pratique, pas une usine à gaz.** Noter en moins de
  5 secondes, envoyer en moins de 10. Écrire d'abord, décider
  après. Le succès, c'est zéro élément dans « Prêts ».
- **Mots simples uniquement à l'écran.** Si un mot demande une
  explication, il ne rentre pas.
  - Bannis : « inbox », « capture », « routage », « envoi ».
  - Validés : Nouveau, Prêts, Envoyer, Modifier, Archiver après
    action, Récents.
- **Pas de texte explicatif**, sauf l'indice de Nouveau,
  « Glisser pour déplacer » et les messages d'erreur ou d'écran
  vide.
- Tout texte existe en anglais (`values/`) et en français
  (`values-fr/`).
- **Minimum visible par défaut**, le reste s'active dans les
  paramètres : actions activables et glissables (4 premières =
  favorites, reste dans le +), archivage configurable, récents
  désactivables, thème au choix.
- Navigation type app mail, pas de barre d'onglets.
- L'envoi n'est pas un onglet : il part d'un texte saisi ou d'un
  élément choisi, jamais à vide.
- Appui sur un élément = ses actions, Modifier à part.
- Chaque action en 1 à 2 taps.
- Aucun dossier, aucune hiérarchie, aucun label manuel au MVP :
  l'icône d'un élément se décide seule selon le contenu détecté.

## Principes visuels

- **Inspiration iOS pour l'apparence seulement** : propre,
  respirant, rien de décoratif. Les comportements restent ceux
  d'Android : geste retour, clavier, partage, permissions.
- Fond blanc pur dans les thèmes clairs. Couleurs très légères
  et discrètes sur les cartes et la barre d'actions. Pas de
  dégradés, de taches ni de formes décoratives.
- Police **Source Sans 3**, tailles dans `docs/reference.md`.
- **Icônes Material Symbols Outlined partout** : graisse 400
  (regular), fill 0, une seule couleur, aucun fond derrière, y
  compris dans Prêts et Paramètres.
- Jamais les icônes des applications : équivalent générique +
  label qui dit l'app. Une nouvelle action sans équivalent dans
  le jeu ne rentre pas.
- **Barre d'actions** basse et fine : icône + label, fin
  séparateur au-dessus, fond très léger, pas de petites cartes
  par action. Même barre, même emplacement sur les écrans
  Nouveau et Actions.
- **Paramètres** : actions dans une même carte, même espacement
  partout, séparateur légèrement plus épais après les 4
  premières. Les interrupteurs sont dans « Options avancées »,
  repliée par défaut, sans poignée.
- **Trois thèmes, mêmes écrans, seules les couleurs changent** :
  Bleu pigeon par défaut, Gris foncé = texte quasi noir sur
  interface claire, Sombre = interface entière sombre.

## Limites de l'épure

Ces règles passent avant la légèreté visuelle.

- Zone tactile : 48 dp minimum, même si le visuel est plus petit.
- Contraste : 4,5:1 pour le texte, 3:1 pour les icônes utiles,
  dans les trois thèmes.
- L'écran reste utilisable avec la police système agrandie.
- TalkBack : décrire chaque icône utile sans label visible, ne
  pas répéter un label déjà lu.
- Erreur : une phrase courte, une action. Jamais d'échec muet.
- Écran vide : une icône et trois mots maximum.
- Archivage et suppression : toujours annulables.
- Pour chaque écran, prévoir les cas utiles : vide, erreur, hors
  ligne, app cible non installée, texte très long.

## Méthode

- Avant de proposer, vérifier les décisions validées et la liste
  « Rejeté » de `docs/reference.md`. Ne pas reproposer un rejet.
- Valider un point à la fois avec l'auteur.
- Montrer l'écran dessiné, pas le décrire. Si Penpot n'est pas
  accessible, le dire et proposer un autre rendu visuel.
- Appliquer chaque correction exactement, sans toucher aux
  voisins non nommés.
- Dire honnêtement les écarts entre le dessin et la spec, et ce
  qui est une proposition non validée.
- Écran absent de la maquette : le proposer avant de l'inventer.
- Motion : transitions sobres, prototypées dans Penpot, codées
  dans Compose.
