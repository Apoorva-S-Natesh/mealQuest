package core.domain

import java.math.BigDecimal
import java.time.LocalDateTime

data class MenuItem(
    val id: MenuItemId,
    val restaurantId: RestaurantId,
    val name: String,
    val description: String,
    val price: BigDecimal,
    val category: MenuCategory,
    val dietaryInfo: DietaryInfo,
    val isAvailable: Boolean,
    val preparationTime: Int, // minutes
    val imageUrl: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
) {
    fun isVegan(): Boolean = dietaryInfo.isVegan
}

@JvmInline
value class MenuItemId(val value: Int)

@JvmInline
value class RestaurantId(val value: Int)