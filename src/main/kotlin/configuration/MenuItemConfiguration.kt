package configuration

import core.usecases.CreateMenuItemUseCase
import infrastructure.repository.MenuItemRepository
import infrastructure.repository.RestaurantRepository
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.jpa.repository.config.EnableJpaRepositories
import org.springframework.transaction.annotation.EnableTransactionManagement

@Configuration
@EnableJpaRepositories(basePackages = ["infrastructure.jpa.repositories"])
@EnableTransactionManagement
class MenuItemConfiguration {
    @Bean
    fun createMenuItemUseCase(
        menuItemRepository: MenuItemRepository,
        restaurantRepository: RestaurantRepository
    ) : CreateMenuItemUseCase = CreateMenuItemUseCase(menuItemRepository, restaurantRepository)
}