package com.agenda.database.converter

import androidx.room.TypeConverter
import com.agenda.model.AgendaEntry
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.lang.reflect.Type
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

object AgendaTypeConverters {

    @TypeConverter
    fun fromTimestamp(value: Long?): LocalDate? {
        return value?.let {
            Instant.ofEpochMilli(it).atZone(ZoneId.systemDefault()).toLocalDate()
        }
    }

    @TypeConverter
    fun dateToTimestamp(date: LocalDate?): Long? {
        return date?.atStartOfDay(ZoneId.systemDefault())?.toInstant()?.toEpochMilli()
    }
    private val gson = Gson()

    private val listType: Type = object : TypeToken<List<AgendaEntry>>() {}.type

    @TypeConverter
    fun fromAgendaEntryList(entryList: List<AgendaEntry>?): String? {
        return gson.toJson(entryList, listType)
    }

    @TypeConverter
    fun toAgendaEntryList(entryListString: String?): List<AgendaEntry>? {
        return gson.fromJson(entryListString, listType)
    }

}

