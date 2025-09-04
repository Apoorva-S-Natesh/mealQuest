package configuration.dtos

class DietaryInfoDto(
    val isVegan: Boolean,
    val isVegetarian: Boolean,
    val isGlutenFree: Boolean,
    val isKeto: Boolean,
    val isDairyFree: Boolean,
    val allergens: List<String>
)