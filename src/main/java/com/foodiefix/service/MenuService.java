package com.foodiefix.service;

import com.foodiefix.entity.MenuItem;
import com.foodiefix.exception.ResourceNotFoundException;
import com.foodiefix.repository.MenuItemRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class MenuService {

    private final MenuItemRepository menuItemRepository;

    public MenuService(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    public Page<MenuItem> getMenu(Pageable pageable) {
        return menuItemRepository.findAll(pageable);
    }

    public MenuItem saveItem(MenuItem item) {
        return menuItemRepository.save(item);
    }

    public void deleteItem(Long id) {
        MenuItem item = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id: " + id));
        menuItemRepository.delete(item);
    }
}
