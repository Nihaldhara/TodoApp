# Mon premier programme Kotlin : une application Todo sur Android

**Durée :** environ **3 h 30** avec une pause : mise en route (15 min), exercice 1 (45 min), exercice 2 (50 min), exercice 3 (50 min), exercice 4 (40 min), bilan et vérification (10 min).  
**But :** faire évoluer **la même application** en quatre petites étapes. Tu n'auras pas à programmer la base de données ni l'interface graphique entière.

## Avant de commencer (15 min)

Si tu souhaites tester l'application sur ton propre téléphone, tu dois commencer par activer les options de développement. Pour cela, tu peux te rendre dans les paramètres de ton téléphone et appuyer 7 fois sur le numéro de build (ou numéro de version) de ton smartphone. Ensuite, va dans les options développeurs et vérifie que le déboggage USB est bien activé. Tu peux maintenant brancher ton téléphone en USB sur ton PC.

Lance l'application dans Android Studio, sur ton téléphone ou sur un émulateur. Tu dois voir un titre et un champ de saisie. Pour l'instant, ajouter une tâche écrit toujours **« Nouvelle tâche »** : c'est notre point de départ, volontairement incomplet. Si le projet d'origine ne fonctionne pas, demande de l'aide avant de commencer les exercices.

### Les mots à connaître

- **`TodoItem` :** une tâche avec `id`, `name` (texte) et `state` (booléen : `true` = terminée, `false` = en cours).
- **`MainPageViewmodel` :** la partie qui décide quoi faire quand on ajoute, coche ou supprime une tâche.
- **`MainPageUiState` :** les données affichées à l'écran (liste, texte saisi, filtre).
- **`@Composable` :** une fonction qui dessine un élément de l'interface ; les composants de l'écran sont déjà fournis.
- **`TODO EXERCICE` :** une indication dans le code qui montre précisément où intervenir. Un commentaire (`//`) n'est pas exécuté.

N'essaie pas de comprendre chaque import ou chaque appel Android aujourd'hui. Tu vas surtout manipuler des variables, fonctions, booléens, conditions, listes et paramètres de fonctions. **Après chaque exercice : exécute l'application et vérifie le résultat** avant de passer au suivant.

---

## Exercice 1 — Créer une tâche (45 min)

### Petite leçon : variables, chaînes de caractères et fonctions

En Python, tu as peut-être écrit :

```python
def creer_tache(nom):
    return {"name": nom, "state": False}

nouvelle = creer_tache("Réviser")
```

En Kotlin, une fonction peut annoncer le *type* de son paramètre. Une variable déclarée avec **`val`** ne peut pas être réassignée (contrairement à `var`), c'est une valeur constante ; une chaîne de texte est de type **`String`** :

```kotlin
fun message(nom: String): String {
    val debut = "Bonjour "
    return debut + nom
}

val resultat = message("Alex")
```

À la place du dictionnaire Python, notre application utilise un objet **`TodoItem`** :

```kotlin
val todo = TodoItem(name = "Réviser", state = false)
```

`false` ressemble à `False` en Python (la minuscule est importante).

### À toi de jouer

Dans ce premier exercice, on veut permettre à l'utilisateur d'ajouter une nouvelle tâche dans sa liste.

1. Ouvre **`ui/viewmodels/MainPageViewmodel.kt`** et cherche `// TODO EXERCICE 1` dans `fun addTodo(name: String)`.
2. Créé une nouvelle variable `newItem` qui initialise un `TodoItem` avec le paramètre `name` reçu. Tu peux t'aider de l'exemple ci-dessus.
3. Décommente la dernière ligne de notre fonction et passe ta nouvelle valeur en paramètre.
3. Lance l'application : écris « Acheter du pain », appuie sur le bouton d'ajout, puis écris « Faire les devoirs ». Vérifie que **ces deux noms différents** apparaissent dans les cartes. Ferme et relance l'application : les tâches doivent toujours être là.

