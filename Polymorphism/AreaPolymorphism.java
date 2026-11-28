import java.util.*;
/*
Problem: Calculate the area of different shapes using polymorphism.

Requirements:
- Create an abstract Shape class.
- Declare abstract method area().
- Implement Circle, Rectangle, and Triangle.
- Store objects in a List<Shape>.
- Calculate the total area using one loop.
*/


abstract class Shape {
    abstract double area();
}

class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {

    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    double area() {
        return length * breadth;
    }
}

class Triangle extends Shape {

    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

public class AreaPolymorphism {

    public static void main(String[] args) {

        List<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(2));
        shapes.add(new Rectangle(4, 5));
        shapes.add(new Triangle(4, 3));

        double totalArea = 0;

        for (Shape shape : shapes) {
            System.out.printf("Area: %.2f%n", shape.area());
            totalArea += shape.area();
        }

        System.out.printf("Total area: %.2f%n", totalArea);
    }
}

/*
PS C:\system-design\System-Design-Concepts\Polymorphism> javac AreaPolymorphism.java
PS C:\system-design\System-Design-Concepts\Polymorphism> java AreaPolymorphism.java   
Area: 12.57
Area: 20.00
Area: 6.00
Total area: 38.57
*/