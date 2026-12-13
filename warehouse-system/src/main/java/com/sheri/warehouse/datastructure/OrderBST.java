package com.sheri.warehouse.datastructure;

import java.util.ArrayList;
import java.util.List;

import com.sheri.warehouse.orders.Order;

public class OrderBST {
    private OrderNode root;

    public void insert(Order order) {
        root = insertRecursive(root, order);
    }

    private OrderNode insertRecursive(OrderNode current, Order order) {
        if (current == null) {
            return new OrderNode(order);
        }

        // Lower priority goes left. Higher or equal (duplicates) goes right.
        if (order.getPriorityLevel() < current.data.getPriorityLevel()) {
            current.left = insertRecursive(current.left, order);
        } else {
            current.right = insertRecursive(current.right, order);
        }

        return current;
    }

    public List<Order> inorder() {
        List<Order> result = new ArrayList<>();
        inorderRecursive(root, result);
        return result;
    }

    private void inorderRecursive(OrderNode node, List<Order> result) {
        if (node == null) {
            return;
        }

        inorderRecursive(node.left, result);
        result.add(node.data);
        inorderRecursive(node.right, result);
    }

    public Order findHighest() {
        if (root == null) {
            return null;
        }

        OrderNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    public Order findLowest() {
        if (root == null) {
            return null;
        }

        OrderNode current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    public void clear() {
        root = null;
    }
}
