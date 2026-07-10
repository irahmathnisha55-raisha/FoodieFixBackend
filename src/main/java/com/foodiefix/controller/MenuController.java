package com.foodiefix.controller;

import com.foodiefix.entity.MenuItem;
import com.foodiefix.service.MenuService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping
    public ResponseEntity<Page<MenuItem>> getMenu(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return new ResponseEntity<>(menuService.getMenu(pageable), HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasRole('MANAGER') or hasRole('HEAD_CHEF')")
    public ResponseEntity<MenuItem> save(@RequestBody MenuItem item) {
        MenuItem saved = menuService.saveItem(item);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER') or hasRole('HEAD_CHEF')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        menuService.deleteItem(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
