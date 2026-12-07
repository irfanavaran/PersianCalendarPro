package ir.persiancalendar.pro.ui.theme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
private val Teal = Color(0xFF006A6A)
@Composable fun PersianCalendarTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = lightColorScheme(primary = Teal, secondary = Color(0xFFF6BE48)), content = content)
}
