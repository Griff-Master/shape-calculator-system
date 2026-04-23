public abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;

    }
    //abstract methods
    public abstract double calculateArea();
    public abstract double calculatePerimeter();

    public void displayInfo(){
        System.out.print("Shape: " + name + " | ");
    }
}