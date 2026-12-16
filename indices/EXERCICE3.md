# 💡 Indices — Exercice 3 : Filtrer les tâches

**À ouvrir seulement si tu es bloqué !** Un indice à la fois.

## Indice 1 — Que veut-on conserver ?

- **ALL** : toutes les tâches.
- **ACTIVE** : uniquement celles dont `state` vaut `false`.
- **COMPLETED** : uniquement celles dont `state` vaut `true`.

## Indice 2 — Filtrer une liste

En Python :

```python
pairs = [n for n in nombres if n % 2 == 0]
```

En Kotlin :

```kotlin
val pairs = nombres.filter { nombre -> nombre % 2 == 0 }
```

`filter` garde les éléments pour lesquels la condition est vraie.

## Indice 3 — Appliquer à TodoItem

Dans `todoItems.filter { ... }`, `it` représente une tâche de la liste.

Tu peux lire son état avec `it.state`. Utilise `!it.state` pour sélectionner les tâches non terminées.

**Pour vérifier :** crée deux tâches, coche-en une, puis teste les trois filtres. ALL doit en afficher deux, ACTIVE une et COMPLETED une.
