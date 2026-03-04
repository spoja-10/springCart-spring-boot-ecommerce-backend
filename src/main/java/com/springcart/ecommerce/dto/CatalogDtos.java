package com.springcart.ecommerce.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class CatalogDtos {
    public record CategoryRequest(@NotBlank String name, String description) {}

    public record ProductRequest(
            @NotBlank String name,
            @NotBlank String description,
            @NotNull @DecimalMin("0.01") BigDecimal price,
            @NotNull @Min(0) Integer inventoryQuantity,
            @NotNull Long categoryId
    ) {}
}
