package ru.nto.guestmanagement.mobile.task.a1

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import ru.nto.guestmanagement.mobile.R
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

private val DateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
private val TimeFormatter = DateTimeFormatter.ofPattern("HH:mm")

@Composable
fun formatValidPeriod(validFrom : LocalDateTime, validTo : LocalDateTime) : String {
    return if(validFrom.toLocalDate() == validTo.toLocalDate()){
        stringResource(
            R.string.pass_valid_same_day,
            validFrom.format(DateFormatter),
            validFrom.format(TimeFormatter),
            validTo.format(TimeFormatter)
        )
    } else {
        stringResource(
            R.string.pass_valid_range,
            "${validFrom.format(DateFormatter)} ${validFrom.format(TimeFormatter)}",
            "${validTo.format(DateFormatter)} ${validTo.format(TimeFormatter)}"
        )
    }
}