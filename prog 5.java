5. Employee Class – Display Details

class Employee {
    int empId;
    String name;
    double salary;

    void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: ₹" + salary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.empId = 101;
        e1.name = "Rahul Sharma";
        e1.salary = 55000.00;

        e1.displayDetails();
    }
}
