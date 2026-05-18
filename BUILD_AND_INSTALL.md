# Compiler et installer l'application Android via ADB

## Prérequis

- Android SDK installé
- `adb` disponible dans le `PATH`
- `gradle` ou `./gradlew` disponible
- Un appareil Android connecté en USB ou un émulateur démarré
- Le mode `USB debugging` activé dans les options pour développeurs

## Étape 1 : Compiler l'application

1. Ouvrir un terminal dans le dossier racine du projet :

   ```bash
   cd /media/tsiky-ny-antsa/DATA1/DemoApp
   ```

2. Lancer la compilation de l'application Android avec Gradle :

   ```bash
   ./gradlew assembleDebug
   ```

   - Cette commande construit le module `app` en mode debug.
   - Le fichier APK généré se trouve généralement dans `DDDD/app/build/outputs/apk/debug/app-debug.apk`.

## Étape 2 : Vérifier l'appareil connecté

1. Contrôler la connexion ADB :

   ```bash
   adb devices
   ```

2. Vous devez voir un appareil listé avec le statut `device`.

## Étape 3 : Installer l'APK sur l'appareil

1. Installer l'APK :

   ```bash
   adb install -r DDDD/app/build/outputs/apk/debug/app-debug.apk
   ```

   - L'option `-r` remplace l'application si elle est déjà installée.

2. Si l'application est déjà installée et que l'installation échoue, utilisez :

   ```bash
   adb uninstall com.example.demoapp
   adb install DDDD/app/build/outputs/apk/debug/app-debug.apk
   ```

## Étape 4 : Lancer l'application

1. Lancer l'application depuis l'appareil ou via ADB :

   ```bash
   adb shell monkey -p com.example.demoapp -c android.intent.category.LAUNCHER 1
   ```

## Conseils

- Pour nettoyer la construction avant de recompiler :

  ```bash
  ./gradlew clean
  ```

- Pour vérifier la version d'Android SDK/ADB :

  ```bash
  adb version
  ```

- Si vous utilisez Windows, remplacez `./gradlew` par `gradlew.bat`.

**View et Layout** : Il s'agit des composants graphiques qui peuvent être affichés à l'écran et organisés.
- **View (Vue)** : Un composant visuel avec lequel l'utilisateur interagit (ex: `TextView`, `Button`, `ImageView`).
- **Layout (Disposition)** : Un conteneur invisible (`ViewGroup`) qui organise et positionne ses vues enfants (ex: `LinearLayout`, `RelativeLayout`, `ConstraintLayout`).

**Layout et XML** : Nous avons vu au cours précédent qu'il est possible de créer un fichier XML pour décrire le layout d'une activité. Au démarrage de l'activité, on lui associe ce layout grâce à la méthode :
```java
setContentView(R.layout.activity_main);
```

**Layout linéaire et dimensionnement (`layout_width` & `layout_height`)** : 
Chaque composant graphique doit obligatoirement définir ses dimensions à l'aide de deux propriétés :

*   **`match_parent`** *(anciennement `fill_parent`)* :
    Le composant s'adapte pour occuper **toute la place disponible** au sein du conteneur parent (largeur ou hauteur maximale), sans tenir compte de la taille de son contenu.
*   **`wrap_content`** :
    Le composant prend uniquement la **taille nécessaire** pour afficher correctement son contenu (par exemple, la largeur exacte du texte pour un bouton).

---

# Techniques de positionnement dans un Layout

## 1. Layout Margin et Padding (Marge et Espacement)

Il est fondamental de distinguer la **marge externe** (`margin`) de **l'espacement interne** (`padding`) :

```
+-------------------------------------------------+
| parent layout                                   |
|                                                 |
|   +-----------------------------------------+   |
|   | <--------------- MARGIN --------------> |   |
|   |  (Espace externe autour du composant)   |   |
|   |                                         |   |
|   |   +---------------------------------+   |   |
|   |   | border                          |   |   |
|   |   |   +-------------------------+   |   |   |
|   |   |   | <------ PADDING ------> |   |   |   |
|   |   |   |  (Espace interne autour |   |   |   |
|   |   |   |   du contenu / texte)   |   |   |   |
|   |   |   |                         |   |   |   |
|   |   |   |        [ CONTENU ]      |   |   |   |
|   |   |   |                         |   |   |   |
|   |   |   +-------------------------+   |   |   |
|   |   +---------------------------------+   |   |
|   +-----------------------------------------+   |
+-------------------------------------------------+
```

