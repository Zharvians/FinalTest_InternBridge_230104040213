package id.antasari.internbridge_230104040213.core.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateUtils {

    fun format(date: Date, pattern: String): String {
        return SimpleDateFormat(pattern, Locale.getDefault()).format(date)
    }

    fun today(pattern: String): String {
        return format(Date(), pattern)
    }
}
