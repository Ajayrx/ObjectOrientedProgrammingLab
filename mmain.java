
//Aim of the Experiment: Program to define inheritance and show method overriding.
//Program to find the area of Circle using method overriding and inheritance 
import java.lang.Math;

// Parent class
class Shape {

    // Method to calculate area (to be overridden)
    double area() {
        return 0;
    }
}

// Child class inheriting from Shape
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    // Override the area method to calculate area of circle
    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

// Main class to demonstrate inheritance and method overriding

public class mmain {
    public static void main(String[] args) {

        // Create an instance of Circle
        double radius = 5.0;
        Circle circle = new Circle(radius);

        // Calculate and print the area of the circle
        double circleArea = circle.area();
        System.out.println("Area of the circle with radius " + radius + " is: " + circleArea);
    }

}