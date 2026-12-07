package ir.persiancalendar.pro.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ir.persiancalendar.pro.core.calendar.TripleCalendarEngine
import java.time.LocalDate

@Composable
fun TodayScreen(date: LocalDate = LocalDate.now()) {
    val info = TripleCalendarEngine.fromGregorian(date)
    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("تقویم فارسی", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(24.dp))
        Text(TripleCalendarEngine.formatDigits(info.jalali.formatted()), style = MaterialTheme.typography.displayMedium)
        Text("${date.dayOfWeek}  •  ${date}", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(12.dp))
        Text("نسخه پایه بازسازی‌شده از مستندات", style = MaterialTheme.typography.bodyMedium)
    }
}
