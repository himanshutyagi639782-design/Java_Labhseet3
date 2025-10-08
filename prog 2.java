2. Class Rectangle – Calculate area and perimeter

class Rectangle {
    double width;
    double height;

    double calculateArea() {
        return width * height;
    }

    double calculatePerimeter() {
        return 2 * (width + height);
    }

    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        rect.width = 5.0;
        rect.height = 3.0;

        System.out.println("Area: " + rect.calculateArea());
        System.out.println("Perimeter: " + rect.calculatePerimeter());
    }
}
