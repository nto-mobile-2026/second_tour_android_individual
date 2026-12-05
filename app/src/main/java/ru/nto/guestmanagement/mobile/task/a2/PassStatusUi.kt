package ru.nto.guestmanagement.mobile.task.a2

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import ru.nto.guestmanagement.mobile.R
import ru.nto.guestmanagement.mobile.model.PassStatus

@StringRes
fun statusTextRes(status : PassStatus) : Int = when(status){
    PassStatus.ACTIVE -> R.string.pass_status_active
    PassStatus.NOT_STARTED -> R.string.pass_status_not_started
    PassStatus.EXPIRED -> R.string.pass_status_expired
    PassStatus.EXHAUSTED -> R.string.pass_status_exhausted
    PassStatus.BLOCKED -> R.string.pass_status_blocked
}

fun statusColorRes(status : PassStatus) : Int = when(status){
    PassStatus.ACTIVE -> R.color.status_active
    PassStatus.NOT_STARTED -> R.color.status_not_started
    PassStatus.EXPIRED -> R.color.status_expired
    PassStatus.EXHAUSTED -> R.color.status_exhausted
    PassStatus.BLOCKED -> R.color.status_blocked
}

@Composable
fun statusLabel(status: PassStatus) : String = stringResource(statusTextRes(status))

@Composable
fun statusColor(status: PassStatus) : Color = colorResource(statusColorRes(status))