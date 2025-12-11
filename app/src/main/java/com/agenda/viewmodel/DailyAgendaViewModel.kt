package com.agenda.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.agenda.database.AgendaDatabase
import com.agenda.database.entity.AgendaDayEntity

class DailyAgendaViewModel(application: Application) : AndroidViewModel(application) {
    val database = AgendaDatabase.getInstance(application)
    val dailyAgendaDao = database.dayDao()

    fun getDay(id: Int) =
        dailyAgendaDao.getDay(id)


    fun save(entity: AgendaDayEntity) {
        dailyAgendaDao.saveDay(entity)
    }
}