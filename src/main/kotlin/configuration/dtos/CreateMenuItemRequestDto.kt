package configuration.dtos

import java.math.BigDecimal

class CreateMenuItemRequestDto (
    val restaurantId: String,
    val name: String,
    val description: String,
    val price: BigDecimal,
    val category: String,
    val preparationTime: Int,
    val isVegan: Boolean = false,
    val isVegetarian: Boolean = false,
    val isGlutenFree: Boolean = false,
    val isKeto: Boolean = false,
    val isDairyFree: Boolean = false,
    val allergens: List<String> = emptyList(),
    val imageUrl: String
)
