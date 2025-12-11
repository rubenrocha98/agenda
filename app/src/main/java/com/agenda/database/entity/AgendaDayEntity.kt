package com.agenda.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.agenda.model.AgendaEntry
import java.time.LocalDate

@Entity(tableName = "AgendaDayEntity")
data class AgendaDayEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: Int,
    @ColumnInfo(name = "date")
    val date: LocalDate,
    @ColumnInfo(name = "entryList")
    val entryList: List<AgendaEntry>
)