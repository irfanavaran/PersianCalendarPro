package ir.persiancalendar.pro
import ir.persiancalendar.pro.core.calendar.TripleCalendarEngine
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class CalendarEngineTest {
    @Test fun jalaliNewYearBoundary() {
        assertEquals("1403/01/01", TripleCalendarEngine.gregorianToJalali(2024,3,20).formatted())
        assertEquals("1404/01/01", TripleCalendarEngine.gregorianToJalali(2025,3,21).formatted())
    }
    @Test fun jalaliConversionRoundTrip() {
        val date = TripleCalendarEngine.jalaliToGregorian(1403,1,1)
        assertEquals(LocalDate.of(2024,3,20), date)
    }
}
