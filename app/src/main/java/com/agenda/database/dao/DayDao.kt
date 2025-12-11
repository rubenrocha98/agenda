package com.agenda.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.agenda.database.entity.AgendaDayEntity

@Dao
abstract class DayDao {

    @Query("SELECT * FROM AgendaDayEntity WHERE id = :id ORDER BY date")
    abstract fun getDay(id: Int): AgendaDayEntity?

    @Insert
    abstract fun saveDay(day: AgendaDayEntity)


}