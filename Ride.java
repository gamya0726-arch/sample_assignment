class RideDetails {
    int number;
    String name;

    RideDetails(int number, String name) {
        this.number = number;
        this.name = name;
    }

    void display() {
        System.out.print(name + " : ");

        for (int j = 1; j <= number; j++) {
            System.out.print("*");
        }

        System.out.println();
    }
}

public class Ride {
    public static void main(String[] args) {

        RideDetails[] rides = new RideDetails[5];

        rides[0] = new RideDetails(1, "Roller Coaster");
        rides[1] = new RideDetails(2, "Ferris Wheel");
        rides[2] = new RideDetails(3, "Bumper Cars");
        rides[3] = new RideDetails(4, "Water Ride");
        rides[4] = new RideDetails(5, "Haunted House");

        for (int i = 0; i < 5; i++) {
            rides[i].display();
        }
    }
}