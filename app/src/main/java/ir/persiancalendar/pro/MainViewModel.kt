package ir.persiancalendar.pro
import androidx.lifecycle.ViewModel
import java.time.LocalDate
class MainViewModel : ViewModel() {
    var selectedDate: LocalDate = LocalDate.now()
        private set
    fun moveDay(days: Long) { selectedDate = selectedDate.plusDays(days) }
}
