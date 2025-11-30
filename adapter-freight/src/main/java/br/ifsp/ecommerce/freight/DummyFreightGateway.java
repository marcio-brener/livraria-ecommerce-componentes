package br.ifsp.ecommerce.freight;

public class DummyFreightGateway implements FreightGateway {
    @Override
    public double calculate(String postalCode, double weight) { return 10.0; }
}
