package br.ifsp.ecommerce.inventory;

import br.ifsp.ecommerce.domain.Book;

public class SimpleInventoryService implements InventoryService {
    
    private InventoryNotifier notifier;
    
    public SimpleInventoryService() {}
    
    public SimpleInventoryService(InventoryNotifier notifier) {
        this.notifier = notifier;
    }
    
    @Override
    public boolean isAvailable(String bookId, int quantity) { 
        return true; 
    }
    
    @Override
    public void updateStock(Book book, int quantity) {
        if (book == null || quantity <= 0) {
            throw new IllegalArgumentException("Livro e quantidade inválidos");
        }
        
        int newStock = book.getStock() - quantity;
        book.setStock(newStock);
        
        // RN03: Se estoque atingir o mínimo de 2, notificar funcionário
        if (newStock <= 2 && newStock > 0 && notifier != null) {
            notifier.notifyLowStock(book.getId().toString());
        }
    }
    
    public void setNotifier(InventoryNotifier notifier) {
        this.notifier = notifier;
    }
}

