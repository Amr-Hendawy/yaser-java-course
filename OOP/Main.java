package OOP;

class Car {
    String brand;
    String model;
    int year;
    int speed;

    void start() {
        System.out.println("car start");

    }

    void accelerate() {
        speed += 20;
        System.out.println("cruunt speed" + speed);
    }

    void brake() {
        speed -= 10;
        if (speed < 0) {
            speed = 0;

        }
        System.out.println("cuurnt spped" + speed);
    }

    void displayInfo() {
        System.out.println("spped" + speed);
        System.out.println("brand" + brand);
        System.out.println("model" + model);
        System.out.println("yaer" + year);

    }

}

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.brand = "BMW";
        car.year = 2006;
        car.model = "M7";
        car.speed = 0;
        car.displayInfo();
        car.start();
        car.accelerate();
        car.accelerate();
        car.brake();
    }
}
