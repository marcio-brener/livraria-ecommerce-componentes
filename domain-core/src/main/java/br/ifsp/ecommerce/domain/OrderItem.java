package br.ifsp.ecommerce.domain;

import java.math.BigDecimal;

public class OrderItem {

    private final Long bookId;
    private final String title;
    private final int qty;
    private final BigDecimal unitPrice;

    public OrderItem(Long bookId, String title, int qty, BigDecimal unitPrice) {
        this.bookId = bookId;
        this.title = title;
        this.qty = qty;
        this.unitPrice = unitPrice;
    }

    public BigDecimal getTotal() {
        return unitPrice.multiply(java.math.BigDecimal.valueOf(qty));
    }

    public Long getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return qty;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
}
