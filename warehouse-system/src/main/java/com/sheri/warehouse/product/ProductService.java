package com.sheri.warehouse.product;

import java.util.ArrayList;
import java.util.List;
import java.util.function.ToDoubleFunction;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product createProduct(Product product) {
        product.setId(null);
        return productRepository.save(product);
    }

    public List<Product> getSortedProducts(String by) {
        if (by == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sort by 'price' or 'stock'");
        }

        List<Product> products = getAllProducts();
        switch (by.toLowerCase()) {
            case "price":
                return sortByPrice(products);
            case "stock":
                return sortByStock(products);
            default:
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sort by 'price' or 'stock'");
        }
    }

    public List<Product> sortByPrice(List<Product> products) {
        return insertionSort(products, Product::getPrice);
    }

    public List<Product> sortByStock(List<Product> products) {
        return insertionSort(products, Product::getStock);
    }

    // Ascending insertion sort, written by hand (no Collections.sort / Stream.sorted).
    private List<Product> insertionSort(List<Product> input, ToDoubleFunction<Product> key) {
        List<Product> products = new ArrayList<>(input);

        for (int i = 1; i < products.size(); i++) {
            Product current = products.get(i);
            int j = i;

            while (j > 0 && key.applyAsDouble(products.get(j - 1)) > key.applyAsDouble(current)) {
                products.set(j, products.get(j - 1));
                j--;
            }

            products.set(j, current);
        }

        return products;
    }
}
