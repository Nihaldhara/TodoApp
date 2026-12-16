# 💡 Indices — Exercice 2 : Cocher une tâche

**À ouvrir seulement si tu es bloqué !** Lis un indice, puis essaie de nouveau.

## Indice 1 — Deux états possibles

Le type `Boolean` ne peut valoir que `true` (vrai) ou `false` (faux). Une tâche terminée a `state = true`.

## Indice 2 — Inverser un booléen

En Python :

```python
nouvel_etat = not etat_actuel
```

En Kotlin, l'opérateur `!` signifie « non » :

```kotlin
val lumiereAllumee = false
val nouvelEtat = !lumiereAllumee // true
```

## Indice 3 — Quel état transmettre ?

Si l'exercice te demande d'inverser l'état actuel, pars de `todo.state`. Si le callback de la case à cocher fournit déjà `state`, cette valeur représente **le nouvel état demandé** : inutile de l'inverser une deuxième fois.

Pour mettre à jour un objet sans changer son identifiant, regarde la fonction `copy()` :

```kotlin
val nouvelleTache = todo.copy(state = true)
```

**Pour vérifier :** coche une tâche, puis décoche-la. L'affichage doit suivre tes actions.
