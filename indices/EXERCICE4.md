# 💡 Indices — Exercice 4 : Supprimer une tâche

**À ouvrir seulement si tu es bloqué !** Le geste de glissement est déjà programmé : tu dois seulement relier l'action à la suppression.

## Indice 1 — Un callback, c'est quoi ?

Un callback est une fonction appelée quand quelque chose se produit, par exemple quand l'utilisateur glisse une carte.

Dans `TodoCardsList`, le bloc `onDelete = { ... }` s'exécute au moment de la suppression.

## Indice 2 — Appeler une fonction avec un paramètre

En Python :

```python
def supprimer(identifiant):
    print(identifiant)

supprimer(3)
```

En Kotlin :

```kotlin
fun afficherId(id: Int) {
    println(id)
}

afficherId(3)
```

## Indice 3 — Quel identifiant utiliser ?

Dans la liste, chaque `todo` possède un identifiant unique accessible avec `todo.id`.

La fonction `deleteTodo` fournie à `TodoCardsList` attend un `Int`. Appelle-la depuis `onDelete` en lui donnant l'identifiant de la tâche concernée.

**Pour vérifier :** ajoute deux tâches, glisse l'une vers la gauche. Seule celle-ci doit disparaître.
