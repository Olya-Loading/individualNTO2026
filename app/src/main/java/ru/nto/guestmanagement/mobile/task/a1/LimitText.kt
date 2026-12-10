package ru.nto.guestmanagement.mobile.task.a1

import androidx.compose.ui.Modifier

fun limitText(maxEntries: Int, modifier: Modifier = Modifier): String {
    var limit = "Лимит: " + maxEntries

    if (maxEntries == 1) return "Разовый пропуск"
    val hasTeenEnding = maxEntries % 100 in 11..14
    if (!hasTeenEnding && maxEntries % 10 == 1) {
        limit += " проход"
    } else if (!hasTeenEnding && maxEntries % 10 in 2..4) {
        limit += " прохода"
    } else {
        limit += " проходов"
    }
    return limit
}