package com.sheri.warehouse.product;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import org.springframework.web.server.ResponseStatusException;

class ProductServiceTest {
    private ProductRepository productRepository;
    private ProductService productService;

    @BeforeEach
    void setUp() {
        productRepository = mock(ProductRepository.class);
        productService = new ProductService(productRepository);

        when(productRepository.findAll()).thenReturn(List.of(
                new Product("Hammer", 12.99, 40),
                new Product("Nails", 3.50, 500),
                new Product("Saw", 25.00, 8)));
    }

    @Test
    void sortsProductsByPriceLowestFirst() {
        List<Product> sorted = productService.getSortedProducts("price");

        assertEquals(List.of("Nails", "Hammer", "Saw"), sorted.stream().map(Product::getName).toList());
    }

    @Test
    void sortsProductsByStockLowestFirst() {
        List<Product> sorted = productService.getSortedProducts("stock");

        assertEquals(List.of("Saw", "Hammer", "Nails"), sorted.stream().map(Product::getName).toList());
    }

    @Test
    void rejectsUnknownSortField() {
        assertThrows(ResponseStatusException.class, () -> productService.getSortedProducts("colour"));
    }
}
