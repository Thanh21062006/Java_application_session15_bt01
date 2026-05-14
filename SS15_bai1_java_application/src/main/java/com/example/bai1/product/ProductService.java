package com.example.bai1.product;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private static final int OUT_OF_STOCK_QUANTITY = 0;

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> filterAvailableProducts(String category, Double maxPrice) {
        return productRepository.findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
                category,
                maxPrice,
                OUT_OF_STOCK_QUANTITY
        );
    }
}
