package com.agenda.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.agenda.util.toFullDateText
import com.agenda.viewmodel.MainScreenViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    viewModel: MainScreenViewModel = viewModel(),
    navigateToDay: (Int) -> Unit
) {
    val days by viewModel.getAllDays().collectAsStateWithLifecycle()
    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        DatePickerDialog(
            closeDialog = {
                showDialog = false
            },
            saveDate = viewModel::addNewDay
        )
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text(text = "Agenda") }) },
        floatingActionButton = {
            Button(onClick = { showDialog = true }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "")
            }
        }
    )
    { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            item { HorizontalDivider(modifier = Modifier.fillMaxWidth()) }
            items(items = days) {
                val day = it
                var dropdownExpanded by remember { mutableStateOf(false) }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navigateToDay(day.id) }
                        .height(75.dp)
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = day.date.toFullDateText(),
                        fontSize = 18.sp,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = {
                            dropdownExpanded = !dropdownExpanded
                        },
                    ) {
                        DropdownMenu(
                            expanded = dropdownExpanded,
                            onDismissRequest = { dropdownExpanded = false }) {
                            DropdownMenuItem(
                                text = { Text("Eliminar") },
                                onClick = {
                                    viewModel.deleteEntry(day)
                                    dropdownExpanded = false
                                })
                        }
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "",
                        )
                    }


                }
                HorizontalDivider(modifier = Modifier.fillMaxWidth())
            }
        }
    }

}
