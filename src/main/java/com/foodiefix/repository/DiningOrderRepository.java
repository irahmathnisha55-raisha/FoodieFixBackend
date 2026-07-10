package com.foodiefix.repository;

import com.foodiefix.entity.DiningOrder;
import com.foodiefix.entity.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DiningOrderRepository extends JpaRepository<DiningOrder, Long> {
    Page<DiningOrder> findByStatusIn(List<OrderStatus> statuses, Pageable pageable);
}
