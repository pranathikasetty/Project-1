package strings;

import java.util.Scanner;

public class Vehicle_Parking_Fee_Management {
	static int[][] rates = {
            {20, 30}, // Floor 1
            {15, 25}, // Floor 2
            {10, 20}  // Floor 3
    };

    // Method: Calculate fee
    static double calculateFee(int floor, int type, int hours) {
        int rate = 0;
        if (type==2) {
            rate = rates[floor - 1][0]; // floor - 1 --> array index
        } else if (type==4) {
            rate = rates[floor - 1][1];
        } else {
            System.out.println("Invalid vehicle type!");
            return 0;
        }

        return rate * hours;
    }

    // Method: Display parking info
    static void displayParkingInfo() {
        System.out.println("\n---- Parking Rates ----");
        System.out.println("Floor\t2-Wheeler(₹/hr)\t4-Wheeler(₹/hr)");
        for (int i = 0; i < rates.length; i++) {
            System.out.println((i + 1) + "\t\t" + rates[i][0] + "\t\t\t" + rates[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        displayParkingInfo();

        System.out.print("\nEnter floor number (1-3): ");
        int floor = sc.nextInt();
        sc.nextLine(); // clear input buffer

        System.out.print("Enter vehicle type (2-wheeler / 4-wheeler): ");
        int type = sc.nextInt();

        System.out.print("Enter parking hours: ");
        int hours = sc.nextInt();

        double fee = calculateFee(floor, type, hours);

        System.out.println("\n--- Parking Details ---");
        System.out.println("Floor: " + floor);
        System.out.println("Vehicle: " + type+" wheeler");
        System.out.println("Duration: " + hours + " hour(s)");
        System.out.println("Total Fee: ₹" + fee);
    }
}
