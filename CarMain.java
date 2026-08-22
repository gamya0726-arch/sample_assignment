class Car {
    String model;
    double price;

    // No details
    Car() {
        model = "Unknown";
        price = 0;
    }

    // Only model
    Car(String model) {
        this.model = model;
        price = 0;
    }

    // Model and price
    Car(String model, double price) {
        this.model = model;
        this.price = price;
    }

    void display() {
        System.out.println("Model : " + model);
        System.out.println("Price : " + price);
        System.out.println("----------------");
    }
}

public class CarMain {
    public static void main(String[] args) {

        Car c1 = new Car();
        Car c2 = new Car("BMW");
        Car c3 = new Car("Audi", 5000000);

        c1.display();
        c2.display();
        c3.display();
    }
}