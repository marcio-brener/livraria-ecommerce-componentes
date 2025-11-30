package br.ifsp.ecommerce.inventory;

import br.ifsp.ecommerce.domain.Book;

public interface InventoryService {
    boolean isAvailable(String bookId, int quantity);
    
    /**
     * Atualiza o estoque de um livro quando pedido é processado (RN03)
     * Se estoque atingir o mínimo de 2 exemplares, notifica funcionário
     */
    void updateStock(Book book, int quantity);
}
