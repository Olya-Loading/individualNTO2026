package ru.nto.guestmanagement.mobile.task.a1

import androidx.compose.ui.Modifier

fun limitText(maxEntries: Int, modifier: Modifier = Modifier): String {
    var limit = "Лимит: " + maxEntries

    if (maxEntries == 1) return "Разовый пропуск"
    else if (maxEntries % 10 == 1 && maxEntries != 11) {
        limit += " проход"
    } else if (maxEntries % 10 >= 2 && maxEntries % 10 <= 4) {
        limit += " прохода"
    } else {
        limit += " проходов"
    }
    return limit
}