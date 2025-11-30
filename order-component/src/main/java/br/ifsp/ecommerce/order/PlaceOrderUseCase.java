package br.ifsp.ecommerce.order;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import br.ifsp.ecommerce.cart.CartItem;
import br.ifsp.ecommerce.cart.SimpleCartService;
import br.ifsp.ecommerce.domain.Book;
import br.ifsp.ecommerce.domain.Customer;
import br.ifsp.ecommerce.domain.Order;
import br.ifsp.ecommerce.domain.OrderItem;
import br.ifsp.ecommerce.domain.OrderStatus;
import br.ifsp.ecommerce.domain.PaymentInfo;
import br.ifsp.ecommerce.domain.PaymentMethod;
import br.ifsp.ecommerce.freight.FreightGateway;
import br.ifsp.ecommerce.inventory.InventoryService;
import br.ifsp.ecommerce.payment.PaymentProcessor;

/**
 * CSU02 - Efetuar Pedido
 * Orquestra o fluxo completo do pedido:
 * 1. Validar carrinho (mínimo 1 item)
 * 2. Validar/Registrar cliente
 * 3. Calcular frete
 * 4. Efetuar pagamento
 * 5. Atualizar estoque
 * 6. Limpar carrinho
 */
public class PlaceOrderUseCase {
    
    private final SimpleCartService cartService;
    private final InventoryService inventoryService;
    private final FreightGateway freightGateway;
    private final Map<Long, Book> bookRepository; // simulado
    
    private Order currentOrder;
    
    public PlaceOrderUseCase(SimpleCartService cartService, 
                            InventoryService inventoryService,
                            FreightGateway freightGateway,
                            Map<Long, Book> bookRepository) {
        this.cartService = cartService;
        this.inventoryService = inventoryService;
        this.freightGateway = freightGateway;
        this.bookRepository = bookRepository;
    }
    
    /**
     * Fluxo principal do CSU02
     */
    public Order placeOrder(Customer customer, 
                           PaymentInfo paymentInfo,
                           String deliveryZipCode) throws OrderException {
        
        currentOrder = new Order();
        currentOrder.setId(generateOrderId());
        currentOrder.setCreatedAt(LocalDateTime.now());
        currentOrder.setStatus(OrderStatus.EM_PROCESSAMENTO);
        currentOrder.setCustomer(customer);
        currentOrder.setPaymentInfo(paymentInfo);
        
        // Passo 1: Validar carrinho (CSU02 - Visualizar Carrinho)
        validateCart();
        
        // Passo 2: Criar items do pedido a partir do carrinho
        createOrderItems();
        
        // Passo 3: Calcular subtotal (com descontos dos formatos)
        calculateSubtotal();
        
        // Passo 4: Calcular frete (CSU02 - Calcular Frete)
        calculateFreight(deliveryZipCode);
        
        // Passo 5: Efetuar pagamento (CSU02 - Efetuar Pagamento)
        processPayment();
        
        // Passo 6: Atualizar estoque (CSU02 - Atualizar Estoque)
        updateInventory();
        
        // Passo 7: Finalizar pedido
        currentOrder.setStatus(OrderStatus.CONFIRMADO);
        
        // Passo 8: Limpar carrinho
        clearCart();
        
        return currentOrder;
    }
    
    private void validateCart() throws OrderException {
        if (cartService == null || currentOrder.getItems() == null || currentOrder.getItems().isEmpty()) {
            throw new OrderException("Carrinho vazio. Adicione pelo menos um item.");
        }
    }
    
    private void createOrderItems() throws OrderException {
        List<OrderItem> orderItems = new ArrayList<>();
        List<CartItem> cartItems = cartService.getItems(); // TODO: obter do cartService
        
        for (CartItem cartItem : cartItems) {
            Long bookId = Long.parseLong(cartItem.getBookId());
            Book book = bookRepository.get(bookId);
            
            if (book == null) {
                throw new OrderException("Livro não encontrado: " + bookId);
            }
            
            if (book.getStock() < cartItem.getQuantity()) {
                throw new OrderException("Estoque insuficiente para: " + book.getTitle());
            }
            
            OrderItem item = new OrderItem(
                bookId,
                book.getTitle(),
                cartItem.getQuantity(),
                book.getFinalPrice()
            );
            orderItems.add(item);
        }
        
        currentOrder.setItems(orderItems);
    }
    
    private void calculateSubtotal() {
        BigDecimal subtotal = BigDecimal.ZERO;
        
        for (OrderItem item : currentOrder.getItems()) {
            BigDecimal itemTotal = item.getTotal();
            subtotal = subtotal.add(itemTotal);
        }
        
        currentOrder.setSubtotal(subtotal);
    }
    
    private void calculateFreight(String zipCode) throws OrderException {
        if (zipCode == null || zipCode.isBlank()) {
            throw new OrderException("CEP de entrega é obrigatório");
        }
        
        // Calcular peso total (aproximado: 500g por livro)
        double totalWeight = currentOrder.getItems().size() * 0.5; // kg
        
        double freight = freightGateway.calculate(zipCode, totalWeight);
        currentOrder.setFreight(BigDecimal.valueOf(freight).setScale(2, RoundingMode.HALF_UP));
        
        // Armazenar CEP nos dados de entrega
        currentOrder.setDeliveryZipCode(zipCode);
    }
    
    private void processPayment() throws OrderException {
        BigDecimal total = currentOrder.getSubtotal()
            .add(currentOrder.getFreight())
            .setScale(2, RoundingMode.HALF_UP);
        
        PaymentMethod paymentMethod = currentOrder.getPaymentInfo().getMethod();
        int installments = currentOrder.getPaymentInfo().getInstallments();
        
        try {
            PaymentProcessor.PaymentCalculation calc = 
                PaymentProcessor.calculatePayment(total, paymentMethod, installments);
            
            // Aplicar desconto
            currentOrder.setDiscount(calc.discountAmount);
            currentOrder.setTotal(calc.finalAmount);
            
            // TODO: Integrar com PaymentGateway real para autorizar pagamento
            // Por enquanto, assumimos que pagamento foi bem-sucedido
            currentOrder.setStatus(OrderStatus.PAGAMENTO_PENDENTE);
            
        } catch (Exception e) {
            throw new OrderException("Erro ao processar pagamento: " + e.getMessage());
        }
    }
    
    private void updateInventory() throws OrderException {
        for (OrderItem item : currentOrder.getItems()) {
            Book book = bookRepository.get(item.getBookId());
            if (book == null) {
                throw new OrderException("Livro não encontrado ao atualizar estoque: " + item.getBookId());
            }
            
            // RN03: Atualizar estoque e notificar se necessário
            try {
                inventoryService.updateStock(book, item.getQuantity());
            } catch (Exception e) {
                throw new OrderException("Erro ao atualizar estoque: " + e.getMessage());
            }
        }
    }
    
    private void clearCart() {
        // TODO: Implementar limpeza do carrinho no cartService
        // cartService.clear();
    }
    
    private Long generateOrderId() {
        return System.currentTimeMillis();
    }
    
    public static class OrderException extends Exception {
        public OrderException(String message) {
            super(message);
        }
        
        public OrderException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}
