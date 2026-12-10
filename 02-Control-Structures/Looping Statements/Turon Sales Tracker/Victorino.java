import java.util.Scanner;

public class Victorino {
    public static void main(String[] args){
        final double price = 15.00;
        final int soldoutLimit = 120;
        Scanner sc = new Scanner(System.in);
        
        int days = sc.nextInt();
        int totalPieces = 0;
        int soldoutDays = 0;
        
        for (int day = 1; day <= days; day++) {
            int pieces = sc.nextInt();
            System.out.println("Day " + day + ": " + pieces + " pieces");
            
            totalPieces += pieces;
            if (pieces >= soldoutLimit) {
                soldoutDays++;
            }
        }
        
        double totalSales = totalPieces * price;
        double averagePrices = (days > 0 ) ? (double) totalPieces / days : 0.0;
        
        System.out.println("Total Pieces: " + totalPieces);
        System.out.printf("Total Sales P%.2f%n", totalSales);
        System.out.printf("Average per Day: %.2f%n", averagePrices);
        System.out.println("Sold-out Days: " + soldoutDays);
        
        sc.close();
    }
}