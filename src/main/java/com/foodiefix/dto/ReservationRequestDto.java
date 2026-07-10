package com.foodiefix.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationRequestDto {
    private String customerName;
    private String customerPhone;
    private Long tableId;
    private LocalDateTime reservationTime;
    private Integer guestCount;
}
