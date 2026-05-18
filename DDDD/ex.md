# Exo 1

- Changer le texte.
- Changer la couleur du texte.
- Changer la couleur de fond de l'ecran.
- Ajouter un bouton.

# Exo 2

## Validation des champs

**Objectif :** verifier quels champs ne sont pas vides avant d'afficher le resultat.

**Consignes :**

- Si le mail est vide, afficher `Mail requis`.
- Si le mot de passe est vide, afficher `Mot de passe requis`.
- Si les deux champs sont remplis, afficher `Connexion reussie`.

# Exo 3

## Validation email

**Consignes :**

- Verifier que l'email contient `@` et un point.
- Verifier qu'il y a un point apres l'arobase.
- Afficher une erreur si ce n'est pas le cas.

# Exo 4

## Compteur de tentatives

**Objectif :** limiter le nombre de tentatives de connexion.

**Consignes :**

- Creer une variable `int tentative = 0` au debut.
- A chaque tentative echouee, faire `tentative++`.
- Apres plusieurs tentatives echouees, desactiver le bouton en le grisant ou afficher un `Toast`.

# Exo 5

## Affichage dynamique

**Objectif :** afficher la saisie en temps reel dans un `TextView`.

**Consignes :**

- Ajouter le `TextView` sous le bouton.
- A chaque frappe dans le champ mail, afficher la saisie dans le `TextView`.

# Exo 6

## Bouton effacer

**Objectif :** ajouter un bouton effacer qui vide tous les champs.

**Consignes :**

- Ajouter un deuxieme bouton `Effacer`.
- Au clic, vider l'email et le mot de passe.
- Remettre le curseur dans le champ email.

# Exo 7

## Montrer et masquer le mot de passe

**Objectif :** ajouter une icone pour cacher et montrer le mot de passe.

**Consignes :**

- Quand on clique sur l'icone, le mot de passe devient visible en texte clair.
- Quand on reclique, le mot de passe redevient masque.

# Exo 8

## Changement de couleur

**Objectif :** changer la couleur du bouton selon la saisie.

**Consignes :**

- Si l'email et le mot de passe sont remplis, mettre le bouton en vert.
- Sinon, mettre le bouton en gris.

# Exo 9

## Changement d'activite

**Objectif :** ouvrir un nouvel ecran apres une connexion reussie.

**Consignes :**

- Creer une deuxieme activite : `AccueilActivity`.
- Apres une connexion reussie, naviguer vers cette nouvelle activite.
- Ajouter un bouton retour pour revenir a la connexion.

# Exo 10

## Memoriser des identifiants

**Objectif :** sauvegarder l'email pour ne pas le retaper a chaque fois.

**Consignes :**

- Ajouter une `CheckBox` : `Se souvenir de moi`.
- Si elle est cochee, sauvegarder l'email dans `SharedPreferences`.
