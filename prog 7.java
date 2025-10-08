7. Vehicle Class – Parameterized Constructor (Speed and Color)

class Vehicle {
    int speed;
    String color;

    // Parameterized constructor
    Vehicle(int speed, String color) {
        this.speed = speed;
        this.color = color;
    }

    void displayDetails() {
        System.out.println("Vehicle Speed: " + speed + " km/h");
        System.out.println("Vehicle Color: " + color);
    }

    public static void main(String[] args) {
        Vehicle v1 = new Vehicle(120, "Red");
        Vehicle v2 = new Vehicle(80, "Blue");

        v1.displayDetails();
        v2.displayDetails();
    }
}
