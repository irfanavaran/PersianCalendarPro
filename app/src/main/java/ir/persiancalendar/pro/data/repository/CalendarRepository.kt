package ir.persiancalendar.pro.data.repository
import ir.persiancalendar.pro.data.local.entity.EventEntity
class CalendarRepository {
    private val events = mutableListOf<EventEntity>()
    fun all(): List<EventEntity> = events.toList()
    fun save(event: EventEntity) { events.removeAll { it.id == event.id }; events.add(event) }
}
