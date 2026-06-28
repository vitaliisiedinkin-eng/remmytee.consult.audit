package remmytee.consult.audit.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import remmytee.consult.audit.data.dao.BookingDao
import remmytee.consult.audit.data.database.converter.Converters
import remmytee.consult.audit.data.entity.BookingEntity

@Database(
    entities = [BookingEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class ZPOHSDatabase : RoomDatabase() {

    abstract fun bookingDao(): BookingDao
}

