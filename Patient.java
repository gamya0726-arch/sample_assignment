import java.util.Scanner;

class PatientDetails {
    String name;
    double fee;

    PatientDetails(String name, double fee) {
        this.name = name;
        this.fee = fee;
    }

    double finalAmount(double discount) {
        return fee - (fee * discount / 100);
    }

    void display() {
        double discount;

        if (fee >= 2000)
            discount = 10;
        else
            discount = 5;

        double finalFee = finalAmount(discount);

        System.out.println("Patient Name: " + name);
        System.out.println("Original Fee: ₹" + fee);
        System.out.println("Discount: ₹" + (fee * discount / 100));
        System.out.println("Final Amount: ₹" + finalFee);
        System.out.println("----------------------");
    }
}

public class Patient {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PatientDetails[] p = new PatientDetails[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Enter Patient " + (i + 1));

            System.out.print("Enter Name: ");
            String name = sc.next();

            System.out.print("Enter Consultation Fee: ");
            double fee = sc.nextDouble();

            p[i] = new PatientDetails(name, fee);
        }

        System.out.println("\nPATIENT BILL DETAILS");

        for (int i = 0; i < 5; i++) {
            p[i].display();
        }

        sc.close();
    }
}