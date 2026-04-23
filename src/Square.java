public class Square extends Shape {
    private double side;

    public Square(double side) {
        super("Square");
        if (side <= 0) {
            System.out.println("Side must be positive");
        } else {
            this.side = side;
        }
    }
    @Override
    public double calculateArea() {
        return side * side;
    }

    @Override
    public double calculatePerimeter() {
        return 4 * side;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.print("Side: " + side + " | ");
    }
}
