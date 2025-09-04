package core.domain

data class DietaryInfo (
    val isVegan: Boolean = false,
    val isVegetarian: Boolean = false,
    val isGlutenFree: Boolean = false,
    val isKeto: Boolean = false,
    val isDairyFree: Boolean = false,
    val allergens: Set<Allergen> = emptySet()
)