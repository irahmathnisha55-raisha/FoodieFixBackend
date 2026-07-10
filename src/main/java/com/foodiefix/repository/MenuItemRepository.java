package com.foodiefix.repository;

import com.foodiefix.entity.MenuCategory;
import com.foodiefix.entity.MenuItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    Page<MenuItem> findByCategory(MenuCategory category, Pageable pageable);
}
