package ru.nto.guestmanagement.mobile.task.a1

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import ru.nto.guestmanagement.mobile.R

@Composable
fun formatEntriesLimit(maxEntries : Int) : String {
    if(maxEntries == 1){
        return stringResource(R.string.pass_single_entry)
    }
    return stringResource(entriesLimitWordRes(maxEntries), maxEntries)
}

private fun entriesLimitWordRes(count : Int) : Int{
    val lastTwoDigits = count % 100
    val lastDigit = count % 10
    return when{
        lastTwoDigits in 11..14 -> R.string.pass_entries_limit_many
        lastDigit == 1 -> R.string.pass_entries_limit_one
        lastDigit in 2..4 -> R.string.pass_entries_limit_few
        else -> R.string.pass_entries_limit_many
    }
}