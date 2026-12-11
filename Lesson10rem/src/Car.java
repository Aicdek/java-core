public class Car {
    String brand;
    String model;
    int year;
    String color;
    double fuel;
    double mileage;

    public Car(String brand, String model, int year, String color, double fuel, double mileage) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.fuel = fuel;
        this.mileage = mileage;
    }

    public void drive(double km) {
        if (km > (double)0.0F) {
            this.mileage += km;
            System.out.println("Автомобиль проехал " + km + " км.");
        } else {
            System.out.println("Расстояние должно быть больше нуля.");
        }

    }

    public void info() {
        System.out.println("Марка: " + this.brand);
        System.out.println("Модель: " + this.model);
        System.out.println("Год выпуска: " + this.year);
        System.out.println("Цвет: " + this.color);
        System.out.println("Топливо: " + this.fuel + " л.");
        System.out.println("Общий пробег: " + this.mileage + " км.");
    }
}
