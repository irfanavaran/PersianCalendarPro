package ir.persiancalendar.pro.data.model
enum class ThemeMode { SYSTEM, LIGHT, DARK }
enum class ThemePalette { TURQUOISE, EMERALD, NAVY, LAVENDER, TERRACOTTA }
enum class HijriMode { UMM_AL_QURA, ASTRONOMICAL }
data class UserSettings(val usePersianDigits:Boolean=true, val themeMode:ThemeMode=ThemeMode.SYSTEM, val themePalette:ThemePalette=ThemePalette.TURQUOISE, val hijriMode:HijriMode=HijriMode.UMM_AL_QURA, val hijriOffsetDays:Int=0)
data class PrayerSettings(val latitude:Double=35.6892, val longitude:Double=51.3890, val cityName:String="تهران")
