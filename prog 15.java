15. Method Chaining using this in Car Class

class Car {
    String brand;
    int speed;

    Car setBrand(String brand) {
        this.brand = brand;
        return this;
    }

    Car setSpeed(int speed) {
        this.speed = speed;
        return this;
    }

    Car accelerate(int increase) {
        this.speed += increase;
        return this;
    }

    void display() {
        System.out.println("Brand: " + brand + ", Speed: " + speed + " km/h");
    }

    public static void main(String[] args) {
        Car car = new Car();
        car.setBrand("Tesla").setSpeed(100).accelerate(50).display();
    }
}