### 💡 Besoin d'aide ?

Si tu es bloqué, consulte les [indices](indices/EXERCICE1.md).

Essaie de résoudre l'exercice avant de les consulter !

**Point de contrôle :** la saisie fonctionne, les tâches apparaissent dans `SimpleTodoCardsList`, leurs noms sont corrects, et elles restent sauvegardées. **Ne décommente pas encore les cartes interactives.**

---

## Exercice 2 — Cocher et décocher (50 min)

### Petite leçon : booléens et conditions

Un booléen prend seulement deux valeurs. En Python :

```python
terminee = False
if not terminee:
    print("Encore à faire")
terminee = not terminee
```

En Kotlin :

```kotlin
var terminee: Boolean = false
if (!terminee) {
    println("Encore à faire")
}
terminee = !terminee
```

Le signe **`!`** veut dire « NON ». Si `currentState` vaut `false`, `!currentState` vaut `true`. Une fonction qui **renvoie** une valeur utilise `return` :

```kotlin
fun estGrand(age: Int): Boolean {
    return age >= 18
}
```

Dans notre application, une case cochée signifie `state = true`.

### À toi de jouer

Dans ce deuxième exercice, on veut maintenant afficher une liste de tâches avec une case à cocher qui permet de marquer la tâche comme terminée ou active.

