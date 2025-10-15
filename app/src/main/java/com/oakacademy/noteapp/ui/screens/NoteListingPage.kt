package com.oakacademy.noteapp.ui.screens

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.oakacademy.noteapp.NoteApplication
import com.oakacademy.noteapp.ui.viewmodels.NoteViewModel
import com.oakacademy.noteapp.ui.viewmodels.NoteViewModelFactory
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.oakacademy.noteapp.enums.NoteEnums
import com.oakacademy.noteapp.utils.SwipeToDismissContainer
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteListingPage(
    context: Context = LocalContext.current,
    noteViewModel: NoteViewModel = viewModel(
        factory = NoteViewModelFactory(
            repository = (context.applicationContext as NoteApplication).repositoryInstance
        )
    ),
    navController: NavController
){

    val notes by noteViewModel.allNotes.collectAsState()
    var dialogToDeleteAllNotes by remember { mutableStateOf(false) }
    val customFormat = remember { SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()) }

    Scaffold(
        topBar = {

            TopAppBar(
                title = { Text("Notes", color = MaterialTheme.colorScheme.onPrimary) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                actions = {
                    TextButton(onClick = {

                        navController.navigate(route = NoteEnums.ADD_NOTE_PAGE.route)

                    }) { Text("Add New Note", color = MaterialTheme.colorScheme.onPrimary, fontSize = 16.sp)}
                    IconButton(onClick = {
                        if (notes.isEmpty())
                            Toast.makeText(context,"There is no note", Toast.LENGTH_SHORT).show()
                        else
                            dialogToDeleteAllNotes = true
                    }) { Icon(Icons.Default.Delete,"Delete All Notes", tint = MaterialTheme.colorScheme.onPrimary) }
                }
            )

        }
    ) { paddingValues ->

        if (notes.isEmpty()){
            Box(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("There is no note, please click 'Add New Note' to add a note")
            }
        }else{

            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(paddingValues)
            ) {

                items(
                    notes,
                    key = {it.id}
                ) { note ->

                    SwipeToDismissContainer(
                        onDismiss = {
                            noteViewModel.deleteNote(note)
                        }
                    ) {

                        Card(
                            onClick = {

                                navController.navigate(route = NoteEnums.UPDATE_NOTE_PAGE.route + "/" + note.id)

                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {

                            Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

                                Text(note.title, style = MaterialTheme.typography.titleLarge)
                                Spacer(Modifier.height(5.dp))
                                Text(note.description, style = MaterialTheme.typography.bodyMedium)
                                Spacer(Modifier.height(5.dp))
                                Text("Added: ${customFormat.format(Date(note.date))}", style = MaterialTheme.typography.bodySmall, color = Color.Yellow)

                            }

                        }

                    }

                }

            }

        }

    }

    if (dialogToDeleteAllNotes){

        AlertDialog(
            onDismissRequest = {dialogToDeleteAllNotes = false},
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Warning,"Warning to deleting all notes", tint = MaterialTheme.colorScheme.error)
                    Spacer(Modifier.width(16.dp))
                    Text("Note App")
                }
            },
            text = {
                Text("If you click 'Delete', all notes will be deleted, " +
                        "if you want to delete a specific note, please swipe it to left or right.")
            },
            confirmButton = {
                TextButton(onClick = {
                    noteViewModel.deleteAllNotes()
                    dialogToDeleteAllNotes = false
                }) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    dialogToDeleteAllNotes = false
                }) {
                    Text("Cancel")
                }
            }
        )

    }


}















