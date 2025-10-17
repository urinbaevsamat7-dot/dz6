// Интерфейс стратегии
interface IPaymentStrategy {
    void pay(double amount);
}

// Конкретные стратегии оплаты
class CreditCardPayment implements IPaymentStrategy {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Оплата " + amount + "₸ через банковскую карту: " + cardNumber);
    }
}

class PayPalPayment implements IPaymentStrategy {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Оплата " + amount + "₸ через PayPal аккаунт: " + email);
    }
}

class CryptoPayment implements IPaymentStrategy {
    private String walletAddress;

    public CryptoPayment(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Оплата " + amount + "₸ с криптокошелька: " + walletAddress);
    }
}

// Контекст, использующий стратегию
class PaymentContext {
    private IPaymentStrategy paymentStrategy;

    public void setPaymentStrategy(IPaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void executePayment(double amount) {
        if (paymentStrategy == null) {
            System.out.println("Стратегия оплаты не выбрана!");
        } else {
            paymentStrategy.pay(amount);
        }
    }
}

// Клиентский код
public class Main {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();

        // Оплата картой
        context.setPaymentStrategy(new CreditCardPayment("1234-5678-9012-3456"));
        context.executePayment(5000);

        // Оплата через PayPal
        context.setPaymentStrategy(new PayPalPayment("user@example.com"));
        context.executePayment(10000);

        // Оплата криптовалютой
        context.setPaymentStrategy(new CryptoPayment("0xABC123DEF456"));
        context.executePayment(15000);
    }
}
