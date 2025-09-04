package infrastructure.jpa.entities

import core.domain.Allergen
import core.domain.DietaryInfo
import core.domain.MenuCategory
import core.domain.MenuItem
import core.domain.MenuItemId
import core.domain.RestaurantId
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "menu_items")
data class JpaMenuItem(
    @Id
    val id: String,
    @Column(name = "restaurant_id", nullable = false)
    val restaurantId: String,
    @Column(nullable = false, length = 100)
    val name: String,
    @Column(nullable = false, length = 500)
    val description: String,
    @Column(nullable = false, precision = 10, scale = 2)
    val price: BigDecimal,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val category: MenuCategory,
    @Enumerated(EnumType.STRING)
    @Column(name="is_available", nullable = false)
    val isAvailable: Boolean,
    @Column(name="preparation_time", nullable = false)
    val preparationTime: Int,
    @Column(name="image_url", nullable = true)
    val imageUrl: String?,
    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime,
    @Column(name = "updated_at", nullable = false)
    val updatedAt: LocalDateTime,
    // Dietary Info as embedded object
    @Column(name = "is_vegan", nullable = false)
    val isVegan: Boolean = false,
    @Column(name = "is_vegetarian", nullable = false)
    val isVegetarian: Boolean = false,
    @Column(name = "is_gluten_free", nullable = false)
    val isGlutenFree: Boolean = false,
    @Column(name = "is_keto", nullable = false)
    val isKeto: Boolean = false,
    @Column(name = "is_dairy_free", nullable = false)
    val isDairyFree: Boolean = false,
    @Column(name = "allergens")
    val allergens: String? = null // Comma-separated string
) {
    // Convert JPA entity to domain model
    fun toDomain(): MenuItem = MenuItem(
        id = MenuItemId(id),
        restaurantId = RestaurantId(restaurantId),
        name = name,
        description = description,
        price = price,
        category = category,
        dietaryInfo = DietaryInfo(
            isVegan = isVegan,
            isVegetarian = isVegetarian,
            isGlutenFree = isGlutenFree,
            isKeto = isKeto,
            isDairyFree = isDairyFree,
            allergens = allergens?.split(",")
                ?.mapNotNull { allergen ->
                    try {
                        Allergen.valueOf(allergen.trim())
                    } catch (e: Exception) {
                        null
                    }
                }?.toSet() ?: emptySet()
        ),
        isAvailable = isAvailable,
        preparationTime = preparationTime,
        imageUrl = imageUrl,
        createdAt = createdAt,
        updatedAt = updatedAt
    )

    companion object {
        // Convert domain model to JPA entity
        fun fromDomain(menuItem: MenuItem): JpaMenuItem = JpaMenuItem(
            id = menuItem.id.value,
            restaurantId = menuItem.restaurantId.value,
            name = menuItem.name,
            description = menuItem.description,
            price = menuItem.price,
            category = menuItem.category,
            isAvailable = menuItem.isAvailable,
            preparationTime = menuItem.preparationTime,
            imageUrl = menuItem.imageUrl,
            createdAt = menuItem.createdAt,
            updatedAt = menuItem.updatedAt,
            isVegan = menuItem.dietaryInfo.isVegan,
            isVegetarian = menuItem.dietaryInfo.isVegetarian,
            isGlutenFree = menuItem.dietaryInfo.isGlutenFree,
            isKeto = menuItem.dietaryInfo.isKeto,
            isDairyFree = menuItem.dietaryInfo.isDairyFree,
            allergens = if (menuItem.dietaryInfo.allergens.isNotEmpty()) {
                menuItem.dietaryInfo.allergens.joinToString(",") { it.name }
            } else null
        )
    }
}

