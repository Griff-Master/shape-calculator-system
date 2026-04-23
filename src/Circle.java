public class Circle extends Shape{
    private double radius;
    public Circle(double radius){
        super("Circle");

        if(radius<=0){
            System.out.println("Invalid radius.");
        }else{
            this.radius = radius;
        }
    }
    @Override
    public double calculateArea(){
        return Math.PI * radius * radius;
    }
    @Override
    public double calculatePerimeter(){
        return 2 * Math.PI * radius ;
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.print("Radius: " + radius + " | " );
    }
}
