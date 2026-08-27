package com.example.supermarketapp.db

import androidx.room.TypeConverter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class Convert {
    //format που δεν επηρεάζεται από τη ζώνη ώρας
    private val formatter = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }

    @TypeConverter
    fun fromString(value: String?): Date? {
        // Μετατρέπει σε αντικείμενο Date
        return value?.let {
            formatter.parse(it)
        }
    }

    @TypeConverter
    fun dateToString(date: Date?): String? {
        // Μετατρέπει σε String για να το αποθηκεύσει στη βάση
        return date?.let {
            formatter.format(it)
        }
    }
}