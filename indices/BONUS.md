# Indices — Bonus facultatif : renommer une tâche

**À ouvrir seulement après les quatre exercices et le bilan.** Essaie chaque piste avant de lire la suivante. Ce bonus est volontairement moins guidé.

## 💡 Indice 1 — Reconstituer le chemin du clic

Dans `TodoCard.kt`, la carte possède déjà `onClick = {}`. Trouve ensuite comment `onCheckedChange` traverse `TodoCardsList`, `MainPage` et `MainPageViewmodel`.

Question : quel type de callback pourrais-tu ajouter pour transmettre le **nouveau nom** ? À quel endroit connais-tu la tâche sur laquelle l'utilisateur a cliqué ?

---

## 💡 Indice 2 — Afficher un champ sans changer la tâche immédiatement

Explore `AlertDialog`, `OutlinedTextField` et `TextButton` dans Compose Material 3. Deux états locaux peuvent suffire à la carte : un booléen pour afficher/masquer la fenêtre et une chaîne pour le texte en cours d'édition.

Le champ doit recevoir le nom **actuel** lorsqu'on ouvre la fenêtre. Le bouton « Annuler » ferme la fenêtre sans appeler le ViewModel. « Enregistrer » ne transmet le texte que s'il est valide.

Question : `remember` et `mutableStateOf` pourraient-ils t'aider ?

---

## 💡 Indice 3 — Sauvegarder sans recréer la tâche

Dans le ViewModel, compare `addTodo`, `changeTodoState` et `deleteTodo`. Pour renommer, tu ne veux **ni insérer ni supprimer** : tu veux mettre à jour l'objet existant.

Pistes : `viewModelScope.launch`, `todo.copy(name = ...)`, `todoRepository.update(...)` et `newName.trim()`.

Vérifie qu'un nom composé uniquement d'espaces n'est pas enregistré. L'`id` et `state` doivent rester intacts : pourquoi `copy(name = ...)` est-il utile ?

---

## 🧪 Petit test autonome

Crée deux tâches portant le même nom, coche uniquement la seconde, puis renomme seulement la première. Reviens sur les trois filtres, glisse pour supprimer l'autre tâche, ferme l'application et relance-la. Le nouveau nom est-il toujours là ? La première tâche est-elle restée non cochée ?

Si tu es toujours bloqué après ces pistes, l'accompagnateur peut consulter la partie « Bonus facultatif » de `SOLUTIONS.md`.
