# Fiche Play Store (français)

Textes prêts à coller dans la Play Console. Brouillon à relire par
l'auteur : rien n'est publié. L'app est aussi en anglais : la fiche
anglaise reste à écrire.

## Titre (30 caractères maximum)

```
Foningo : notes vers vos apps
```

(29 caractères)

## Description courte (80 caractères maximum)

```
Notez et envoyez vers vos apps : SMS, e-mail, agenda, tâche, WhatsApp.
```

(70 caractères)

## Description complète (4000 caractères maximum)

```
Foningo, c'est la capture rapide : vous écrivez une idée, puis vous l'envoyez au bon endroit en 1 ou 2 taps.

Fini les notes rapides oubliées dans un coin. Le texte entre vite, repart là où il doit aller, et la liste se vide.

COMMENT ÇA MARCHE
1. Ouvrez Foningo : une page blanche et le clavier, prêts à écrire.
2. Écrivez. Tout est enregistré tout seul, même si vous quittez l'app.
3. Touchez une action : SMS, e-mail, calendrier, tâche, WhatsApp, partage…
4. L'élément quitte la liste. Un bouton « Annuler » reste là au cas où.

CE QUE FONINGO FAIT
• Brouillons rapides : écrivez d'abord, décidez après.
• Une liste « Prêts » simple, avec recherche.
• Des actions en 1 ou 2 taps : SMS, e-mail, calendrier, tâche, WhatsApp, partager, copier, ouvrir un lien, fichier Markdown.
• Transformations de texte : majuscules, minuscules, une seule ligne, puces.
• Vos actions favorites en bas de l'écran. Vous choisissez lesquelles et dans quel ordre.
• Récents : retrouvez en un tap les personnes et les endroits que vous utilisez le plus.
• Archive : rien n'est perdu, tout se rétablit.
• Notez depuis l'écran d'accueil : widget, tuile des réglages rapides, raccourcis de l'icône.
• Recevez du texte et des liens depuis les autres applications.
• Trois thèmes : Bleu pigeon, Gris foncé, Sombre.

VOS DONNÉES RESTENT CHEZ VOUS
• Pas de compte, pas d'inscription.
• Pas de publicité, pas de suivi, pas de statistiques.
• Aucun accès à Internet : vos notes ne quittent jamais votre téléphone, sauf quand vous les envoyez vous-même.

Foningo vient du malgache « foningo », le pigeon : un oiseau qui livre toujours son message.
```

## Mots-clés à faire passer dans le texte

La Play Store n'a pas de champ de mots-clés : elle lit le titre et les
descriptions. Les trois expressions voulues y sont :

- « capture rapide » (première phrase de la description)
- « brouillons » (liste « Ce que Foningo fait »)
- « notes rapides » (deuxième paragraphe de la description)

## Catégorie et coordonnées

- Catégorie : **Productivité**.
- Adresse e-mail de contact : **à fournir par l'auteur** (obligatoire).
- Lien vers la politique de confidentialité : **à fournir** (voir
  `docs/confidentialite.md`, lieu d'hébergement à choisir).

## Captures d'écran

À faire par l'auteur sur son téléphone (au moins 2, 4 conseillées) :
Nouveau, Prêts, Actions, Paramètres. Thème Bleu pigeon pour la
première, Sombre pour une autre. Taille minimale côté court : 320 px.

## Formulaire « Sécurité des données »

Réponses que l'application permet de donner, vérifiées dans le code :

| Question | Réponse | Pourquoi |
|---|---|---|
| L'app collecte-t-elle des données ? | Non | Aucune donnée n'est envoyée nulle part |
| L'app partage-t-elle des données ? | Non | Pas de service tiers, pas de bibliothèque de mesure |
| Données chiffrées en transit ? | Sans objet | Aucune connexion réseau |
| Suppression des données | Désinstaller l'app, ou vider l'archive et supprimer les éléments | Tout est local |

- Permissions Android : **aucune permission sensible**. Le manifeste final
  contient quatre permissions techniques ajoutées par la bibliothèque du
  widget (`WAKE_LOCK`, `ACCESS_NETWORK_STATE`, `RECEIVE_BOOT_COMPLETED`,
  `FOREGROUND_SERVICE`). Pas de `INTERNET`. À revérifier dans le manifeste
  fusionné avant chaque envoi.
- Contacts : l'app ne lit pas le carnet d'adresses. Elle utilise la liste
  de contacts d'Android, qui ne lui donne que le contact choisi. Son nom
  et son numéro ou son adresse restent sur le téléphone (20 derniers),
  pour la ligne « Récents ». Aucune donnée collectée au sens du formulaire.
- Sauvegarde cloud d'Android : **désactivée** (`allowBackup=false`).
- Publicités : **non**. Achats intégrés : **non**.

## Classification du contenu et public

- Questionnaire de classification : aucun contenu sensible.
- Public cible : 13 ans et plus.
- Application non destinée aux enfants.

## À vérifier avant d'envoyer

- [ ] Les textes ci-dessus correspondent à l'app au moment de l'envoi.
- [ ] Les noms des actions et des écrans sont ceux de l'app (Prêts, Récents…).
- [ ] « Aucun accès à Internet » reste vrai : chercher `INTERNET` dans
      `app/build/intermediates/merged_manifests/release/`.
