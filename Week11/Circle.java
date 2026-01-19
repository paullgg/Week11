package Week11;

public class Circle extends Shape implements Drawable {

    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculatearea() {
        return 3.14 * radius * radius;
    }

    @Override
    public double calculateperimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}
