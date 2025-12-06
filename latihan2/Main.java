package latihan2;

public class Main {
    public static void main(String[] args) {
        shape[] shapes = {
            new circle(7.0),
            new rectangle(3.0, 5.0)
        };

        double totalArea = 0.0;
        for (shape s : shapes) {
            totalArea += s.area();
        }

        System.out.println("\nDetail Area:");
        for (shape shape : shapes) {
            System.out.printf("- Area bentuk (%s): %.2f\n", shape.getClass().getSimpleName(), shape.area());
        }
        System.out.printf("Total Area dari semua adalah: %.2f\n", totalArea);
    }
}
