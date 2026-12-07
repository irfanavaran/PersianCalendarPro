package ir.persiancalendar.pro.data.sync
data class SyncReport(val importedCount:Int=0,val updatedCount:Int=0,val conflictCount:Int=0)
class DeviceCalendarSyncManager { fun sync(): SyncReport = SyncReport() }
