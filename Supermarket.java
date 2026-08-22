import java.util.Scanner;

public class Supermarket {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] price = new double[5];
        double total = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter price: ");
            price[i] = sc.nextDouble();
            total = total + price[i];
        }

        System.out.println("Total Bill : " + total);

        if (total > 5000)
            System.out.println("Discount Applicable");
        else
            System.out.println("No Discount");

        sc.close();
    }
}
