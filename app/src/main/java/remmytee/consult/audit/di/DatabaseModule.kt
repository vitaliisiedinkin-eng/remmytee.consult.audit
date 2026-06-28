package remmytee.consult.audit.di

import androidx.room.Room
import remmytee.consult.audit.data.database.ZPOHSDatabase
import org.koin.dsl.module

private const val DB_NAME = "zpohs_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = ZPOHSDatabase::class.java,
        name = DB_NAME
        ).build()
    }

    single { get<ZPOHSDatabase>().bookingDao()}

}