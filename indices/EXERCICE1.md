# 💡 Indices — Exercice 1 : Ajouter une tâche

**À ouvrir seulement si tu es bloqué !** Lis un indice à la fois, puis retourne essayer dans `MainPageViewmodel.kt`.

## Indice 1 — Quelles informations faut-il créer ?

Un `TodoItem` contient un nom (`name`) et un état (`state`). Lorsqu'on crée une tâche, elle n'est pas encore terminée.

## Indice 2 — Construire un objet en Kotlin

En Python, tu pourrais écrire `tache = TodoItem(name=nom, state=False)`.

En Kotlin, on utilise le constructeur de la classe avec des paramètres nommés :

```kotlin
val exemple = TodoItem(name = "Faire mes devoirs", state = false)
```

## Indice 3 — Utiliser la variable reçue

Dans `addTodo(name: String)`, `name` contient déjà le texte de l'utilisateur. Tu n'as pas besoin d'écrire un nom fixe : utilise cette variable à la place.

**Pour vérifier :** lance l'application, ajoute « Acheter du pain » et vérifie que cette tâche apparaît dans la liste simple.