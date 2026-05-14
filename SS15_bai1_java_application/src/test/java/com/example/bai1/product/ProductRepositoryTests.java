package com.example.bai1.product;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class ProductRepositoryTests {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void filterByCategoryMaxPriceInclusiveAndAvailableStock() {
        productRepository.saveAll(List.of(
                new Product("phone-under-limit", "PHONE", 9_000_000.0, 0),
                new Product("phone-at-limit", "PHONE", 10_000_000.0, 5),
                new Product("phone-over-limit", "PHONE", 10_000_001.0, 3),
                new Product("laptop-at-limit", "LAPTOP", 10_000_000.0, 8)
        ));

        List<Product> result = productRepository.findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
                "PHONE",
                10_000_000.0,
                0
        );

        assertThat(result)
                .extracting(Product::getName)
                .containsExactly("phone-at-limit");
    }
}
