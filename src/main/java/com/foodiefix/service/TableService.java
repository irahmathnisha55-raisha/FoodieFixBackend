package com.foodiefix.service;

import com.foodiefix.entity.RestaurantTable;
import com.foodiefix.entity.TableStatus;
import com.foodiefix.exception.ResourceNotFoundException;
import com.foodiefix.repository.RestaurantTableRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TableService {

    private final RestaurantTableRepository restaurantTableRepository;

    public TableService(RestaurantTableRepository restaurantTableRepository) {
        this.restaurantTableRepository = restaurantTableRepository;
    }

    public Page<RestaurantTable> getAllTables(Pageable pageable) {
        return restaurantTableRepository.findAll(pageable);
    }

    public RestaurantTable createTable(RestaurantTable table) {
        return restaurantTableRepository.save(table);
    }

    public RestaurantTable updateTableStatus(Long id, TableStatus status) {
        RestaurantTable table = restaurantTableRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Table not found with id: " + id));
        table.setStatus(status);
        return restaurantTableRepository.save(table);
    }

    public void deleteTable(Long id) {
        RestaurantTable table = restaurantTableRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Table not found with id: " + id));
        restaurantTableRepository.delete(table);
    }
}
