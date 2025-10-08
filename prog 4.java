4. Circle Class – Constructor and Area Calculation

class Circle {
    double radius;

    // Constructor
    Circle(double r) {
        radius = r;
    }

    double calculateArea() {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        Circle c1 = new Circle(5.5);
        System.out.println("Radius: " + c1.radius);
        System.out.println("Area: " + c1.calculateArea());
    }
}
