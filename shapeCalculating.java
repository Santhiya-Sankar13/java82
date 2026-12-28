import java.util.Scanner;

class shape {
    void calculatearea() {
        System.out.println("Area");
    }
}

class circle extends shape {
    void calculatearea() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius of circle: ");
        double radius = sc.nextDouble();
        double area = 3.14 * radius * radius;
        System.out.println("Area of circle: " + area);
        sc.close();
    }
}

class rectangle extends shape {
    void calculatearea() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of rectangle: ");
        double length = sc.nextDouble();
        System.out.print("Enter breadth of rectangle: ");
        double breadth = sc.nextDouble();
        double area = length * breadth;
        System.out.println("Area of rectangle: " + area);
        sc.close();
    }
}

class triangle extends shape {
    void calculatearea() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base of triangle: ");
        double base = sc.nextDouble();
        System.out.print("Enter height of triangle: ");
        double height = sc.nextDouble();
        double area = 0.5 * base * height;
        System.out.println("Area of triangle: " + area);
        sc.close();
    }
}

public class shapeCalculating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose a shape to calculate area:");
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");
        System.out.print("Enter your choice (1-3): ");
        int choice = sc.nextInt();
        shape s;
        switch (choice) {
            case 1:
                s = new circle();
                break;
            case 2:
                s = new rectangle();
                break;
            case 3:
                s = new triangle();
                break;
            default:
                System.out.println("Invalid choice.");
                sc.close();
                return;
        }
        s.calculatearea();
        sc.close();
    }
}
