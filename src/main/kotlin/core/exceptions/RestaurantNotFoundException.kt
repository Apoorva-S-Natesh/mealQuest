package mealQuest.core.exceptions

import core.domain.RestaurantId

class RestaurantNotFoundException(restaurantId: RestaurantId): Exception("restaurant with ID $restaurantId not found")