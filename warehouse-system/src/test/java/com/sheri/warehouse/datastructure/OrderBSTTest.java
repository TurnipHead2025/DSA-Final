package com.sheri.warehouse.datastructure;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.sheri.warehouse.orders.Order;

class OrderBSTTest {

    private Order orderWithPriority(int priority) {
        Order order = new Order();
        order.setPriorityLevel(priority);
        return order;
    }

    @Test
    void inorderReturnsPrioritiesSortedIncludingDuplicates() {
        OrderBST tree = new OrderBST();
        for (int priority : new int[] { 5, 2, 8, 5, 1, 10 }) {
            tree.insert(orderWithPriority(priority));
        }

        List<Integer> priorities = tree.inorder().stream().map(Order::getPriorityLevel).toList();

        assertEquals(List.of(1, 2, 5, 5, 8, 10), priorities);
    }

    @Test
    void findsHighestAndLowestPriority() {
        OrderBST tree = new OrderBST();
        for (int priority : new int[] { 5, 2, 8, 1, 10 }) {
            tree.insert(orderWithPriority(priority));
        }

        assertEquals(10, tree.findHighest().getPriorityLevel());
        assertEquals(1, tree.findLowest().getPriorityLevel());
    }

    @Test
    void emptyTreeHasNoOrders() {
        OrderBST tree = new OrderBST();

        assertTrue(tree.inorder().isEmpty());
        assertNull(tree.findHighest());
        assertNull(tree.findLowest());
    }
}
