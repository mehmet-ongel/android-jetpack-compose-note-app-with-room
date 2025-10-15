package com.oakacademy.noteapp.data

import androidx.annotation.WorkerThread
import com.oakacademy.noteapp.data.entities.Note
import kotlinx.coroutines.flow.Flow

class NoteRepository(private val noteDao : NoteDao) {

    val allNotes : Flow<List<Note>> = noteDao.getAllNotes()

    @WorkerThread
    suspend fun insertNote(note: Note){
        noteDao.addNote(note)
    }

    suspend fun updateNote(note: Note){
        noteDao.updateNote(note)
    }

    suspend fun deleteNote(note: Note){
        noteDao.deleteNote(note)
    }

    suspend fun getNote(id : Long) : Note{
        return noteDao.getNoteById(id)
    }

    suspend fun deleteAllNotes(){
        noteDao.deleteAllNotes()
    }

}