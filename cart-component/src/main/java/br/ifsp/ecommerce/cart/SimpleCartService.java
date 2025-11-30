package br.ifsp.ecommerce.cart;

import java.util.ArrayList;
import java.util.List;

public class SimpleCartService {
    private final List<CartItem> items = new ArrayList<>();

    public void add(CartItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo");
        }
        items.add(item);
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items);
    }

    public void remove(String bookId) {
        items.removeIf(item -> item.getBookId().equals(bookId));
    }

    public void clear() {
        items.clear();
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Carrinho vazio");
            return;
        }
        System.out.println("\n=== Carrinho de Compras ===");
        java.math.BigDecimal total = java.math.BigDecimal.ZERO;
        for (CartItem item : items) {
            System.out.println("  - " + item);
            total = total.add(item.getTotal());
        }
        System.out.println("Total: R$ " + total);
        System.out.println("============================\n");
    }
}

