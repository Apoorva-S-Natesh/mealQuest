package configuration.dtos

import core.domain.MenuItem
import java.math.BigDecimal
import java.time.LocalDateTime

class MenuItemResponseDto (
    val id: String,
    val restaurantId: String,
    val name: String,
    val description: String,
    val price: BigDecimal,
    val category: String,
    val isAvailable: Boolean,
    val preparationTime: Int,
    val imageUrl: String?,
    val dietaryInfo: DietaryInfoDto,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
) {
    companion object {
        fun fromDomain(menuItem: MenuItem): MenuItemResponseDto = MenuItemResponseDto(
            id = menuItem.id.value,
            restaurantId = menuItem.restaurantId.value,
            name = menuItem.name,
            description = menuItem.description,
            price = menuItem.price,
            category = menuItem.category.name,
            isAvailable = menuItem.isAvailable,
            preparationTime = menuItem.preparationTime,
            imageUrl = menuItem.imageUrl,
            dietaryInfo = DietaryInfoDto(
                isVegan = menuItem.dietaryInfo.isVegan,
                isVegetarian = menuItem.dietaryInfo.isVegetarian,
                isGlutenFree = menuItem.dietaryInfo.isGlutenFree,
                isKeto = menuItem.dietaryInfo.isKeto,
                isDairyFree = menuItem.dietaryInfo.isDairyFree,
                allergens = menuItem.dietaryInfo.allergens.map { it.name }
            ),
            createdAt = menuItem.createdAt,
            updatedAt = menuItem.updatedAt
        )
    }
}