### A. Layout Margin (Marge externe)
Définit l'espace libre à l'extérieur des limites du composant pour l'éloigner des autres éléments ou des bords de son parent.

*   **Attributs XML :**
    *   `android:layout_margin` : Applique une marge sur les 4 côtés.
    *   `android:layout_marginTop` : Marge supérieure.
    *   `android:layout_marginBottom` : Marge inférieure.
    *   `android:layout_marginStart` (ou `android:layout_marginLeft`) : Marge à gauche/début.
    *   `android:layout_marginEnd` (ou `android:layout_marginRight`) : Marge à droite/fin.
*   **Unité recommandée :** Le **`dp`** (Density-independent Pixels) pour s'adapter à toutes les résolutions d'écrans.
*   **Exemple XML :**
    ```xml
    <Button
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Changer le texte"
        android:layout_marginTop="16dp"
        android:layout_marginBottom="32dp" />
    ```

### B. Padding (Espacement interne)
Définit l'espace libre à l'intérieur du composant, entre les bordures de la vue et son propre contenu (ex: le texte à l'intérieur d'un bouton).

*   **Attributs XML :**
    *   `android:padding` : Applique un espacement identique sur les 4 côtés.
    *   `android:paddingTop` : Espacement interne haut.
    *   `android:paddingBottom` : Espacement interne bas.
    *   `android:paddingStart` (ou `android:paddingLeft`) : Espacement interne gauche/début.
    *   `android:paddingEnd` (ou `android:paddingRight`) : Espacement interne droite/fin.
*   **Exemple XML :**
    ```xml
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Bienvenue dans DemoApp"
        android:padding="24dp" />
    ```

### C. Modification en code Java
Il est également possible de modifier ces propriétés dynamiquement en Java :
```java
// Modifier le Padding (en pixels)
view.setPadding(leftPx, topPx, rightPx, bottomPx);

// Modifier les Marges (nécessite de passer par les LayoutParams du conteneur parent)
LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) view.getLayoutParams();
params.setMargins(leftPx, topPx, rightPx, bottomPx);
view.setLayoutParams(params);
```

---

## 2. Layout et Gravity (Gravité)

En développement Android, il existe deux types de gravités très distincts : `android:gravity` et `android:layout_gravity`.

### A. `android:gravity` (Gravité interne)
Définit comment aligner le **contenu** (texte, icône, éléments enfants) à l'intérieur du composant par rapport à l'espace total qui lui est alloué.

*   **Cas typique :** Centrer le texte d'un `TextView` qui prend toute la largeur de l'écran (`match_parent`).
*   **Exemple XML :**
    ```xml
    <TextView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Titre au centre"
        android:gravity="center" />
    ```

### B. `android:layout_gravity` (Gravité externe)
Définit comment **le composant lui-même** doit se positionner et s'aligner par rapport à son conteneur parent.

*   **Cas typique :** Centrer un bouton horizontalement dans un `LinearLayout` vertical.
*   **Exemple XML :**
    ```xml
    <Button
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Valider"
        android:layout_gravity="center_horizontal" />
    ```

### C. Principales valeurs de Gravité
Ces constantes peuvent être combinées à l'aide de l'opérateur pipe `|` :

*   `top` : Aligne en haut du conteneur.
*   `bottom` : Aligne en bas du conteneur.
*   `left` / `start` : Aligne à gauche/début (recommandé pour la compatibilité internationale).
*   `right` / `end` : Aligne à droite/fin.
*   `center` : Centre verticalement et horizontalement.
*   `center_horizontal` : Centre uniquement sur l'axe horizontal.
*   `center_vertical` : Centre uniquement sur l'axe vertical.

*   **Exemple de combinaison (Centré verticalement et positionné à droite) :**
    ```xml
    android:gravity="center_vertical|end"
    ```

### D. Manipulation en code Java
En Java, vous utilisez les constantes de la classe `android.view.Gravity` :
```java
// Modifier la gravité interne d'un TextView
textView.setGravity(Gravity.CENTER);

// Modifier la gravité externe (layout_gravity) via les LayoutParams
LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) button.getLayoutParams();
params.gravity = Gravity.CENTER_HORIZONTAL;
button.setLayoutParams(params);
```

