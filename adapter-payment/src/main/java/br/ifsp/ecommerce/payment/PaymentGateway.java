package br.ifsp.ecommerce.payment;

public interface PaymentGateway {
    boolean process(PaymentRequest request);
}
