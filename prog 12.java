12. Pass Employee Object to Update Salary

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println(name + " has salary: " + salary);
    }
}

class UpdateSalary {
    void increaseSalary(Employee e, double amount) {
        e.salary += amount;
        System.out.println("Salary updated for " + e.name);
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Ayush", 40000);
        UpdateSalary us = new UpdateSalary();

        emp.display();
        us.increaseSalary(emp, 5000);
        emp.display();
    }
}
