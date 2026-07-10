package com.foodiefix.service;

import com.foodiefix.entity.DiningOrder;
import com.foodiefix.entity.MenuItem;
import com.foodiefix.entity.OrderItem;
import com.foodiefix.entity.OrderStatus;
import com.foodiefix.entity.RestaurantTable;
import com.foodiefix.entity.TableStatus;
import com.foodiefix.exception.ResourceNotFoundException;
import com.foodiefix.repository.DiningOrderRepository;
import com.foodiefix.repository.MenuItemRepository;
import com.foodiefix.repository.RestaurantTableRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
public class OrderService {

    private final DiningOrderRepository diningOrderRepository;
    private final RestaurantTableRepository restaurantTableRepository;
    private final MenuItemRepository menuItemRepository;

    private static final List<OrderStatus> ACTIVE_STATUSES = Arrays.asList(
            OrderStatus.PLACED, OrderStatus.PREPARING, OrderStatus.READY
    );

    public OrderService(DiningOrderRepository diningOrderRepository,
                         RestaurantTableRepository restaurantTableRepository,
                         MenuItemRepository menuItemRepository) {
        this.diningOrderRepository = diningOrderRepository;
        this.restaurantTableRepository = restaurantTableRepository;
        this.menuItemRepository = menuItemRepository;
    }

    public Page<DiningOrder> getKitchenQueue(Pageable pageable) {
        return diningOrderRepository.findByStatusIn(ACTIVE_STATUSES, pageable);
    }

    @Transactional
    public DiningOrder updateStatus(Long id, OrderStatus status) {
        DiningOrder order = diningOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));

        order.setStatus(status);

        if (status == OrderStatus.PAID) {
            RestaurantTable table = order.getTable();
            if (table != null) {
                table.setStatus(TableStatus.AVAILABLE);
                restaurantTableRepository.save(table);
            }
        }

        return diningOrderRepository.save(order);
    }

    @Transactional
    public DiningOrder createOrder(DiningOrder order) {
        double total = 0.0;

        if (order.getTable() != null && order.getTable().getId() != null) {
            RestaurantTable table = restaurantTableRepository.findById(order.getTable().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Table not found with id: " + order.getTable().getId()));
            order.setTable(table);
            table.setStatus(TableStatus.OCCUPIED);
            restaurantTableRepository.save(table);
        }

        if (order.getItems() != null) {
            for (OrderItem item : order.getItems()) {
                Long menuItemId = item.getMenuItem() != null ? item.getMenuItem().getId() : null;
                if (menuItemId == null) {
                    throw new ResourceNotFoundException("Each order item must reference a valid menu item");
                }
                MenuItem menuItem = menuItemRepository.findById(menuItemId)
                        .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id: " + menuItemId));

                item.setMenuItem(menuItem);
                item.setPrice(menuItem.getBasePrice());
                item.setOrder(order);

                total += menuItem.getBasePrice() * item.getQuantity();
            }
        }

        order.setStatus(OrderStatus.PLACED);
        order.setTotalAmount(total);

        return diningOrderRepository.save(order);
    }
}
