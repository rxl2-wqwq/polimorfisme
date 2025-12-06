package latihan2;

public class circle extends shape {
    private double radius;

    public circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

}
