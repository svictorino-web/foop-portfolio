import java.util.Scanner;

public class Victorino {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        final int SCHOOL_DAYS = 5;
        String name = sc.nextLine();
        double weekly = sc.nextDouble();
        double daily = weekly / SCHOOL_DAYS;
        
        System.out.println("Name: " + name);
        System.out.printf("Weekly Allowance: P%.2f%n", weekly);
        System.out.printf("Daily Allowance: P%.2f%n", daily);
        sc.close();
    }
}