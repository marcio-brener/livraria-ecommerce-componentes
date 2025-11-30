package br.ifsp.ecommerce.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Book {

    private final Long id;
    private final String title;
    private final String author;
    private final String publisher;
    private final String category;
    private final BookFormat format;
    private final BookStatus status;
    private int stock;
    private final BigDecimal basePrice;
    private final int pages;
    private final int year;

    public Book(Long id, String title, String author, String publisher,
                String category, BookFormat format, BookStatus status,
                int stock, int pages, int year, BigDecimal basePrice) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.category = category;
        this.format = format;
        this.status = status;
        this.stock = stock;
        this.pages = pages;
        this.year = year;
        this.basePrice = basePrice;
    }

    public Long getId() { return id; }
    public int getPages() { return pages; }
    public int getYear() { return year; }
    public String getTitle(){ return title; }
    public String getAuthor(){ return author; }
    public String getPublisher(){ return publisher; }
    public String getCategory(){ return category; }
    public int getStock(){ return stock; }
    public BookFormat getFormat(){ return format; }
    public BookStatus getStatus(){ return status; }

    public void setStock(int s){ this.stock = s; }

    public BigDecimal getFinalPrice() {
        BigDecimal discount = BigDecimal.ZERO;
        if(format == BookFormat.BROCHURA) discount = BigDecimal.valueOf(0.05);
        if(format == BookFormat.DIGITAL) discount = BigDecimal.valueOf(0.10);
        return basePrice.multiply(BigDecimal.ONE.subtract(discount))
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString(){
        return id + " - " + title + " (" + format + ") - R$ " + getFinalPrice();
    }
}
