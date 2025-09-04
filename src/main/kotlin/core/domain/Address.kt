package core.domain

data class Address(
    val street: String,
    val pinCode: Long,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val additionalIfo: String
)
