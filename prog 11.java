11. Object Reference Assignment in Book Class

class Book {
    String title;
    double price;

    public static void main(String[] args) {
        Book b1 = new Book();
        b1.title = "Java Basics";
        b1.price = 300.0;

        Book b2 = new Book();
        b2.title = "Python Guide";
        b2.price = 250.0;

        // Assigning reference of b1 to b2
        b2 = b1;

        // Changing b2 affects b1
        b2.price = 500.0;

        System.out.println("Book 1 Title: " + b1.title + ", Price: " + b1.price);
        System.out.println("Book 2 Title: " + b2.title + ", Price: " + b2.price);
    }
}
