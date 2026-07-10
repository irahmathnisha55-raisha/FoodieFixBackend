package com.foodiefix.controller;

import com.foodiefix.entity.DiningOrder;
import com.foodiefix.entity.OrderStatus;
import com.foodiefix.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/active")
    @PreAuthorize("hasRole('MANAGER') or hasRole('HEAD_CHEF') or hasRole('SERVER')")
    public ResponseEntity<Page<DiningOrder>> getActiveOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return new ResponseEntity<>(orderService.getKitchenQueue(pageable), HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasRole('MANAGER') or hasRole('SERVER')")
    public ResponseEntity<DiningOrder> create(@RequestBody DiningOrder order) {
        DiningOrder created = orderService.createOrder(order);
        return new ResponseEntity<>(created, HttpStatus.OK);
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('MANAGER') or hasRole('HEAD_CHEF') or hasRole('SERVER')")
    public ResponseEntity<DiningOrder> updateStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        DiningOrder updated = orderService.updateStatus(id, status);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
}
