package mealQuest.core.exceptions

import core.domain.MenuItemId

class MenuItemNotFoundException(menuItemId: MenuItemId) :
    Exception("menuItem with Id $menuItemId not found")