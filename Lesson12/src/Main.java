public class Main {
    public static void main(String[] args) {

        CardReport card = new CardReport();
        DepositReport deposit = new DepositReport();
        CreditReport credit = new CreditReport();

        card.processReport();
        deposit.processReport();
        credit.processReport();
    }
}