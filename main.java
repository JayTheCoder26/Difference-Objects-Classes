// A class is a blueprint used to create objects.
class Car {
    String brand;
    String model;
    int horsepower;

    // Constructor assigns values to each object.
    Car(String brand, String model, int horsepower) {
        this.brand = brand;
        this.model = model;
        this.horsepower = horsepower;
    }

    // Method shared by objects of the Car class.
    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Horsepower: " + horsepower);
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        // Objects are individual instances of a class.
        Car car1 = new Car("BMW", "X6 M Competition", 617);
        Car car2 = new Car("Audi", "RS Q8", 591);

        // Each object contains its own information.
        car1.displayInfo();
        car2.displayInfo();
    }
}

