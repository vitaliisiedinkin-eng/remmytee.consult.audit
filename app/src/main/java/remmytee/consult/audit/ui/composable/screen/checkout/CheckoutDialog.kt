package remmytee.consult.audit.ui.composable.screen.checkout

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import remmytee.consult.audit.data.entity.BookingEntity

@Composable
fun CheckoutDialog(
    booking: BookingEntity,
    onConfirm: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onConfirm,
        title = { Text("Consultation confirmed") },
        text = {
            Text(
                "Booking #${booking.bookingNumber} is confirmed. Your REMMYTEE consultant will be waiting in the online conference or at the office address at the scheduled time."
            )
        },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("View bookings")
            }
        },
    )
}
