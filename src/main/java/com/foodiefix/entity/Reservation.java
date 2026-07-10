package com.foodiefix.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @Column(name = "customer_phone")
    private String customerPhone;

    @ManyToOne
    @JoinColumn(name = "table_id")
    private RestaurantTable table;

    // No @JsonFormat here on purpose: Jackson's default jackson-datatype-jsr310
    // module parses LocalDateTime using ISO_LOCAL_DATE_TIME, which accepts both
    // "2026-07-09T13:46" (what an HTML <input type="datetime-local"> sends when
    // the user hasn't touched seconds) and "2026-07-09T13:46:00". A strict
    // custom pattern requiring seconds broke every reservation submitted from
    // the browser's native datetime picker.
    @Column(name = "reservation_time", nullable = false)
    private LocalDateTime reservationTime;

    @Column(name = "guest_count", nullable = false)
    private Integer guestCount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReservationStatus status = ReservationStatus.PENDING;
}

