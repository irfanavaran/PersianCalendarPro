package ir.persiancalendar.pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import ir.persiancalendar.pro.ui.screens.CalendarHomeScreen
import ir.persiancalendar.pro.ui.theme.PersianCalendarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PersianCalendarTheme { CalendarHomeScreen() } }
    }
}
