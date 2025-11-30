package br.ifsp.ecommerce.payment;

import br.ifsp.ecommerce.domain.PaymentMethod;

public class PaymentInfo {
    private PaymentMethod method;
    private int installments; // 1 a 3 vezes para cartão
    private String pixKey; // para PIX

    public PaymentInfo() {}

    public PaymentInfo(PaymentMethod method, int installments) {
        this.method = method;
        this.installments = installments;
    }

    public PaymentInfo(PaymentMethod method, String pixKey) {
        this.method = method;
        this.pixKey = pixKey;
        this.installments = 1;
    }

    public PaymentMethod getMethod() { return method; }
    public void setMethod(PaymentMethod method) { this.method = method; }

    public int getInstallments() { return installments; }
    public void setInstallments(int installments) { this.installments = installments; }

    public String getPixKey() { return pixKey; }
    public void setPixKey(String pixKey) { this.pixKey = pixKey; }

    @Override
    public String toString() {
        if (method == PaymentMethod.PIX) {
            return "PIX (" + pixKey + ")";
        }
        return "Cartão de Crédito (" + installments + "x)";
    }
}
