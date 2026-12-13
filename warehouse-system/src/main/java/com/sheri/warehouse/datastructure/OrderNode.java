package com.sheri.warehouse.datastructure;

import com.sheri.warehouse.orders.Order;

public class OrderNode {
    Order data;
    OrderNode left;
    OrderNode right;

    public OrderNode(Order data) {
        this.data = data;
    }
}
