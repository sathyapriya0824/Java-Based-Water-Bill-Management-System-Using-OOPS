import java.util.*;

class WaterBill {
    String consumerName;
    int consumerId;
    int units;
    double billAmount;

    WaterBill(String name, int id, int u, double bill) {
        consumerName = name;
        consumerId = id;
        units = u;
        billAmount = bill;
    }

    void displayBillDetails() {
        System.out.println("\nBill Details:");
        System.out.println("Consumer Name : " + consumerName);
        System.out.println("Consumer ID   : " + consumerId);
        System.out.println("Units Used    : " + units);
        System.out.println("Bill Amount   : " + billAmount);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter the Consumer Name: ");
        String name = s.nextLine();

        System.out.print("Enter the Consumer ID: ");
        int id = s.nextInt();

        System.out.print("Enter the Units Used: ");
        int units = s.nextInt();

        System.out.print("Enter the Bill Amount: ");
        double bill = s.nextDouble();

        WaterBill w1 = new WaterBill(name, id, units, bill);
        w1.displayBillDetails();

        s.close();
    }
}