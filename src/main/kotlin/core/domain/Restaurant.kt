package core.domain

data class Restaurant (
    val id: RestaurantId,
    val name: String,
    val description: String,
    val address: Address,
    val cuisineType: CuisineType
)

@JvmInline
value class RestaurantId(val value: String)