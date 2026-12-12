public class ElsomPayment extends  Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Оплата Элсомом: " + amount);
    }
}