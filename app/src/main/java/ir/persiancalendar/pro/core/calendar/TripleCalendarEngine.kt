package ir.persiancalendar.pro.core.calendar

import java.time.LocalDate
import java.time.DayOfWeek

data class JalaliDate(val year: Int, val month: Int, val day: Int) {
    fun formatted(): String = "%04d/%02d/%02d".format(year, month, day)
}
data class TripleDateInfo(val gregorianDate: LocalDate, val jalali: JalaliDate, val dayOfWeek: DayOfWeek)

object TripleCalendarEngine {
    private val gMonthDays = intArrayOf(31,28,31,30,31,30,31,31,30,31,30,31)
    private val jMonthDays = intArrayOf(31,31,31,31,31,31,30,30,30,30,30,29)

    fun fromGregorian(date: LocalDate): TripleDateInfo =
        TripleDateInfo(date, gregorianToJalali(date.year, date.monthValue, date.dayOfMonth), date.dayOfWeek)

    fun gregorianToJalali(gy: Int, gm: Int, gd: Int): JalaliDate {
        var gYear = gy - 1600
        val gMonth = gm - 1
        val gDay = gd - 1
        var gDayNo = 365 * gYear + (gYear + 3) / 4 - (gYear + 99) / 100 + (gYear + 399) / 400
        for (i in 0 until gMonth) gDayNo += gMonthDays[i]
        if (gMonth > 1 && isGregorianLeap(gy)) gDayNo++
        gDayNo += gDay
        var jDayNo = gDayNo - 79
        val jNp = jDayNo / 12053
        jDayNo %= 12053
        var jy = 979 + 33 * jNp + 4 * (jDayNo / 1461)
        jDayNo %= 1461
        if (jDayNo >= 366) {
            jy += (jDayNo - 1) / 365
            jDayNo = (jDayNo - 1) % 365
        }
        var jm = 0
        while (jm < 11 && jDayNo >= jMonthDays[jm]) {
            jDayNo -= jMonthDays[jm]
            jm++
        }
        return JalaliDate(jy, jm + 1, jDayNo + 1)
    }

    fun jalaliToGregorian(jy: Int, jm: Int, jd: Int): LocalDate {
        require(jm in 1..12 && jd >= 1 && jd <= jalaliMonthLength(jy, jm))
        val jy0 = jy - 979
        var jDayNo = 365 * jy0 + (jy0 / 33) * 8 + ((jy0 % 33) + 3) / 4
        for (i in 0 until jm - 1) jDayNo += jMonthDays[i]
        jDayNo += jd - 1
        var gDayNo = jDayNo + 79
        var gy = 1600 + 400 * (gDayNo / 146097)
        gDayNo %= 146097
        var leap = true
        if (gDayNo >= 36525) {
            gDayNo--
            gy += 100 * (gDayNo / 36524)
            gDayNo %= 36524
            if (gDayNo >= 365) gDayNo++ else leap = false
        }
        gy += 4 * (gDayNo / 1461)
        gDayNo %= 1461
        if (gDayNo >= 366) {
            leap = false
            gDayNo--
            gy += gDayNo / 365
            gDayNo %= 365
        }
        var gm = 0
        while (gm < 11) {
            val days = gMonthDays[gm] + if (gm == 1 && leap) 1 else 0
            if (gDayNo < days) break
            gDayNo -= days
            gm++
        }
        return LocalDate.of(gy, gm + 1, gDayNo + 1)
    }

    fun jalaliMonthLength(year: Int, month: Int): Int =
        when (month) { in 1..6 -> 31; in 7..11 -> 30; 12 -> if (isJalaliLeapYear(year)) 30 else 29; else -> error("Invalid month") }

    fun isJalaliLeapYear(year: Int): Boolean =
        jalaliToGregorian(year + 1, 1, 1).toEpochDay() - jalaliToGregorian(year, 1, 1).toEpochDay() == 366L

    private fun isGregorianLeap(year: Int) = year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)
    fun formatDigits(value: String, persian: Boolean = true): String =
        if (!persian) value else value.map { if (it in '0'..'9') ('۰'.code + it.code - '0'.code).toChar() else it }.joinToString()
}
