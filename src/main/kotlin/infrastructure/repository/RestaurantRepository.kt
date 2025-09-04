package infrastructure.repository

import core.domain.RestaurantId

interface RestaurantRepository {
    fun existsById(id: RestaurantId): Boolean
}