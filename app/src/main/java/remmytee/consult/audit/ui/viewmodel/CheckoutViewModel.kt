package remmytee.consult.audit.ui.viewmodel

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import remmytee.consult.audit.data.entity.BookingEntity
import remmytee.consult.audit.data.repository.BookingRepository
import remmytee.consult.audit.ui.state.DataUiState
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

class CheckoutViewModel(
    private val bookingRepository: BookingRepository,
) : ViewModel() {
    private val _bookingState = MutableStateFlow<DataUiState<BookingEntity>>(DataUiState.Empty)
    val orderState: StateFlow<DataUiState<BookingEntity>>
        get() = _bookingState.asStateFlow()

    private val _emailInvalidState = MutableStateFlow(false)
    val emailInvalidState: StateFlow<Boolean>
        get() = _emailInvalidState.asStateFlow()

    var customerName by mutableStateOf("")
        private set

    var customerPhone by mutableStateOf("")
        private set

    var customerEmail by mutableStateOf("")
        private set

    var preferredDate by mutableStateOf("")
        private set

    var notes by mutableStateOf("")
        private set

    fun updateCustomerName(input: String) {
        customerName = input
    }

    fun updateCustomerPhone(input: String) {
        customerPhone = input
    }

    fun updateCustomerEmail(input: String) {
        customerEmail = input
        if (_emailInvalidState.value) {
            _emailInvalidState.value = false
        }
    }

    fun updatePreferredDate(input: String) {
        preferredDate = input
    }

    fun updateNotes(input: String) {
        notes = input
    }

    fun placeBooking(serviceId: Int) {
        viewModelScope.launch {
            if (isEmailValid()) {
                _emailInvalidState.update { false }
                val names = customerName.trim().split(Regex("\\s+"), limit = 2)
                val booking = BookingEntity(
                    serviceId = serviceId,
                    bookingNumber = generateBookingsNumber(),
                    customerFirstName = names.firstOrNull().orEmpty(),
                    customerLastName = names.getOrNull(1).orEmpty(),
                    customerEmail = customerEmail,
                    timestamp = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES),
                )

                bookingRepository.save(booking)
                _bookingState.update { DataUiState.Populated(data = booking) }
            } else {
                _emailInvalidState.update { true }
            }
        }
    }

    private fun isEmailValid(): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(customerEmail).matches()
    }

    private fun generateBookingsNumber(): String {
        val chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"
        return (1..8)
            .map { chars.random() }
            .joinToString("")
    }
}
