import java.util.Scanner;

public class Victorino {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        String itemName = sc.nextLine();
        double price = sc.nextDouble();
        double weeklySavings = sc.nextDouble();
        
        double totalSaved = 0.0;
        int weeks = 0;
        
        while (totalSaved < price && weeklySavings > 0) {
            weeks++;
            totalSaved += weeklySavings;
            System.out.printf("Week %d: P%.2f%n", weeks, totalSaved);
        }
        
        double extraMoney = totalSaved - price;
        
        System.out.println("Item: " + itemName);
        System.out.println("Weeks Needed: " + weeks);
        System.out.printf("Extra Money: P%.2f%n", extraMoney);
        
        sc.close();
    }
}