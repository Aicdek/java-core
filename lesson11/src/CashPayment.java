public class CashPayment extends  Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Оплата наличными: " + amount);
    }
}