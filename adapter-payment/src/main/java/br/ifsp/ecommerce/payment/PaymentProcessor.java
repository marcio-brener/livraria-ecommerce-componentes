package br.ifsp.ecommerce.payment;

import br.ifsp.ecommerce.domain.PaymentMethod;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * RN04: O pagamento pode ser realizado por meio de cartão de crédito ou Pix.
 * - Cartão de crédito: parcelado em até 3 vezes sem juros, ou à vista com 3% de desconto
 * - PIX: à vista com 8% de desconto
 */
public class PaymentProcessor {

    public static class PaymentCalculation {
        public BigDecimal originalAmount;
        public BigDecimal discountPercentage;
        public BigDecimal discountAmount;
        public BigDecimal finalAmount;
        public int installments;

        public PaymentCalculation(BigDecimal original, BigDecimal discount, BigDecimal final_amount, int inst) {
            this.originalAmount = original;
            this.discountPercentage = discount;
            this.discountAmount = original.subtract(final_amount);
            this.finalAmount = final_amount;
            this.installments = inst;
        }

        @Override
        public String toString() {
            return String.format("Original: R$ %.2f | Desconto: %.1f%% (R$ %.2f) | Total: R$ %.2f | Parcelas: %d",
                    originalAmount, discountPercentage, discountAmount, finalAmount, installments);
        }
    }

    public static PaymentCalculation calculatePayment(BigDecimal amount, PaymentMethod method, int installments) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor deve ser maior que zero");
        }

        if (method == null) {
            throw new IllegalArgumentException("Método de pagamento não pode ser nulo");
        }

        // PIX: sempre à vista com 8% de desconto
        if (method == PaymentMethod.PIX) {
            BigDecimal discountPercent = new BigDecimal("0.08");
            BigDecimal discount = amount.multiply(discountPercent).setScale(2, RoundingMode.HALF_UP);
            BigDecimal finalAmount = amount.subtract(discount).setScale(2, RoundingMode.HALF_UP);
            return new PaymentCalculation(amount, discountPercent.multiply(new BigDecimal(100)), finalAmount, 1);
        }

        // Cartão de crédito
        if (method == PaymentMethod.CARTAO_CREDITO) {
            // Validar parcelas (1 a 3)
            if (installments < 1 || installments > 3) {
                throw new IllegalArgumentException("Número de parcelas deve estar entre 1 e 3");
            }

            // À vista (1x): 3% de desconto
            if (installments == 1) {
                BigDecimal discountPercent = new BigDecimal("0.03");
                BigDecimal discount = amount.multiply(discountPercent).setScale(2, RoundingMode.HALF_UP);
                BigDecimal finalAmount = amount.subtract(discount).setScale(2, RoundingMode.HALF_UP);
                return new PaymentCalculation(amount, discountPercent.multiply(new BigDecimal(100)), finalAmount, 1);
            }

            // Parcelado (2x ou 3x): sem desconto, sem juros
            return new PaymentCalculation(amount, BigDecimal.ZERO, amount, installments);
        }

        throw new IllegalArgumentException("Método de pagamento não suportado: " + method);
    }
}
