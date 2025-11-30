package br.ifsp.ecommerce.payment;

public class DummyPaymentGateway implements PaymentGateway {
    @Override
    public boolean process(PaymentRequest request) { return true; }
}
