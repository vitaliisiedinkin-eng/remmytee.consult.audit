package remmytee.consult.audit.data.model

import java.time.LocalTime

data class ServiceModel(
    val id: Int,
    val name: String,
    val description: String,
    val category: String,
    val price: Double,
    val durationMinutes: Int,
    val availableTime: List<LocalTime>? = null,
    val imageUrl: String,
    val features: List<String>,
    val portfolioTitle: String,
    val portfolioSummary: String,
    val articleTitle: String,
    val articleSummary: String,
)
