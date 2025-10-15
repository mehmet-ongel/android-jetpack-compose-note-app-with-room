package com.oakacademy.noteapp.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.oakacademy.noteapp.data.NoteRepository
import com.oakacademy.noteapp.data.entities.Note
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


//ViewModel -> basic ViewModel class without an application context
//AndroidViewModel -> a ViewModel type that includes an Application context
class NoteViewModel(
    private val repository : NoteRepository
) : ViewModel() {

    val allNotes : StateFlow<List<Note>> = repository.allNotes.stateIn(
        scope =  viewModelScope,
        started =  SharingStarted.WhileSubscribed(3000L),
        initialValue = emptyList()
    )

    fun insertNote(note: Note) = viewModelScope.launch(Dispatchers.IO) { repository.insertNote(note) }

    fun updateNote(note: Note) = viewModelScope.launch(Dispatchers.IO) { repository.updateNote(note) }

    fun deleteNote(note: Note) = viewModelScope.launch(Dispatchers.IO) { repository.deleteNote(note) }

    suspend fun getNote(id : Long) : Note { return repository.getNote(id) }

    fun deleteAllNotes() = viewModelScope.launch(Dispatchers.IO) { repository.deleteAllNotes() }



}

@Suppress("UNCHECKED_CAST")
class NoteViewModelFactory(
    private var repository: NoteRepository
) : ViewModelProvider.Factory{

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(NoteViewModel::class.java)){
            return NoteViewModel(repository) as T
        }else{
            throw IllegalArgumentException("Unknown ViewModel")
        }
    }

}













