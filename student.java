//Aim of the Experiment:Program to define class and constructors. Demonstrate constructors

public class student {

    private String name;
    private int age;
    private char grade;

    // Default constructor

    public student() {

        name = "Unknown";
        age = 0;
        grade = ' ';

    }

    // Parameterized constructor

    public student(String name, int age, char grade) {

        this.name = name;

        this.age = age;

        this.grade = grade;
    }
    // Method to display student details

    public void displayDetails() {

        System.out.println("Name:" + name);

        System.out.println("Age: " + age);

        System.out.println("Grade: " + grade);

    }

    public static void main(String[] args) {

        // Creating objects using constructors

        student student1 = new student(); // Using default constructor

        student student2 = new student("John", 17, 'A'); // Using parameterized constructor

        // Displaying student details

        System.out.println("Student 1:");
        student1.displayDetails();

        System.out.println();
        System.out.println("Student 2:");

        student2.displayDetails();
    }
}