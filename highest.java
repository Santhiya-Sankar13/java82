import java.util.Scanner;

class Shape {
    double calculateArea() {
        return 0;
    }
}

class Circle extends Shape {
    double calculateArea() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius of circle: ");
        double radius = sc.nextDouble();

        double area = 3.14 * radius * radius;
        System.out.println("Area of circle: " + area);
        return area;
    }
}

class Rectangle extends Shape {
    double calculateArea() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of rectangle: ");
        double length = sc.nextDouble();

        System.out.print("Enter breadth of rectangle: ");
        double breadth = sc.nextDouble();

        double area = length * breadth;
        System.out.println("Area of rectangle: " + area);
        return area;
    }
}

class Triangle extends Shape {
    double calculateArea() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base of triangle: ");
        double base = sc.nextDouble();

        System.out.print("Enter height of triangle: ");
        double height = sc.nextDouble();

        double area = 0.5 * base * height;
        System.out.println("Area of triangle: " + area);
        return area;
    }
}

public class highest {
    public static void main(String[] args) {

        Shape s;

        s = new Circle();
        double c = s.calculateArea();

        s = new Rectangle();
        double r = s.calculateArea();

        s = new Triangle();
        double t = s.calculateArea();

        if (c > r && c > t) {
            System.out.println("Circle has the highest area: " + c);
        } else if (r > c && r > t) {
            System.out.println("Rectangle has the highest area: " + r);
        } else if (t > c && t > r) {
            System.out.println("Triangle has the highest area: " + t);
        } else {
            System.out.println("Two or more shapes have equal highest area.");
        }
    }
}
