package test.prokject.inventoryminisystem.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import test.prokject.inventoryminisystem.common.Status;
import test.prokject.inventoryminisystem.domain.Product;
import test.prokject.inventoryminisystem.dto.ProductRequest;
import test.prokject.inventoryminisystem.dto.ProductResponse;
import test.prokject.inventoryminisystem.exception.ProductNotFoundException;
import test.prokject.inventoryminisystem.mapper.ProductMapper;
import test.prokject.inventoryminisystem.repository.ProductRepository;

import java.math.BigInteger;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    private static final BigInteger ZERO = BigInteger.ZERO;
    private static final BigInteger LOW_STOCK_LIMIT = BigInteger.valueOf(5);

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        Page<Product> productPage = productRepository.findAll(pageable);

        List<ProductResponse> products = productPage.getContent()
                .stream()
                .map(productMapper::toResponse)
                .toList();

        return new PageImpl<>(
                products,
                pageable,
                productPage.getTotalElements()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long id) {
        Product product = getProductOrThrow(id);
        return productMapper.toResponse(product);
    }

    @Override
    public ProductResponse createProduct(ProductRequest request) {
        Product product = productMapper.toEntity(request);
        product.setStatus(calculateStatus(product.getQuantity()));
        Product savedProduct = productRepository.save(product);

        return productMapper.toResponse(savedProduct);
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = getProductOrThrow(id);
        productMapper.updateEntityFromRequest(request, product);
        product.setStatus(calculateStatus(product.getQuantity()));
        Product updatedProduct = productRepository.save(product);

        return productMapper.toResponse(updatedProduct);
    }

    @Override
    public ProductResponse changeProductQuantity(Long id, BigInteger quantity) {
        validateQuantity(quantity);
        Product product = getProductOrThrow(id);
        product.setQuantity(quantity);
        product.setStatus(calculateStatus(quantity));
        Product updatedProduct = productRepository.save(product);

        return productMapper.toResponse(updatedProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = getProductOrThrow(id);
        productRepository.delete(product);
    }

    @Override
    public Status calculateStatus(BigInteger quantity) {
        validateQuantity(quantity);

        if (quantity.equals(ZERO)) {
            return Status.OUT_OF_STOCK;
        }

        if (quantity.compareTo(LOW_STOCK_LIMIT) <= 0) {
            return Status.LOW_STOCK;
        }

        return Status.IN_STOCK;
    }

    private Product getProductOrThrow(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id, id));
    }

    private void validateQuantity(BigInteger quantity) {
        if (quantity == null) {
            throw new IllegalArgumentException("Quantity is required");
        }

        if (quantity.compareTo(ZERO) < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
    }
}