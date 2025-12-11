package com.agenda.ui.screens

import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import com.agenda.database.entity.AgendaEntity
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerDialog(
    closeDialog: () -> Unit,
    saveDate: (LocalDate) -> Unit
) {


    val datePickerState = rememberDatePickerState()
    DatePickerDialog(
        onDismissRequest = closeDialog,
        confirmButton = {
            TextButton(
                onClick = {
                    closeDialog()
                    datePickerState.selectedDateMillis?.let { selection ->
                        val localDate = Instant.ofEpochMilli(selection)
                            .atZone(ZoneId.of("UTC"))
                            .toLocalDate()

                        saveDate(localDate)
                    }
                }
            ) {
                Text("Adicionar")
            }
        },
        dismissButton = {
            TextButton(onClick = closeDialog) {
                Text("Cancelar")
            }
        }
    ) {
        DatePicker(state = datePickerState)
    }
}