1. Dans **`MainPageViewmodel.kt`**, trouve la fonction `getNewTodoState(currentState: Boolean): Boolean` et son `TODO EXERCICE 2`.
2. Remplace `return currentState` par une expression qui renvoie **l'inverse** du booléen. La fonction `changeTodoState(todo, state)` est déjà reliée au dépôt de données : **ne la réécris pas**.
3. Dans **`ui/screens/MainPage.kt`**, trouve l'appel commenté à `TodoCardsList` sous `TODO EXERCICE 2`. Retire **les `//` au début de la ligne de l'appel** (garde les commentaires d'instruction).
4. Commente l'appel actif `SimpleTodoCardsList(todoItems = uiState.todoItems)` en ajoutant `//` au début. Il ne doit y avoir qu'**une liste affichée à la fois**.
5. Lance l'application. Ajoute une tâche, coche-la, puis décoche-la. Recommence avec deux tâches et relance l'application pour vérifier que l'état est conservé.

### 💡 Besoin d'aide ?

Si tu es bloqué, consulte les [indices](indices/EXERCICE2.md).

Essaie de résoudre l'exercice avant de les consulter !

**Point de contrôle :** une seule liste interactive est visible ; on peut cocher, décocher et conserver cet état après redémarrage.

---

## Exercice 3 — Afficher seulement certaines tâches (50 min)

### Petite leçon : listes, filtres et `when`

Avec une liste Python, tu peux sélectionner certains éléments :

```python
nombres = [1, 2, 3, 4]
pairs = [n for n in nombres if n % 2 == 0]
```

En Kotlin, il existe une fonction **`.filter { ... }`** qui garde les éléments pour lesquels la condition est vraie :

```kotlin
val nombres = listOf(1, 2, 3, 4)
val pairs = nombres.filter { nombre -> nombre % 2 == 0 }
```

`it` est un nom raccourci pour l'élément en cours : `nombres.filter { it > 2 }`. Pour choisir **entre plusieurs cas**, Kotlin utilise souvent `when`, un peu comme `if`/`elif`/`else` ou `match` en Python :

```kotlin
val message = when (nombre) {
    0 -> "Zéro"
    1 -> "Un"
    else -> "Autre"
}
```

Ici, `TodoFilter.ALL`, `TodoFilter.ACTIVE` et `TodoFilter.COMPLETED` sont trois possibilités déjà définies. La propriété `state` vaut `false` pour une tâche active et `true` pour une tâche terminée.

### À toi de jouer

Dans ce troisième exercice, on veut permettre à l'utilisateur de filtrer ses tâches en fonction de leur état.

1. Dans **`MainPageViewmodel.kt`**, repère la propriété `filteredTodoItems` de `MainPageUiState` et les deux `TODO EXERCICE 3`.
2. Pour `TodoFilter.ACTIVE`, remplace la ligne provisoire `todoItems` par un appel à `.filter { ... }` qui garde les tâches avec `state == false` (ou `!it.state`).
3. Pour `TodoFilter.COMPLETED`, fais de même avec `state == true` (ou `it.state`). Garde `TodoFilter.ALL -> todoItems` inchangé.
4. Dans **`MainPage.kt`**, décommente **l'appel `FilterChipsList(...)`** sous le commentaire `EXERCICE 3`.
5. Dans **l'appel déjà actif** à `TodoCardsList(...)`, remplace `todoItems = uiState.todoItems` par `todoItems = uiState.filteredTodoItems`.
6. Lance l'application et crée au moins trois tâches. Coches-en une. Teste **All** (toutes), **Active** (non cochées) et **Completed** (cochées). Repasse à **All** : aucune tâche ne doit avoir été effacée.

### 💡 Besoin d'aide ?

Si tu es bloqué, consulte les [indices](indices/EXERCICE3.md).

Essaie de résoudre l'exercice avant de les consulter !

**Point de contrôle :** les trois filtres produisent les listes attendues, et l'ajout ou le cochage d'une tâche met toujours l'interface à jour. `filteredTodoItems` ne modifie pas `todoItems`.

---

## Exercice 4 — Supprimer une tâche d'un geste (40 min)

### Petite leçon : fonctions en paramètres, callbacks et identifiants

En Python, on peut transmettre une fonction à une autre fonction :

```python
def executer(action, identifiant):
    action(identifiant)

def supprimer(identifiant):
    print("Supprimer", identifiant)

executer(supprimer, 42)
```

En Kotlin, une **fonction peut aussi être un paramètre**. Un tel paramètre décrit sa signature avec une flèche `->` :

```kotlin
fun executer(action: (Int) -> Unit, identifiant: Int) {
    action(identifiant)
}
```

`(Int) -> Unit` veut dire « fonction qui reçoit un entier et ne renvoie pas de résultat ». Dans notre composant `TodoCardsList`, le paramètre s'appelle **`deleteTodo`**. Le composant `TodoCard` détecte déjà le geste de glissement vers la gauche et déclenche **`onDelete`** : tu dois seulement relier le geste à la suppression. L'`id` est nécessaire pour supprimer la **bonne** tâche, même si plusieurs tâches portent le même nom.

### À toi de jouer

Dans ce dernier exercice, on veut permettre à l'utilisateur de supprimer une tâche.

1. Ouvre **`ui/components/TodoCardsList.kt`** et trouve `onDelete = { ... }` et le `TODO EXERCICE 4`.
2. Dans ces accolades, appelle la fonction **`deleteTodo`** en lui passant l'identifiant de la tâche affichée, **`todo.id`**. Ne change pas `TodoCard.kt` : le geste, la couleur rouge et les coins arrondis sont prêts.
3. Lance l'application, puis glisse une carte **de droite vers la gauche**. Vérifie qu'elle disparaît de la liste et qu'elle n'est plus là après redémarrage.
4. Crée deux tâches avec **le même nom**, supprimes-en une : l'autre doit rester. Vérifie aussi que les cases et les filtres fonctionnent encore.

### 💡 Besoin d'aide ?

Si tu es bloqué, consulte les indices [indices](indices/EXERCICE4.md).

Essaie de résoudre l'exercice avant de les consulter !

**Point de contrôle :** le glissement supprime uniquement la tâche choisie. La suppression passe par la méthode du ViewModel puis par le dépôt existant, sans que tu aies à comprendre Room aujourd'hui.

---

## Bilan (10 min)

Tu as utilisé `String`, `Boolean`, `val`, `return`, `!`, `when`, `.filter { ... }` et les paramètres de fonction. Tu as surtout appris qu'une application se construit par petites modifications **testables** : chaque exercice ajoute une capacité sans casser les précédentes.

**Vérification finale :** saisis deux noms différents ; coche et décoche ; change entre All, Active et Completed ; supprime une seule tâche par glissement ; redémarre l'application et vérifie ce qui reste. Les corrigés sont dans **`SOLUTIONS.md`**, à consulter après l'essai (ou par l'accompagnateur).

---

## Bonus facultatif — Renommer une tâche en touchant sa carte (environ 30 à 45 min supplémentaires)

**Seulement si tu as fini les quatre exercices et le bilan.** Ce bonus est plus difficile : cette fois, tu construis toi-même le chemin de l'événement depuis l'interface jusqu'aux données, avec moins d'instructions. Tu peux aussi t'arrêter après les quatre exercices : ton application est déjà complète pour le cours.

### Le défi

Une tâche s'appelle « Faire les devoirs ». Quand on **clique sur sa carte** (pas sur la case à cocher), une petite fenêtre doit permettre de saisir un nouveau nom, par exemple « Réviser les maths ». Après validation, **seule cette tâche** change de nom. Le changement reste visible après avoir fermé et rouvert l'application.

Tu disposes déjà de tout le nécessaire pour enregistrer une modification : le `TodoRepository` et sa méthode `update(...)`. **Permet de mettre à jour la tâche dans la base de données.**

### À toi de concevoir la solution

1. **Explore** `TodoCard.kt`, `TodoCardsList.kt`, `MainPage.kt` et `MainPageViewmodel.kt`. Repère ce que fait le clic actuel (`onClick = {}`), puis suis le chemin d'une case cochée ou d'une suppression. Où ferait-on passer un *nouveau nom* ?
2. **Écris une nouvelle méthode** dans `MainPageViewmodel` pour renommer une tâche existante. Choisis ses paramètres. Tu peux t'inspirer de `changeTodoState` : conserver l'`id` et le booléen `state`, ne modifier que `name`, puis enregistrer la tâche avec le dépôt.
3. **Relie les composants** : la carte détecte le clic, la liste connaît la tâche concernée, `MainPage` appelle ta nouvelle méthode. Un clic sur la case doit continuer à cocher/décocher, et le glissement doit continuer à supprimer.
4. **Choisis une interaction d'édition** : par exemple, une `AlertDialog` Compose avec un `OutlinedTextField`, un bouton « Enregistrer » et un bouton « Annuler ». Le champ doit proposer le nom actuel, et annuler ne doit rien modifier. Tu peux déclarer tous ces composants dans le Composable `UpdateTodoItemDialog` qui est pour l'instant vide.
5. Le bonus du bonus : **Décide comment traiter un nom vide** (ou uniquement des espaces). Pense aussi aux tâches qui ont le même nom.

En Python, tu as peut-être déjà manipulé des fonctions et des paramètres. Ici, le nouveau défi est de transmettre une information entre plusieurs fonctions, jusqu'à celle qui enregistre la modification. Tu as le droit de consulter la documentation d'Android Studio pour `AlertDialog` et `OutlinedTextField` ; les signatures des callbacks, elles, sont à imaginer.

### Mission accomplie si…

- Un clic sur une carte ouvre l'édition avec le **nom actuel** ; « Annuler » ne change rien.
- « Enregistrer » change uniquement le nom de **la tâche choisie**, même si deux tâches ont le même nom.
- La tâche conserve sa coche (son `state`) et son `id` ; les filtres, l'ajout et la suppression fonctionnent toujours.
- Le nouveau nom reste après redémarrage ; un nom vide ou constitué d'espaces n'est pas enregistré.

**Bloqué ?** Consulte progressivement [les indices du bonus](indices/BONUS.md), sans ouvrir directement la correction. Une solution possible, parmi d'autres, se trouve à la fin de `SOLUTIONS.md` pour l'accompagnateur.