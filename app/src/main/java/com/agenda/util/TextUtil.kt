package com.agenda.util

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale


fun LocalDate.toFullDateText(): String {
    val dayAndMonthFormatter = DateTimeFormatter.ofPattern("dd 'de' MMMM", Locale.getDefault())
    val dayAndMonth = this.format(dayAndMonthFormatter)

    val dayOfWeek = this.dayOfWeek.getDisplayName(TextStyle.FULL, Locale.getDefault())

    return "$dayAndMonth, $dayOfWeek"
}
