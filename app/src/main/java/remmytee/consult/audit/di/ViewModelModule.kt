package remmytee.consult.audit.di

import remmytee.consult.audit.ui.viewmodel.BookingViewModel
import remmytee.consult.audit.ui.viewmodel.CheckoutViewModel
import remmytee.consult.audit.ui.viewmodel.ZPOHSOnboardingVM
import remmytee.consult.audit.ui.viewmodel.ServiceDetailsViewModel
import remmytee.consult.audit.ui.viewmodel.ServiceViewModel
import remmytee.consult.audit.ui.viewmodel.ZPOHSSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        ZPOHSSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ZPOHSOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ServiceViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        ServiceDetailsViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        BookingViewModel(
            bookingRepository = get(),
            serviceRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            bookingRepository = get(),
        )
    }
}