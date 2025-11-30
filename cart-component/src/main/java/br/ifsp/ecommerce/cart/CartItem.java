package br.ifsp.ecommerce.cart;

public class CartItem {
    private String bookId;
    private int quantity;
    private String title;
    private java.math.BigDecimal price;

    public CartItem() {}

    public CartItem(String bookId, int quantity, String title, java.math.BigDecimal price) {
        this.bookId = bookId;
        this.quantity = quantity;
        this.title = title;
        this.price = price;
    }

    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public java.math.BigDecimal getPrice() { return price; }
    public void setPrice(java.math.BigDecimal price) { this.price = price; }

    public java.math.BigDecimal getTotal() {
        return price.multiply(java.math.BigDecimal.valueOf(quantity));
    }

    @Override
    public String toString() {
        return title + " (QTD: " + quantity + ") - R$ " + getTotal();
    }
}

