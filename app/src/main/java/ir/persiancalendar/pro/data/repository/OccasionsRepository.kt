package ir.persiancalendar.pro.data.repository
data class OccasionRuleItem(val month:Int,val day:Int,val title:String,val isHoliday:Boolean=false,val category:String="عمومی")
data class ResolvedOccasion(val title:String,val isHoliday:Boolean,val category:String)
class OccasionsRepository
