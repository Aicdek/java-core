public class BankAccount {

    String owner;
    double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Счёт пополнен на: " + amount);
        } else {
            System.out.println("Неверная сумма!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Снято со счёта: " + amount);
        } else {
            System.out.println("Недостаточно средств или неверная сумма!");
        }
    }

    public double getBalance() {
        return balance;
    }
}