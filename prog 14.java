14. Varargs Method to Calculate Sum

class MathUtils {
    int sum(int... numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    public static void main(String[] args) {
        MathUtils mu = new MathUtils();

        System.out.println("Sum 1: " + mu.sum(10, 20));
        System.out.println("Sum 2: " + mu.sum(5, 10, 15, 20));
        System.out.println("Sum 3: " + mu.sum());
    }
}
