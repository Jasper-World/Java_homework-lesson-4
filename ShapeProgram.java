import java.util.Scanner;

class Polygon {
    public double area() { return 0; }
    public double perimeter() { return 0; }
    public double calculate(boolean is3D, double height) {
        if (is3D) return area() * height;
        return area();
    }
}

class Rectangle extends Polygon {
    protected double length, width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double area() { return length * width; }
    public double perimeter() { return 2 * (length + width); }
}

class Square extends Rectangle {
    public Square(double side) {
        super(side, side);
    }
}

class Circle extends Polygon {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double area() { return Math.PI * radius * radius; }
    public double perimeter() { return 2 * Math.PI * radius; }
}

class Triangle extends Polygon {
    private double a, b, c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double perimeter() {
        return a + b + c;
    }

    public double area() {
        double s = perimeter() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
}

public class ShapeProgram {
    public static double finalAngle(double angle1, double angle2) {
        return 180 - angle1 - angle2;
    }

    public static double finalAngleRadians(double angle1, double angle2) {
        return Math.PI - angle1 - angle2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Polygon shape = null;

        System.out.println("Choose a shape:");
        System.out.println("1. Rectangle");
        System.out.println("2. Square");
        System.out.println("3. Circle");
        System.out.println("4. Triangle");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter length: ");
                System.out.flush();  
                double length = sc.nextDouble();
                System.out.print("Enter width: ");
                double width = sc.nextDouble();
                shape = new Rectangle(length, width);
                break;
            case 2:
                System.out.print("Enter side: ");
                double side = sc.nextDouble();
                shape = new Square(side);
                break;
            case 3:
                System.out.print("Enter radius: ");
                double radius = sc.nextDouble();
                shape = new Circle(radius);
                break;
            case 4:
                System.out.print("Enter side A: ");
                double a = sc.nextDouble();
                System.out.print("Enter side B: ");
                double b = sc.nextDouble();
                System.out.print("Enter side C: ");
                double c = sc.nextDouble();
                shape = new Triangle(a, b, c);
                break;
            default:
                System.out.println("Invalid choice.");
                System.exit(0);
        }

        System.out.print("Is this a 3D shape? (true/false): ");
        boolean is3D = sc.nextBoolean();
        double height = 0;
        if (is3D) {
            System.out.print("Enter height: ");
            height = sc.nextDouble();
        }

        System.out.println("Area: " + shape.area());
        System.out.println("Perimeter: " + shape.perimeter());
        System.out.println(is3D ? "Volume: " + shape.calculate(true, height) : "2D Area: " + shape.calculate(false, 0));


        System.out.println("\nDo you want to calculate a triangle angle? (yes/no)");
        sc.nextLine(); 
        String ans = sc.nextLine();
        if (ans.equalsIgnoreCase("yes")) {
            System.out.println("Input mode: 1 for degrees, 2 for radians");
            int mode = sc.nextInt();
            System.out.print("Enter angle 1: ");
            double ang1 = sc.nextDouble();
            System.out.print("Enter angle 2: ");
            double ang2 = sc.nextDouble();
            if (mode == 1) {
                System.out.println("Final angle: " + finalAngle(ang1, ang2) + " degrees");
            } else {
                System.out.println("Final angle: " + finalAngleRadians(ang1, ang2) + " radians");
            }
        }

        sc.close();
    }
}
