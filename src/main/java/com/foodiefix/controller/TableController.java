package com.foodiefix.controller;

import com.foodiefix.entity.RestaurantTable;
import com.foodiefix.entity.TableStatus;
import com.foodiefix.service.TableService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tables")
public class TableController {

    private final TableService tableService;

    public TableController(TableService tableService) {
        this.tableService = tableService;
    }

    @GetMapping
    public ResponseEntity<Page<RestaurantTable>> getAllTables(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return new ResponseEntity<>(tableService.getAllTables(pageable), HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<RestaurantTable> create(@RequestBody RestaurantTable table) {
        RestaurantTable created = tableService.createTable(table);
        return new ResponseEntity<>(created, HttpStatus.OK);
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('MANAGER') or hasRole('RECEPTIONIST') or hasRole('SERVER')")
    public ResponseEntity<RestaurantTable> updateStatus(@PathVariable Long id, @RequestParam TableStatus status) {
        RestaurantTable updated = tableService.updateTableStatus(id, status);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        tableService.deleteTable(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
