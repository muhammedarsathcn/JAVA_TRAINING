import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.DoublePredicate;
import java.util.function.Predicate;


/**
 * Program to find the area and perimeter for the shape and also find the largest shape in the area
 *
 */
abstract class Shape {

    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();

    abstract double perimeter();

}

class Circle extends Shape {

    double radius;
    String name;

    Circle(double radius, String name) {
        super(name);
        this.radius = radius;
    }

    /**
     *
     * function to find the area of the circle
     *
     * @return area of the circle
     *
     */
    double area() {
        return 3.14 * radius * radius;
    }

    /**
     *
     * function to find the perimeter of the circle
     *
     * @return perimeter of the circle
     *
     */
    double perimeter() {
        return 2 * 3.14 * radius;
    }


    @Override
    public String toString() {
        return "Circle{" + "radius=" + radius + '}';
    }

    String paint(){
    return "Circle is painting";
    }
}

class Rectangle extends Shape {

    double length;
    double width;

    Rectangle(Double length, Double width, String name) {
        super(name);
        this.length = length;
        this.width = width;
    }

    /**
     *
     * function to find the area of the rectangle
     *
     * @return area of the rectangle
     *
     */
    double area() {
        return (double) length * width;
    }

    /**
     *
     * function to find the perimeter of the rectangle
     *
     * @return perimeter of the rectangle
     *
     */
    double perimeter() {
        return 2 * (length + width);
    }


    @Override
    public String toString() {
        return "Rectangle{" + "length=" + length + ", width=" + width + '}';
    }
}

class Triangle extends Shape {
    double side1;
    double side2;
    double side3;
    double base;
    double height;

    Triangle(Double side1, Double side2, Double side3, Double height, Double base, String name) {
        super(name);
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
        this.base = base;
        this.height = height;

    }

    /**
     *
     * function to find the area of the triangle
     *
     * @return area of the triangle
     *
     */
    double area() {
        return (base * height) / 2;
    }

    /**
     *
     * function to find the perimeter of the triangle
     *
     * @return perimeter of the triangle
     *
     */
    double perimeter() {
        return side1 + side2 + side3;
    }

    @Override
    public String toString() {
        return "Triangle{" + "side1=" + side1 + ", side2=" + side2 + ", side3=" + side3 + ", base=" + base + ", height=" + height + '}';
    }
}


class ShapeAreaCalculator {

    public static void main(String[] args) {

        System.out.print("Enter radius of circle: ");
        Scanner sc = new Scanner(System.in);
        String radiusString = sc.nextLine();
        double radius = Double.parseDouble(radiusString);
        Circle circle = new Circle(radius, "Circle");

        System.out.print("Enter rectangle length: ");
        String lengthString = sc.nextLine();
        double length = Double.parseDouble(lengthString);

        System.out.print("Enter rectangle width: ");
        String widthString = sc.nextLine();
        double width = Double.parseDouble(widthString);
        Rectangle rectangle = new Rectangle(length, width, "Rectangle");

        System.out.print("Enter triangle side1: ");
        String side1String = sc.nextLine();
        double s1 = Double.parseDouble(side1String);

        System.out.print("Enter triangle side2: ");
        String side2String = sc.nextLine();
        double s2 = Double.parseDouble(side2String);

        System.out.print("Enter triangle side3: ");
        String side3String = sc.nextLine();
        double s3 = Double.parseDouble(side3String);

        System.out.print("Enter triangle height: ");
        String heightString = sc.nextLine();
        double height = Double.parseDouble(heightString);

        System.out.print("Enter triangle base: ");
        String baseString = sc.nextLine();
        double base = Double.parseDouble(baseString);

        Triangle triangle = new Triangle(s1, s2, s3, height, base, "Triangle");
        List<Shape> shapes = new ArrayList<>();
        shapes.add(circle);
        shapes.add(rectangle);
        shapes.add(triangle);


        for(Shape shape : shapes){

            if(shape instanceof Circle){
                ((Circle) shape).paint();
            }else
            System.out.println( (shape.getClass()));

        }

        System.out.println(circle.paint());


        printAllArea(shapes);
        getLargestShape(shapes);

        sc.close();
    }


    /**
     * Function to print the area of the all shapes
     *
     * @param shapes list of spaces
     *
     */
    static void printAllArea(List<Shape> shapes) {
        for (Shape shape : shapes) {
            System.out.println("The Area of the " + shape.name + " is :" + shape.area());
        }

    }


    /**
     * To find the greatest area in the shape
     *
     * @param shapes as List<Shape>
     *
     *
     */
    static void getLargestShape(List<Shape> shapes) {
        Shape LargeShape = shapes.getFirst();
        for (int i = 1; i < shapes.size(); i++) {
            if (shapes.get(i).area() > LargeShape.area()) {
                LargeShape = shapes.get(i);
            }

        }
        System.out.println("Largest shape in area " + LargeShape);
    }
}