---

## 3. Layout Weight (Poids et répartition proportionnelle)

L'attribut `android:layout_weight` (poids de mise en page) est une fonctionnalité extrêmement puissante du `LinearLayout`. Il permet de distribuer l'espace disponible de manière proportionnelle entre les différents composants enfants.

### A. Le principe de fonctionnement
Dans un `LinearLayout` (horizontal ou vertical), après avoir alloué l'espace requis pour chaque composant (calculé selon son contenu ou sa taille demandée), il reste souvent de l'espace libre dans le conteneur parent.
L'attribut `layout_weight` indique à Android comment répartir cet **espace restant** entre les composants qui en font la demande.

### B. La règle d'or : L'utilisation du `0dp` (Taille à zéro)
Lorsque vous attribuez un poids à un composant, vous devez impérativement définir sa dimension sur l'axe du layout à **`0dp`** :
*   Dans un `LinearLayout` **horizontal** : définissez `android:layout_width="0dp"`.
*   Dans un `LinearLayout` **vertical** : définissez `android:layout_height="0dp"`.

**Pourquoi ?**
Si vous laissez `wrap_content` ou `match_parent`, Android calculera d'abord la taille du composant selon son contenu, puis ajoutera la portion du poids. Cela peut donner des résultats imprévisibles ou déformés. En mettant `0dp`, vous dites à Android : *"Ignore la taille par défaut de ce composant, et calcule sa dimension uniquement en fonction de son poids (weight)"*.

---

### C. Exemples concrets d'utilisation

#### Exemple 1 : Répartition équitable (50% / 50%)
Pour diviser l'écran en deux parts égales pour deux boutons côte à côte :

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="horizontal">

    <Button
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:text="Bouton A (50%)" />

    <Button
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:text="Bouton B (50%)" />

</LinearLayout>
```
*Ici, le poids total vaut 1 + 1 = 2. Chaque bouton reçoit 1/2 (50%) de la largeur totale.*

---

#### Exemple 2 : Répartition inégale (1/3 et 2/3)
Pour donner deux fois plus de place au deuxième bouton :

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="horizontal">

    <Button
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:text="Tiers (33%)" />

    <Button
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="2"
        android:text="Deux Tiers (67%)" />

</LinearLayout>
```
*Le poids total vaut 1 + 2 = 3. Le premier bouton occupe 1/3 (33%) et le second 2/3 (67%).*

---

#### Exemple 3 : Un composant flexible et un composant fixe
Cas d'usage classique : un champ de texte de recherche qui s'adapte à toute la largeur de l'écran, accompagné d'un bouton fixe "Rechercher".

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="horizontal">

    <!-- Le EditText prend TOUTE la place disponible restante car il a un poids de 1 -->
    <EditText
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:hint="Rechercher..." />

    <!-- Le bouton garde sa taille stricte nécessaire pour son texte -->
    <Button
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="OK" />

</LinearLayout>
```

---

### D. L'attribut dérivé : `android:weightSum` (Somme totale des poids)
Par défaut, la somme totale des poids est calculée automatiquement en additionnant le `layout_weight` de tous les enfants. Cependant, vous pouvez forcer cette somme dans le conteneur parent grâce à `android:weightSum`.

*   **Cas d'utilisation :** Occuper seulement une proportion fixe de l'écran (ex: faire en sorte qu'un bouton prenne exactement 40% de la largeur de l'écran et laisser le reste vide).

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="horizontal"
    android:weightSum="10"> <!-- Poids total fixé à 10 -->

    <Button
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="4"
        android:text="Prend 40% (4/10)" />

    <!-- Les 60% restants (6/10) sont laissés vides car aucun autre enfant n'a de poids -->

</LinearLayout>
```

---

### E. Manipulation en code Java
En Java, vous devez modifier ou instancier le paramètre `weight` via les `LayoutParams` du `LinearLayout` :

```java
// Récupérer les LayoutParams actuels du composant
LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) view.getLayoutParams();

// Assigner la largeur à 0dp (0 pixel en interne pour la mesure de poids)
params.width = 0;

// Définir le poids
params.weight = 1.0f; // Notez l'utilisation de float (ex: 1.5f, 2.0f)

// Appliquer les nouveaux paramètres à la vue
view.setLayoutParams(params);
```
