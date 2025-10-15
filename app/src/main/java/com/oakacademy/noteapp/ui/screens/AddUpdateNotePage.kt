package com.oakacademy.noteapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.oakacademy.noteapp.NoteApplication
import com.oakacademy.noteapp.data.entities.Note
import com.oakacademy.noteapp.ui.viewmodels.NoteViewModel
import com.oakacademy.noteapp.ui.viewmodels.NoteViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddUpdateNotePage(
    id: Long,
    navController: NavController,
    noteViewModel: NoteViewModel = viewModel(
        factory = NoteViewModelFactory((LocalContext.current.applicationContext as NoteApplication).repositoryInstance)
    )
){

    var note by remember { mutableStateOf<Note>(Note("","")) }

    LaunchedEffect(id) {//CoroutineScope

        if (id > 0){
            note = noteViewModel.getNote(id)
        }
    }

    var title by remember(note) { mutableStateOf(note.title) }
    var description by remember(note) { mutableStateOf(note.description) }

    Scaffold(
        topBar = {

            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = {navController.popBackStack()}) {
                        Icon(Icons.AutoMirrored.Default.ArrowBack,"Go Home", tint = MaterialTheme.colorScheme.onPrimary)
                    }
                },
                title = { Text(if (id < 1) "Add Note" else "Update Note", color = MaterialTheme.colorScheme.onPrimary) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )

        }
    ){paddingValue->

        Column(
            modifier = Modifier.padding(paddingValue).padding(16.dp)
        ) {

            OutlinedTextField(
                value = title,
                onValueChange = {title = it},
                label = {Text("Title")},
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = description,
                onValueChange = {description = it},
                label = {Text("Description")},
                modifier = Modifier.fillMaxWidth().height(200.dp)
            )

            Spacer(Modifier.height(24.dp))

            Button(onClick = {
                if (id < 1){
                    noteViewModel.insertNote(Note(title,description))
                }else{
                    val updatedNote = Note(title,description)
                    updatedNote.id = id
                    noteViewModel.updateNote(updatedNote)
                }
                navController.popBackStack()
            },
                modifier = Modifier.fillMaxWidth().height(60.dp),
                enabled = title.isNotEmpty() && description.isNotEmpty()) {

                Text(if (id < 1) "Add Note" else "Update Note", fontSize = 18.sp)
            }

        }

    }

}















