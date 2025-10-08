8. Vehicle Class – Method Overloading (setSpeed)

class Vehicle {
    int speed;

    // Method with one parameter
    void setSpeed(int s) {
        speed = s;
        System.out.println("Speed set to " + speed + " km/h");
    }

    // Overloaded method with two parameters
    void setSpeed(int s, boolean turboMode) {
        if (turboMode) {
            speed = s + 50;
            System.out.println("Turbo mode ON. Speed set to " + speed + " km/h");
        } else {
            speed = s;
            System.out.println("Normal mode. Speed set to " + speed + " km/h");
        }
    }

    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.setSpeed(100);
        v.setSpeed(100, true);
    }
}
