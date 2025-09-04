package infrastructure.jpa.repositories

import infrastructure.jpa.entities.JpaMenuItem
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface MenuItemJpaRepository : JpaRepository<JpaMenuItem, String> {

}