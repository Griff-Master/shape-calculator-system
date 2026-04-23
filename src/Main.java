import java.util.ArrayList;
public class Main {
    public static void main(String [] args){
        ArrayList<Shape>shapes = new ArrayList<>();
        // objects stored as Shape references
        shapes.add(new Circle(7));
        shapes.add(new Rectangle(9,6));
        shapes.add(new Triangle(5,5,8,8,6));
        shapes.add(new Square(6));

        double totalArea = 0;
        double totalPerimeter = 0;

// Dynamic Dispatch happens here
        for(Shape shape : shapes){
            shape.displayInfo();

            double area = shape.calculateArea();
            double perimeter = shape.calculatePerimeter();

      totalArea += area;
      totalPerimeter += perimeter;
            System.out.printf("Area: %.2f | Perimeter: %.2f\n" ,area , perimeter);
        }
        System.out.println("\n-------------------------------------------------------");
        System.out.printf("Summary | Total area: %.2f | Total Perimeter: %.2f\n",totalArea, totalPerimeter);
        System.out.println("-------------------------------------------------------");
    }
}
