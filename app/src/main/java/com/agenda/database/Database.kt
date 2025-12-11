package com.agenda.database

import android.content.Context
import androidx.room.RewriteQueriesToDropUnusedColumns
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Database
import androidx.room.TypeConverters
import com.agenda.database.converter.AgendaTypeConverters
import com.agenda.database.dao.DayDao
import com.agenda.database.dao.MainScreenDao
import com.agenda.database.entity.AgendaDayEntity
import com.agenda.database.entity.AgendaEntity

@RewriteQueriesToDropUnusedColumns
@TypeConverters(AgendaTypeConverters::class)
@Database(entities = [AgendaEntity::class, AgendaDayEntity::class], version = 1)
abstract class AgendaDatabase : RoomDatabase() {

    abstract fun mainScreenDao(): MainScreenDao
    abstract fun dayDao(): DayDao

    companion object {
        @Volatile
        private var INSTANCE: AgendaDatabase? = null

        fun getInstance(context: Context): AgendaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AgendaDatabase::class.java,
                    "agenda_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}