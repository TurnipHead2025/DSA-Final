package com.sheri.warehouse.orders;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateOrderRequest(
        @NotNull Long customerId,
        LocalDate orderDate,
        @NotNull @Min(1) @Max(10) Integer priorityLevel,
        @NotEmpty List<@Valid ItemRequest> items) {

    public record ItemRequest(
            @NotNull Long productId,
            @NotNull @Positive Integer quantity) {
    }
}
