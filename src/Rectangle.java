public class Rectangle extends Shape{
    private double length;
    private double width;
    public Rectangle(double length, double width){
        super("Rectangle");
        if(length <=0 || width <=0){
            System.out.println("Length and width should be postive.");
        }else{
            this.length = length;
            this.width = width;
        }
    }
    @Override
    public double calculateArea(){
        return length * width;
    }
    @Override
    public double calculatePerimeter(){
        return 2 *(length + width);
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.print("Length: " + length + " | " + "Width: " + width + " | ");
    }
}
