package com.pao.laboratory07.exercise1;

import com.pao.laboratory07.exercise1.exceptions.CannotCancelFinalOrderException;
import com.pao.laboratory07.exercise1.exceptions.CannotRevertInitialOrderStateException;
import com.pao.laboratory07.exercise1.exceptions.OrderIsAlreadyFinalException;

import java.util.Stack;

public class Order {
    private final Stack<OrderState> history;

    public Order(OrderState initialState) {
        history = new Stack<>();
        history.push(initialState);
    }

    public OrderState getCurrentState() {
        return history.peek();
    }

    public void nextState() throws OrderIsAlreadyFinalException {
        OrderState current = getCurrentState();
        if (current.isFinal()) {
            throw new OrderIsAlreadyFinalException();
        }

        OrderState nextState = current;
        switch (current) {
            case PLACED -> nextState = OrderState.PROCESSED;
            case PROCESSED -> nextState = OrderState.SHIPPED;
            case SHIPPED -> nextState = OrderState.DELIVERED;
        }

        history.push(nextState);
        System.out.println("Order state updated to: " + nextState);
    }

    public void cancel() throws CannotCancelFinalOrderException {
        OrderState current = getCurrentState();
        if (current.isFinal()) {
            throw new CannotCancelFinalOrderException();
        }

        history.push(OrderState.CANCELED);
        System.out.println("Order has been canceled.");
    }

    public void undoState() throws CannotRevertInitialOrderStateException {
        if (history.size() <= 1) {
            throw new CannotRevertInitialOrderStateException();
        }

        history.pop();
        System.out.println("Order state reverted to: " + getCurrentState());
    }
}