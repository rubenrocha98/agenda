package com.agenda.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.agenda.database.entity.AgendaEntity
import kotlinx.coroutines.flow.Flow

@Dao
abstract class MainScreenDao {
    @Query("SELECT * FROM AgendaEntity ORDER BY date")
    abstract fun getAllFlow(): Flow<List<AgendaEntity>>

    @Insert
    abstract suspend fun addDay(agendaEntity: AgendaEntity): Int

    @Delete
    abstract suspend fun deleteEntry(agendaEntity: AgendaEntity)

}
