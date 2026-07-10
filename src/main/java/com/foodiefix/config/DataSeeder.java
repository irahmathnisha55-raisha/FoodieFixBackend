package com.foodiefix.config;

import com.foodiefix.entity.*;
import com.foodiefix.repository.MenuItemRepository;
import com.foodiefix.repository.RestaurantTableRepository;
import com.foodiefix.repository.SystemUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataSeeder implements CommandLineRunner {

    private final SystemUserRepository systemUserRepository;
    private final RestaurantTableRepository restaurantTableRepository;
    private final MenuItemRepository menuItemRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(SystemUserRepository systemUserRepository,
                       RestaurantTableRepository restaurantTableRepository,
                       MenuItemRepository menuItemRepository,
                       PasswordEncoder passwordEncoder) {
        this.systemUserRepository = systemUserRepository;
        this.restaurantTableRepository = restaurantTableRepository;
        this.menuItemRepository = menuItemRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        seedUsers();
        seedTables();
        seedMenu();
    }

    private void seedUsers() {
        if (systemUserRepository.count() == 0) {
            SystemUser manager = new SystemUser(null, "manager", passwordEncoder.encode("manager123"), "Alex Morgan", UserRole.MANAGER);
            SystemUser receptionist = new SystemUser(null, "reception", passwordEncoder.encode("reception123"), "Jamie Lee", UserRole.RECEPTIONIST);
            SystemUser chef = new SystemUser(null, "chef", passwordEncoder.encode("chef123"), "Chris Rivera", UserRole.HEAD_CHEF);
            SystemUser server = new SystemUser(null, "server", passwordEncoder.encode("server123"), "Sam Carter", UserRole.SERVER);

            systemUserRepository.save(manager);
            systemUserRepository.save(receptionist);
            systemUserRepository.save(chef);
            systemUserRepository.save(server);
        }
    }

    private void seedTables() {
        if (restaurantTableRepository.count() == 0) {
            restaurantTableRepository.save(new RestaurantTable(null, 1, 2, TableStatus.AVAILABLE, true));
            restaurantTableRepository.save(new RestaurantTable(null, 2, 4, TableStatus.AVAILABLE, true));
            restaurantTableRepository.save(new RestaurantTable(null, 3, 4, TableStatus.AVAILABLE, true));
            restaurantTableRepository.save(new RestaurantTable(null, 4, 6, TableStatus.AVAILABLE, true));
            restaurantTableRepository.save(new RestaurantTable(null, 5, 8, TableStatus.AVAILABLE, true));
        }
    }

    private void seedMenu() {
        if (menuItemRepository.count() == 0) {
            menuItemRepository.save(new MenuItem(null, "Margherita Pizza", "Classic pizza with tomato, mozzarella, and basil", 12.99, MenuCategory.MAIN_COURSE, true));
            menuItemRepository.save(new MenuItem(null, "Caesar Salad", "Crisp romaine, parmesan, croutons, Caesar dressing", 8.49, MenuCategory.SALAD, true));
            menuItemRepository.save(new MenuItem(null, "Chocolate Cake", "Rich layered chocolate cake with ganache", 6.99, MenuCategory.DESSERT, true));
        }
    }
}
