public class CreditReport extends AbstractReport {

    @Override
    public void generate() {
        System.out.println("Создание отчёта по кредитам в Word");
    }

    @Override
    public void check() {
        System.out.println("Проверка отчёта по кредитам прошла успешно");
    }

    @Override
    public void print() {
        System.out.println("Печать отчёта по кредитам выполнена");
    }
}