6. Vehicle Class – Method and Object Creation

class Vehicle {
    void startEngine() {
        System.out.println("The engine has started!");
    }

    public static void main(String[] args) {
        Vehicle car = new Vehicle();
        Vehicle bike = new Vehicle();

        car.startEngine();
        bike.startEngine();
    }
}
