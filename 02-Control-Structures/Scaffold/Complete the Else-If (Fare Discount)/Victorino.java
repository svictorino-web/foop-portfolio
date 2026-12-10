import java.util.Scanner;
public class Victorino {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double minimum_fare = 13.00;
        final double discount = 0.20;
        char type = sc.next().charAt(0);
        
        double fare;
        if (type == 'S') {
            System.out.println("Passenger: Student");
            fare = minimum_fare - minimum_fare * discount;
        } else if (type == 'C') {
            System.out.println("Passenger: Senior Citizen");
            fare = minimum_fare - minimum_fare * discount;
        } else if (type == 'P') {
            System.out.println("Passenger: PWD");
            fare = minimum_fare - minimum_fare * discount;
        } else {
            System.out.println("Passenger: Regular");
            fare = minimum_fare;
        }
        System.out.printf("Fare: P%.2f%n", fare);
        sc.close();
    }
}