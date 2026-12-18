package com.nihaldhara.todoapp.ui.components

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.room3.util.TableInfo
import com.nihaldhara.todoapp.models.TodoItem
import com.nihaldhara.todoapp.ui.theme.TodoAppTheme
import java.nio.file.WatchEvent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoCard(
    modifier: Modifier,
    todo: TodoItem,
    onCheckedChange: (Boolean) -> Unit,
    onDelete: () -> Unit,
    onSaveName: (TodoItem, String) -> Unit
) {
    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            if (value == SwipeToDismissBoxValue.EndToStart) {
                onDelete()
            }
            false
        }
    )
// TODO EXERCICE bonus : Pour le bonus, tu peux te servir de isEditing pour afficher ou masquer le dialogue de sauvegarde.
// Tu peux également te servir de editedName pour sauvegarder la nouvelle valeur à chaque fois que l'utilisateur écrit dans l'entrée.
    var isEditing by remember(todo.id) { mutableStateOf(false) }
    var editedName by remember(todo.id) { mutableStateOf(todo.name) }
    if (isEditing) {
        BasicAlertDialog(
            onDismissRequest = { isEditing = false }
        ) {

            Surface(modifier = Modifier) {
                Column(
                    modifier = Modifier
                        .border(
                            width = 2.dp,
                            color = Color.Black,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .background(color = MaterialTheme.colorScheme.outline),

                    )
                {

                    TextField(
                        value = editedName,
                        onValueChange = { newvalue -> editedName = newvalue },
                        label = { Text("New Name") })
                    Button(
                        modifier = Modifier
                            .padding(8.dp)
                            .align(Alignment.End),

                        onClick = {
                            onSaveName(todo, editedName)
                            isEditing = false

                        }
                    ) {
                        Text("save")
                    }
                }
            }
        }
    }

    SwipeToDismissBox(
        state = dismissState,
        modifier = modifier.clip(RoundedCornerShape(16.dp)),
        enableDismissFromStartToEnd = false,
        enableDismissFromEndToStart = true,
        backgroundContent = {
            val backgroundColor =
                if (dismissState.dismissDirection ==
                    SwipeToDismissBoxValue.EndToStart
                ) {
                    MaterialTheme.colorScheme.errorContainer
                } else {
                    Color.Transparent
                }

            Box(
                modifier = modifier
                    .fillMaxSize()
                    .fillMaxWidth(0.65f)
                    .background(
                        color = backgroundColor,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(horizontal = 24.dp),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete todo",
                    tint = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }
    ) {
        ElevatedCard(
            modifier = modifier
                .fillMaxWidth()
                .border(width = 2.dp, color = Color.Black, shape = RoundedCornerShape(12.dp)),

            onClick = {
                isEditing = true
            },
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
            ),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(todo.name)
                Checkbox(
                    checked = todo.state,
                    onCheckedChange = {
                        onCheckedChange(it)
                    }
                )
            }
        }
    }
}