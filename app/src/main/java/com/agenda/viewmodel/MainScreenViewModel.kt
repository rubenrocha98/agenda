package com.agenda.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.agenda.database.AgendaDatabase
import com.agenda.database.entity.AgendaDayEntity
import com.agenda.database.entity.AgendaEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

class MainScreenViewModel(application: Application) : AndroidViewModel(application) {
    val database = AgendaDatabase.getInstance(application)
    val mainDao = database.mainScreenDao()
    val dayDao = database.dayDao()

    fun getAllDays() = mainDao.getAllFlow()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(),
            initialValue = emptyList()
        )

    fun addNewDay(date: LocalDate) {
        viewModelScope.launch(Dispatchers.IO) {
            val id = mainDao.addDay(AgendaEntity(date = date))
            dayDao.saveDay(AgendaDayEntity(id, date, listOf()))
        }
    }

    fun deleteEntry(agendaEntity: AgendaEntity) {
        viewModelScope.launch {
            mainDao.deleteEntry(agendaEntity)
        }
    }

}