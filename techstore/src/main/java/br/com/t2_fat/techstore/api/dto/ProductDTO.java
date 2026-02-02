package br.com.t2_fat.techstore.api.dto;

import java.math.BigDecimal;

public record ProductDTO(
        String name,
        String description,
        BigDecimal price,
        Long categoryId
) {}