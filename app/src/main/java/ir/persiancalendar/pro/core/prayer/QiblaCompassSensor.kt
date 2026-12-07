package ir.persiancalendar.pro.core.prayer
enum class CompassSensorStatus { OK, LOW_ACCURACY_NEEDS_CALIBRATION, SENSOR_UNAVAILABLE }
data class QiblaCompassState(val qiblaBearingFromNorth:Float,val deviceAzimuth:Float,val relativeQiblaAngle:Float,val sensorStatus:CompassSensorStatus)
