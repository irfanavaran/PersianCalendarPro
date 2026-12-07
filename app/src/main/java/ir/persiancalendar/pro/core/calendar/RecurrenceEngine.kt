package ir.persiancalendar.pro.core.calendar
import java.time.LocalDate
enum class RecurrenceFrequency { NONE, DAILY, WEEKLY, MONTHLY, YEARLY }
data class ParsedRecurrenceRule(val frequency: RecurrenceFrequency = RecurrenceFrequency.NONE, val interval: Int = 1, val count: Int? = null, val untilDate: LocalDate? = null) {
    fun toRuleString(): String? = if (frequency == RecurrenceFrequency.NONE) null else buildList {
        add("FREQ=${frequency.name}")
        if (interval > 1) add("INTERVAL=$interval")
        count?.let { add("COUNT=$it") }
        untilDate?.let { add("UNTIL=$it") }
    }.joinToString(";")
    companion object {
        fun parse(raw: String?): ParsedRecurrenceRule {
            if (raw.isNullOrBlank()) return ParsedRecurrenceRule()
            val map = raw.split(";").mapNotNull { part -> part.split("=", limit=2).takeIf { it.size==2 }?.let { it[0] to it[1] } }.toMap()
            return ParsedRecurrenceRule(
                frequency = runCatching { RecurrenceFrequency.valueOf(map["FREQ"] ?: "NONE") }.getOrDefault(RecurrenceFrequency.NONE),
                interval = (map["INTERVAL"]?.toIntOrNull() ?: 1).coerceAtLeast(1),
                count = map["COUNT"]?.toIntOrNull(),
                untilDate = runCatching { map["UNTIL"]?.let(LocalDate::parse) }.getOrNull()
            )
        }
    }
}
