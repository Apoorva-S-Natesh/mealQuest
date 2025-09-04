package infrastructure.repository

import core.domain.MenuItem
import core.domain.MenuItemId

interface MenuItemRepository {
    fun save(menuItem: MenuItem): MenuItem
    fun findById(id: MenuItemId): MenuItem?
    fun delete(id: MenuItemId): Boolean
}