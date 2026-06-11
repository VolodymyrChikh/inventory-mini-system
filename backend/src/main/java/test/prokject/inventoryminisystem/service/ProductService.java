package test.prokject.inventoryminisystem.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import test.prokject.inventoryminisystem.common.Status;
import test.prokject.inventoryminisystem.dto.ProductRequest;
import test.prokject.inventoryminisystem.dto.ProductResponse;

import java.math.BigInteger;

public interface ProductService {

    Page<ProductResponse> getAllProducts(Pageable pageable);

    ProductResponse getProductById(Long id);

    ProductResponse createProduct(ProductRequest request);

    ProductResponse updateProduct(Long id, ProductRequest request);

    ProductResponse changeProductQuantity(Long id, BigInteger quantity);

    void deleteProduct(Long id);

    Status calculateStatus(BigInteger quantity);
}