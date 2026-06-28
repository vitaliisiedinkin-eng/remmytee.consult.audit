package remmytee.consult.audit.di

import remmytee.consult.audit.data.repository.BookingRepository
import remmytee.consult.audit.data.repository.ZPOHSOnboardingRepo
import remmytee.consult.audit.data.repository.ServiceRepository
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        ZPOHSOnboardingRepo(
            zpohsOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ServiceRepository() }

    single{
        BookingRepository(
            bookingDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}