package br.ifsp.ecommerce.inventory;

public interface InventoryNotifier {
    /**
     * Notifica um funcionário sobre estoque baixo (RN03: mínimo 2 exemplares)
     */
    void notifyLowStock(String bookId);
}
