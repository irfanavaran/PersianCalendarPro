package ir.persiancalendar.pro.ui.screens
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import ir.persiancalendar.pro.core.calendar.TripleCalendarEngine

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarHomeScreen() {
    var date by remember { mutableStateOf(LocalDate.now()) }
    val info = TripleCalendarEngine.fromGregorian(date)
    Scaffold(topBar = { TopAppBar(title = { Text("تقویم فارسی حرفه‌ای") }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("تاریخ شمسی", style = MaterialTheme.typography.titleMedium)
            Text(TripleCalendarEngine.formatDigits(info.jalali.formatted()), style = MaterialTheme.typography.headlineLarge)
            Text("تاریخ میلادی: $date")
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = { date = date.minusDays(1) }) { Text("روز قبل") }
                OutlinedButton(onClick = { date = LocalDate.now() }) { Text("امروز") }
                OutlinedButton(onClick = { date = date.plusDays(1) }) { Text("روز بعد") }
            }
            Divider()
            Text("این بسته، نسخه پایه قابل بیلد است. قابلیت‌های پیشرفته‌ای که در PDF توصیف شده‌اند هنوز به‌طور کامل پیاده‌سازی نشده‌اند.", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
