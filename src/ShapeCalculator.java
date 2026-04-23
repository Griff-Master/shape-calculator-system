public class ShapeCalculator {

    // Overloaded area methods
    public double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }

    public double calculateArea(double length, double width) {
        return length * width;
    }

    public double calculateArea(double base, double height, boolean isTriangle) {
        return 0.5 * base * height;
    }
    public double calculateArea(double side, boolean isSquare){
        return side * side;
    }

    // Overloaded perimeter methods
    public double calculatePerimeter(double radius) {
        return 2 * Math.PI * radius;
    }

    public double calculatePerimeter(double length, double width) {
        return 2 * (length + width);
    }

    public double calculatePerimeter(double a, double b, double c) {
        return a + b + c;
    }
    public  double calculatePerimeter(double side, boolean isSquare){
        return 4 * side;
    }
}

