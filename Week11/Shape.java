package Week11;

public abstract class Shape {

    public abstract double calculatearea();
    public abstract double calculateperimeter();

    public void displayShapeInfo() {
        System.out.println("Area: " + calculatearea());
        System.out.println("Perimeter: " + calculateperimeter());
    }
}
