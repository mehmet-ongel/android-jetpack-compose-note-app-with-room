package com.oakacademy.noteapp.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Notes")
class Note(
    @ColumnInfo("noteTitle")
    val title : String,
    @ColumnInfo("noteDescription")
    val description : String,
    val date : Long = System.currentTimeMillis()
) {

    @ColumnInfo("noteId")
    @PrimaryKey(autoGenerate = true)
    var id : Long = 0

}