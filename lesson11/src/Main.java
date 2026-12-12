import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== способы оплаты ===");

        List<Payment> payments = List.of(
                new CardPayment(),
                new CashPayment(),
                new ElsomPayment()
        );

        for (Payment payment : payments) {
            payment.pay(1000);
        }
    }
}