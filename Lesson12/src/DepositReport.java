public class DepositReport extends AbstractReport {

    @Override
    public void generate() {
        System.out.println("Создание отчёта по депозитам в Excel");
    }

    @Override
    public void check() {
        System.out.println("Проверка отчёта по депозитам прошла успешно");
    }

    @Override
    public void print() {
        System.out.println("Печать отчёта по депозитам выполнена");
    }
}