package com.oakacademy.noteapp

import android.app.Application
import com.oakacademy.noteapp.data.NoteDatabase
import com.oakacademy.noteapp.data.NoteRepository

class NoteApplication : Application() {

    //by lazy -> delayed initialization, it is thread-safe, provides singleton guarantee
    val databaseInstance by lazy { NoteDatabase.getDatabaseInstance(this) }
    val repositoryInstance by lazy { NoteRepository(databaseInstance.getNoteDaoInstance()) }

}