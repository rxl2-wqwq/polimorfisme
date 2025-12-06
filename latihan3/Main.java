package latihan3;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Payable> payables = new ArrayList<>();

        payables.add(new Employee(2000000));
        payables.add(new Contractor(50, 160000));
        payables.add(new Employee(3000000));

        double total = 0;
        for (Payable p : payables) {
            total += p.pay();
        }

        System.out.println("Total pay: " + total);
    }
}
