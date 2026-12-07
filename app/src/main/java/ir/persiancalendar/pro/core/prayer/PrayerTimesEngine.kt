package ir.persiancalendar.pro.core.prayer
import java.time.LocalDate
enum class PrayerType { FAJR, SUNRISE, DHUHR, ASR, SUNSET, MAGHRIB, ISHA }
data class PrayerTimeItem(val type:PrayerType,val epochMillis:Long,val formattedTime:String)
data class DailyPrayerTimes(val date:LocalDate,val cityName:String,val items:List<PrayerTimeItem>)
/** Placeholder only: actual astronomical calculation methods are not implemented in this starter. */
object PrayerTimesEngine
