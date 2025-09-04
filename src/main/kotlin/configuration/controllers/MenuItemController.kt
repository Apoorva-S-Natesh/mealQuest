package configuration.controllers

import configuration.dtos.CreateMenuItemRequestDto
import configuration.dtos.MenuItemResponseDto
import core.domain.Allergen
import core.domain.DietaryInfo
import core.domain.MenuCategory
import core.domain.RestaurantId
import core.usecases.CreateMenuItemRequest
import core.usecases.CreateMenuItemResult
import core.usecases.CreateMenuItemUseCase
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/menu-items")
@CrossOrigin(origins = ["http://localhost:3000"])
class MenuItemController(
    private val createMenuItemUseCase: CreateMenuItemUseCase
) {
    @PostMapping("")
    fun createMenuItem(@RequestBody request: CreateMenuItemRequestDto): ResponseEntity<MenuItemResponseDto> {
        val useCaseRequest = CreateMenuItemRequest(
            restaurantId = RestaurantId(request.restaurantId),
            name = request.name,
            description = request.description,
            price = request.price,
            category = MenuCategory.valueOf(request.category),
            dietaryInfo = DietaryInfo(
                isVegan = request.isVegan,
                isVegetarian = request.isVegetarian,
                isGlutenFree = request.isGlutenFree,
                isKeto = request.isKeto,
                isDairyFree = request.isDairyFree,
                allergens = request.allergens.mapNotNull {
                    try {
                        Allergen.valueOf(it)
                    } catch (e: Exception) {
                        null
                    }
                }.toSet()
            ),
            preparationTime = request.preparationTime,
            imageUrl = request.imageUrl
        )

        return when (val result = createMenuItemUseCase.execute(useCaseRequest)) {
            is CreateMenuItemResult.Success -> ResponseEntity.ok(
                MenuItemResponseDto.fromDomain(result.menuItem)
            )

            is CreateMenuItemResult.RestaurantNotFound -> ResponseEntity.notFound().build()
            is CreateMenuItemResult.ValidationError -> ResponseEntity.badRequest().build()
            is CreateMenuItemResult.ImageUploadFailed -> ResponseEntity.status(500).build()
        }
    }
}