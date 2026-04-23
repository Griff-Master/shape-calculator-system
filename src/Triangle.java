public class Triangle extends Shape {
    private double sideA, sideB, sideC;
    private double base, height;

    public Triangle(double sideA, double sideB, double sideC, double base, double height) {
        super("Triangle");
        if (sideA <= 0 || sideB <= 0 || sideC <= 0 || base <= 0 || height <= 0) {
            System.out.println("All values should be postive.");
        } else {
            this.sideA = sideA;
            this.sideB = sideB;
            this.sideC = sideC;
            this.base = base;
            this.height = height;

        }
    }

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }

    @Override
    public double calculatePerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.print("Base: " + base + " | Height: " + height +
                " | Sides: " + sideA + ", " + sideB + ", " + sideC + " | ");
    }
}
