package com.shivam.ordersystem.exception;

import com.shivam.ordersystem.entity.OrderStatus;

public class InvalidOrderStatusException extends RuntimeException{

    public InvalidOrderStatusException(OrderStatus curr,OrderStatus next){
        super("Order Status can not changed from "+curr.name() +" to "+next.name());
    }
}
