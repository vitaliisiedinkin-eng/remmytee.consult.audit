package remmytee.consult.audit.di

import remmytee.consult.audit.data.datastore.ZPOHSOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { ZPOHSOnboardingPrefs(androidContext()) }
}