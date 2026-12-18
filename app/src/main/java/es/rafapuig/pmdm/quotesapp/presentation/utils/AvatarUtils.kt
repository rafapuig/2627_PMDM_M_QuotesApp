package es.rafapuig.pmdm.quotesapp.presentation.utils

import androidx.compose.ui.graphics.Color
import kotlin.math.absoluteValue


val brightAvatarColors50 = listOf(
    Color(0xFFFF3B30), Color(0xFFFF9500), Color(0xFFFFCC00), Color(0xFF34C759),
    Color(0xFF0A84FF), Color(0xFF5E5CE6), Color(0xFFFF2D55), Color(0xFFFF6B00),
    Color(0xFFFFD300), Color(0xFF30D158), Color(0xFF32ADE6), Color(0xFFAF52DE),
    Color(0xFFFF3E96), Color(0xFF64D2FF), Color(0xFFFF9F0A), Color(0xFF0A84FF),
    Color(0xFFFF007F), Color(0xFFFF5E3A), Color(0xFFFFAB40), Color(0xFFFFF100),
    Color(0xFF2DD36F), Color(0xFF00C7BE), Color(0xFF007AFF), Color(0xFF5856D6),
    Color(0xFFFF3B6F), Color(0xFFFF9500), Color(0xFFFFD60A), Color(0xFF30E0A5),
    Color(0xFF00D0FF), Color(0xFFBF5AF2), Color(0xFFFF2D55), Color(0xFFFF6B00),
    Color(0xFFFFEC00), Color(0xFF28FF7B), Color(0xFF00F0FF), Color(0xFF9B59B6),
    Color(0xFFFF1D8E), Color(0xFFFF6F61), Color(0xFFFFC300), Color(0xFF2CFF92),
    Color(0xFF1E90FF), Color(0xFFA040FF), Color(0xFFFF3F6F), Color(0xFFFFA500),
    Color(0xFFFFEB3B), Color(0xFF00FF7F), Color(0xFF00BFFF), Color(0xFF8A2BE2),
    Color(0xFFFF1493), Color(0xFFFF4500)
)


fun String.avatarInitials() = trim()
    .split("\\s+".toRegex())
    .filter { word -> word.isNotBlank() }
    .let { words ->
        when (words.size) {
            0 -> ""
            1 -> words.first().take(1)
            else -> "${words.first().take(1)}${words.last().take(1)}"
        }
    }
    .uppercase()

fun String.avatarColor(colors: List<Color> = brightAvatarColors50) =
    colors[hashCode().absoluteValue % colors.size]
