package com.example.backend;

import java.math.BigDecimal;

public record TransferenciaDTO(Long fromId, Long toId, BigDecimal amount) {
}