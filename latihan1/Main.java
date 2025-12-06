package latihan1;

public class Main {
    public static void main(String[] args) {
         Animal[] animals = {
            new kucing(),
            new manuk(), 
            new kucing(),
            new manuk()
        };

        for (Animal animal : animals) {
            animal  .speak();
            if (animal instanceof kucing) {
                ((kucing) animal).fetch();
            }
            if (animal instanceof manuk) {
                ((manuk) animal).fetch();
            }
        }
    }
}
