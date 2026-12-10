package org.example.dao.interfaces;

import org.example.entity.MenuItem;
import java.util.List;

public interface MenuItemService {

    MenuItem getMenuItemById(int itemId);

    List<MenuItem> getAllMenuItems();

    String addMenuItem(MenuItem menuItemData);

    MenuItem updateMenuItem(MenuItem menuItemData);

    String deleteMenuItem(int itemId);
}
