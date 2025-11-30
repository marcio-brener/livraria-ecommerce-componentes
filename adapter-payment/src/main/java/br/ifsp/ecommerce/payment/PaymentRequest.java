package br.ifsp.ecommerce.payment;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Representa uma solicitação de pagamento simples.
 * Contém dados básicos do pedido e do cartão.
 */
public class PaymentRequest {

	private String orderId;
	private BigDecimal amount;
	private String currency;

	private String cardNumber;
	private String cardHolder;
	private String expiryMonth; // MM
	private String expiryYear;  // YYYY
	private String cvv;

	public PaymentRequest() {
	}

	public PaymentRequest(String orderId, BigDecimal amount, String currency,
						  String cardNumber, String cardHolder,
						  String expiryMonth, String expiryYear, String cvv) {
		this.orderId = orderId;
		this.amount = amount;
		this.currency = currency;
		this.cardNumber = cardNumber;
		this.cardHolder = cardHolder;
		this.expiryMonth = expiryMonth;
		this.expiryYear = expiryYear;
		this.cvv = cvv;
	}

	// Getters and setters
	public String getOrderId() { return orderId; }
	public void setOrderId(String orderId) { this.orderId = orderId; }

	public BigDecimal getAmount() { return amount; }
	public void setAmount(BigDecimal amount) { this.amount = amount; }

	public String getCurrency() { return currency; }
	public void setCurrency(String currency) { this.currency = currency; }

	public String getCardNumber() { return cardNumber; }
	public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }

	public String getCardHolder() { return cardHolder; }
	public void setCardHolder(String cardHolder) { this.cardHolder = cardHolder; }

	public String getExpiryMonth() { return expiryMonth; }
	public void setExpiryMonth(String expiryMonth) { this.expiryMonth = expiryMonth; }

	public String getExpiryYear() { return expiryYear; }
	public void setExpiryYear(String expiryYear) { this.expiryYear = expiryYear; }

	public String getCvv() { return cvv; }
	public void setCvv(String cvv) { this.cvv = cvv; }

	/**
	 * Validação simples: verifica se campos essenciais não são nulos e o valor é positivo.
	 */
	public boolean isValid() {
    return amount != null && amount.compareTo(BigDecimal.ZERO) > 0
        && currency != null && !currency.isBlank()
        && cardNumber != null && !cardNumber.isBlank()
        && cvv != null && !cvv.isBlank()
        && expiryMonth != null && !expiryMonth.isBlank()
        && expiryYear != null && !expiryYear.isBlank();
}


	/**
	 * Efetua o pagamento usando o gateway fornecido.
	 * Retorna true em caso de sucesso, false caso contrário.
	 */
	public boolean efetuarPagamento(PaymentGateway gateway) {
		Objects.requireNonNull(gateway, "PaymentGateway não pode ser nulo");
		if (!isValid()) throw new IllegalStateException("PaymentRequest inválido");
		return gateway.process(this);
	}

	@Override
	public String toString() {
		String maskedCard = cardNumber == null ? "" : maskCard(cardNumber);
		return "PaymentRequest{" +
				"orderId='" + orderId + '\'' +
				", amount=" + amount +
				", currency='" + currency + '\'' +
				", card='" + maskedCard + '\'' +
				'}';
	}

	private String maskCard(String card) {
		int len = card.length();
		if (len <= 4) return card;
		String last4 = card.substring(len - 4);
		return "**** **** **** " + last4;
	}
}
