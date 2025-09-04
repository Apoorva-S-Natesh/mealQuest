package core.usecases

import core.domain.DietaryInfo
import core.domain.MenuCategory
import core.domain.MenuItem
import core.domain.MenuItemId
import core.domain.RestaurantId
import infrastructure.repository.MenuItemRepository
import infrastructure.repository.RestaurantRepository
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.UUID
import kotlin.String

class CreateMenuItemUseCase (
    private val menuItemRepository: MenuItemRepository,
    private val restaurantRepository: RestaurantRepository,
){
    fun execute(request: CreateMenuItemRequest): CreateMenuItemResult {
        if (!restaurantRepository.existsById(request.restaurantId)) {
            return CreateMenuItemResult.RestaurantNotFound
        }
        val validationResult = validateMenuItemRequest(request)
        if (validationResult != null) {
            return CreateMenuItemResult.ValidationError(validationResult)
        }
        val menuItem = MenuItem(
            id = MenuItemId(generateUUID()),
            restaurantId = request.restaurantId,
            name = request.name,
            description = request.description,
            price = request.price,
            category = request.category,
            dietaryInfo = request.dietaryInfo,
            isAvailable = true,
            preparationTime = request.preparationTime,
            imageUrl = request.imageUrl,
            createdAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now()
        )
        val savedMenuItem = menuItemRepository.save(menuItem)
        return CreateMenuItemResult.Success(savedMenuItem)
    }

    private fun validateMenuItemRequest(request: CreateMenuItemRequest): String? {
        return when {
            request.name.isBlank() -> "Name cannot be blank"
            request.price <= BigDecimal.ZERO -> "Price should be greater than zero"
            request.preparationTime <= 0 -> "Preparation time should be greater than zero"
            request.description.length > 500 -> "Description cannot exceed 500 characters"
         else -> null
        }
    }

    private fun generateUUID(): String = UUID.randomUUID().toString()
}

data class CreateMenuItemRequest(
    val restaurantId: RestaurantId,
    val name: String,
    val description: String,
    val price: BigDecimal,
    val category: MenuCategory,
    val dietaryInfo: DietaryInfo,
    val preparationTime: Int,
    val imageUrl: String?,
)

sealed class CreateMenuItemResult {
    data class Success(val menuItem: MenuItem) : CreateMenuItemResult()
    object RestaurantNotFound : CreateMenuItemResult()
    data class ValidationError(val message: String) : CreateMenuItemResult()
    data class ImageUploadFailed(val message: String) : CreateMenuItemResult()
}