package com.sheri.warehouse.orders;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.sheri.warehouse.customer.Customer;
import com.sheri.warehouse.customer.CustomerRepository;
import com.sheri.warehouse.datastructure.OrderBST;
import com.sheri.warehouse.product.Product;
import com.sheri.warehouse.product.ProductRepository;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderBST priorityTree = new OrderBST();

    public OrderService(OrderRepository orderRepository,
            CustomerRepository customerRepository,
            ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // The tree lives in memory, so refill it from the database when the app starts.
    @EventListener(ApplicationReadyEvent.class)
    public void loadPriorityTree() {
        priorityTree.clear();
        for (Order order : orderRepository.findAll()) {
            priorityTree.insert(order);
        }
    }

    public List<Order> getOrdersByPriority() {
        return priorityTree.inorder();
    }

    public Optional<Order> getHighestPriorityOrder() {
        return Optional.ofNullable(priorityTree.findHighest());
    }

    public Optional<Order> getLowestPriorityOrder() {
        return Optional.ofNullable(priorityTree.findLowest());
    }

    @Transactional
    public Order createOrder(CreateOrderRequest request) {
        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer " + request.customerId() + " not found"));

        Order order = new Order();
        order.setCustomer(customer);
        order.setPriorityLevel(request.priorityLevel());
        order.setOrderDate(request.orderDate() != null ? request.orderDate() : LocalDate.now());

        for (CreateOrderRequest.ItemRequest itemRequest : request.items()) {
            Product product = productRepository.findById(itemRequest.productId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Product " + itemRequest.productId() + " not found"));

            if (product.getStock() < itemRequest.quantity()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Not enough stock for " + product.getName());
            }

            product.setStock(product.getStock() - itemRequest.quantity());
            order.addItem(new OrderItem(product, itemRequest.quantity()));
        }

        Order savedOrder = orderRepository.save(order);
        priorityTree.insert(savedOrder);
        return savedOrder;
    }
}
