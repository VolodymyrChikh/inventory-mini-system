package test.prokject.inventoryminisystem.dto;

import java.math.BigInteger;

public record ProductResponse(
        Long id,
        String name,
        String description,
        BigInteger quantity,
        Integer price,
        String status,
        String createdAt,
        String updatedAt
) {
}
