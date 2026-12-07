package ir.persiancalendar.pro.data.local.entity
import java.util.UUID
data class EventEntity(val id:String=UUID.randomUUID().toString(), val title:String, val startInstant:Long, val endInstant:Long, val localStartDate:String, val localEndDate:String, val recurrenceRule:String?=null)
data class ReminderEntity(val id:String=UUID.randomUUID().toString(), val eventId:String, val triggerAt:Long, val offsetMinutes:Int=0, val enabled:Boolean=true)
data class TaskEntity(val id:String=UUID.randomUUID().toString(), val title:String, val status:Int=0, val progress:Int=0)
data class EventWithReminders(val event:EventEntity, val reminders:List<ReminderEntity>)
data class TaskWithSubtasks(val task:TaskEntity, val subtasks:List<TaskEntity>)
data class CalendarSourceEntity(val id:String=UUID.randomUUID().toString(), val name:String, val type:String="LOCAL")
data class SavedFilterEntity(val id:String=UUID.randomUUID().toString(), val name:String, val query:String)
