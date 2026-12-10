import java.util.Scanner;

public class Victorino {
    public static void main(String[] args) {
        final int goal = 10000;
        Scanner sc = new Scanner(System.in);
        
        int days = sc.nextInt();
        int total = 0;
        int goalDays = 0;
        
        for (int day = 1; day <= days; day++){
            int steps = sc.nextInt();
            System.out.println("Day " + day + ": " + steps + " steps");
            
            total += steps;
            if (steps >= goal) {
                goalDays++;
            }
        }
        
        double average = (days > 0) ? (double) total / days : 0.0;
        
        System.out.println("Total Steps: " + total);
        System.out.printf("Average Steps: %.2f%n", average);
        System.out.println("Days Goal Reached: " + goalDays);
        
        sc.close();
    }
}