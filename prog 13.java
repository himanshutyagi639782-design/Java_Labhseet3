13. Method Returning an Updated Student Object

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(name + " has marks: " + marks);
    }
}

class StudentUpdater {
    Student updateMarks(Student s, int bonus) {
        s.marks += bonus;
        return s; // Returning updated object
    }

    public static void main(String[] args) {
        Student s1 = new Student("Rahul", 75);
        StudentUpdater updater = new StudentUpdater();

        s1.display();
        Student updated = updater.updateMarks(s1, 10);
        updated.display();
    }
}
