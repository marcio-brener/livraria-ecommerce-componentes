package br.ifsp.ecommerce.payment;

import java.math.BigDecimal;

public class PaymentResponse {
    private boolean success;
    private String transactionId;
    private BigDecimal amountPaid;
    private BigDecimal discount;
    private String message;

    public PaymentResponse() {}

    public PaymentResponse(boolean success, String transactionId, BigDecimal amountPaid, BigDecimal discount, String message) {
        this.success = success;
        this.transactionId = transactionId;
        this.amountPaid = amountPaid;
        this.discount = discount;
        this.message = message;
    }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public BigDecimal getAmountPaid() { return amountPaid; }
    public void setAmountPaid(BigDecimal amountPaid) { this.amountPaid = amountPaid; }

    public BigDecimal getDiscount() { return discount; }
    public void setDiscount(BigDecimal discount) { this.discount = discount; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    @Override
    public String toString() {
        return "PaymentResponse{" +
                "success=" + success +
                ", transactionId='" + transactionId + '\'' +
                ", amountPaid=" + amountPaid +
                ", discount=" + discount +
                ", message='" + message + '\'' +
                '}';
    }
}
