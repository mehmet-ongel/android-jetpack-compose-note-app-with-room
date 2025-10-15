package com.oakacademy.noteapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.oakacademy.noteapp.data.entities.Note
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

//1-@Database
//2-abstract class, extends the RoomDatabase
//3-abstract method for dao instance
@Database(entities = [Note::class], version = 2)
abstract class NoteDatabase : RoomDatabase() {

    abstract fun getNoteDaoInstance() : NoteDao


    companion object{

        //migration strategy
        val MIGRATION_1_2 = object : Migration(1,2){

            override fun migrate(db: SupportSQLiteDatabase) {

                db.execSQL("ALTER TABLE notes ADD COLUMN date INTEGER NOT NULL DEFAULT ${System.currentTimeMillis()}")

            }

        }

        //Singleton Design Pattern
        @Volatile
        private var dbInstance : NoteDatabase? = null

        fun getDatabaseInstance(context: Context) : NoteDatabase{

            return dbInstance?:synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NoteDatabase::class.java,
                    "MyNotes"
                )
                    .addCallback(NoteDatabaseCallback())
                    .addMigrations(MIGRATION_1_2)
                    .build()

                dbInstance = instance

                instance

            }


            /*
            if (dbInstance == null){

                synchronized(this) {
                    dbInstance = Room.databaseBuilder(
                        context.applicationContext,
                        NoteDatabase::class.java,
                        "MyNotes"
                    ).build()
                    return dbInstance!!
                }

            }else{
                return dbInstance!!
            }*/

        }

    }

    //Populating Database (Adding some default data)
    private class NoteDatabaseCallback(
        private val scope : CoroutineScope = CoroutineScope(
            SupervisorJob() + Dispatchers.IO
        )
    ) : RoomDatabase.Callback(){

        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)

            dbInstance?.let { database ->

                //database.getNoteDaoInstance().addNote(Note("T","D"))
                scope.launch {
                    val dao = database.getNoteDaoInstance()
                    dao.addNote(Note("Title 1","Description 1"))
                    dao.addNote(Note("Title 2","Description 2"))
                    dao.addNote(Note("Title 3","Description 3"))
                }

            }

        }

    }

}














