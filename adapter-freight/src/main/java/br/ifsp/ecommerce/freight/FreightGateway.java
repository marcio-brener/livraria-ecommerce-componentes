package br.ifsp.ecommerce.freight;

public interface FreightGateway {
    double calculate(String postalCode, double weight);
}
