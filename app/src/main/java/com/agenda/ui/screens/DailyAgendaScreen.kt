package com.agenda.ui.screens

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.agenda.util.getViewModel
import com.agenda.viewmodel.DailyAgendaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DailyAgendaScreen(
    id: Int,
    viewModel: DailyAgendaViewModel = getViewModel()
) {

    Scaffold(
        topBar = { TopAppBar(title = { Text(text = "") }) },
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            val entryList = viewModel.getDay(id)?.entryList
            entryList?.let { list ->
                items(items = list) { entry ->
                    var scheduleText by remember { mutableStateOf(entry.text) }
                    Schedule(time = entry.date, value = scheduleText) {

                    }
                }
            }


        }
    }
}

@Composable
fun Schedule(
    time: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ListItem(
            leadingContent = {
                Text(text = "$time :")
            },
            headlineContent = {
                TextField(
                    modifier = Modifier.weight(1f),
                    value = value, onValueChange = { onValueChange(it) })
            })


    }
}