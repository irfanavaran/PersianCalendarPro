package ir.persiancalendar.pro.data.repository
data class IranCity(val name:String,val province:String,val lat:Double,val lon:Double)
class IranCitiesRepository { val cities = listOf(IranCity("تهران","تهران",35.6892,51.3890)) }
