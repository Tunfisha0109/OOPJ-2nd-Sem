// Demonstrate the use of Super Keyword.

class Vehicle {
    String label = "Generic Vehicle";

    Vehicle(String label) {
        this.label = label;
    }

    void describe() {
        System.out.println("Vehicle: " + label);
    }
}

class Car extends Vehicle {
    String label = "Sedan"; // Hides Vehicle.label

    Car(String parentLabel, String carLabel) {
        super(parentLabel); // 1. Calls Vehicle's constructor
        this.label = carLabel;
    }

    @Override
    void describe() {
        super.describe(); // 3. Calls Vehicle's describe()
        System.out.println("Parent field: " + super.label); // 2. Accesses hidden field
        System.out.println("Child field:  " + this.label);
    }
}

public class A93 {
    public static void main(String[] args) {
        Car car = new Car("Motorized Transport", "M4");
        car.describe();
    }
}
