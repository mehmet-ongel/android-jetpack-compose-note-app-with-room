package com.oakacademy.noteapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.oakacademy.noteapp.data.entities.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

@Dao
interface NoteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addNote(note: Note)

    @Update
    suspend fun updateNote(note: Note)

    @Delete
    suspend fun deleteNote(note: Note)

    @Query("SELECT * FROM Notes ORDER BY noteId ASC")
    fun getAllNotes() : Flow<List<Note>>

    @Query("SELECT * FROM Notes WHERE noteId = :id")
    suspend fun getNoteById(id : Long) : Note

    @Query("DELETE FROM Notes")
    suspend fun deleteAllNotes()

}













