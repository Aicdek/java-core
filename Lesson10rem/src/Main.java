public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        System.out.println("=== Машина ===");
        Car car = new Car("Toyota", "Camry", 2020, "Black", (double)60.0F, (double)15000.0F);
        car.drive((double)120.0F);
        car.info();
        System.out.println("\n=== Аккаунт в банке ===");
        BankAccount account = new BankAccount("айбек", (double)10000.0F);
        System.out.println("Начальный баланс: " + account.getBalance());
        account.deposit((double)5000.0F);
        account.withdraw((double)3000.0F);
        System.out.println("Текущий баланс: " + account.getBalance());
    }
}