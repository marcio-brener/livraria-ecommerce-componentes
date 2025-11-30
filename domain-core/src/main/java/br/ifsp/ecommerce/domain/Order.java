package br.ifsp.ecommerce.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Order {

    private Long id;
    private Customer customer;
    private List<OrderItem> items;
    private String deliveryAddress;
    private String deliveryCity;
    private String deliveryState;
    private String deliveryZipCode;
    private BigDecimal subtotal;
    private BigDecimal freight;
    private BigDecimal discount;
    private BigDecimal total;
    private OrderStatus status;
    private LocalDateTime createdAt;
    private PaymentInfo paymentInfo;

    public Order() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }

    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String address) { this.deliveryAddress = address; }

    public String getDeliveryCity() { return deliveryCity; }
    public void setDeliveryCity(String city) { this.deliveryCity = city; }

    public String getDeliveryState() { return deliveryState; }
    public void setDeliveryState(String state) { this.deliveryState = state; }

    public String getDeliveryZipCode() { return deliveryZipCode; }
    public void setDeliveryZipCode(String zipCode) { this.deliveryZipCode = zipCode; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal s) { this.subtotal = s; }

    public BigDecimal getFreight() { return freight; }
    public void setFreight(BigDecimal f) { this.freight = f; }

    public BigDecimal getDiscount() { return discount; }
    public void setDiscount(BigDecimal d) { this.discount = d; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal t) { this.total = t; }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime t) { this.createdAt = t; }

    public PaymentInfo getPaymentInfo() { return paymentInfo; }
    public void setPaymentInfo(PaymentInfo info) { this.paymentInfo = info; }

    @Override
    public String toString(){
        return "Pedido #" + id + " | Total: R$ " + total + " | " + status;
    }
}
