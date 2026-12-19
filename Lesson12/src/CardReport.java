public class CardReport extends AbstractReport {

    @Override
    public void generate() {
        System.out.println("Создание отчёта по картам в PDF");
    }

    @Override
    public void check() {
        System.out.println("Проверка отчёта по картам прошла успешно");
    }

    @Override
    public void print() {
        System.out.println("Печать отчёта по картам выполнена");
    }
}