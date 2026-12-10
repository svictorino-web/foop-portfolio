import java.util.Scanner;
public class Victorino {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double price = sc.nextDouble();
        int quantity = sc.nextInt();
        sc.nextLine();
        double cash = sc.nextDouble();
        
        double total = price * quantity;
        double change = cash - total;
        
        System.out.printf("Total: P%.2f%n", total);
        System.out.printf("Cash: P%.2f%n", cash);
        System.out.printf("Change: P%.2f%n", change);
        sc.close();
    }
}