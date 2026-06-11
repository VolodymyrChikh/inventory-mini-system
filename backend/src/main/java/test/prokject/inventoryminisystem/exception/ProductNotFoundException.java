package test.prokject.inventoryminisystem.exception;

import lombok.Getter;

@Getter
public class ProductNotFoundException extends RuntimeException {

    private final Long productId;

    public ProductNotFoundException(String message, Long productId) {
        super(message);
        this.productId = productId;
    }
}
