package com.danieldpalma.login.api.dto;

import java.math.BigDecimal;

public record CreateProductRequest(
        String name,
        BigDecimal price,
        Integer stock
) { }
