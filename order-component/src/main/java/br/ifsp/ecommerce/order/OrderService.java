package br.ifsp.ecommerce.order;

import br.ifsp.ecommerce.domain.Order;

public interface OrderService {
    void placeOrder(Order order);
}
