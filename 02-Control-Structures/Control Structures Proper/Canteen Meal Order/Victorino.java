import java.util.Locale;
import java.util.Scanner;

public class Victorino {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int mealNumber = sc.nextInt();
        int quantity = sc.nextInt();
        
        String meal = "";
        double price = 0.0;
        
        switch (mealNumber) {
            case 1:
                meal = "Chicken Adobo with Rice";
                price = 65.00;
                break;
            case 2:
                meal = "Pork Sinigang with Rice";
                price = 75.00;
                break;
            case 3:
                meal = "Pancit Canton";
                price = 45.00;
                break;
            case 4:
                meal = "Tortang Talong with Rice";
                price = 55.00;
                break;
            default:
                price = 0;
        }
        
        if (mealNumber < 1 || mealNumber > 4) {
            System.out.println("Invalid meal number");
            sc.close();
            return;
        }
        
        double total = price * quantity;
        String formattedPrice = String.format(Locale.US, "%.2f", price);
        String formattedTotal = String.format(Locale.US, "%.2f", total);
        
        System.out.println("Meal: " + meal);
        System.out.println("Price: P" + formattedPrice);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total: P" + formattedTotal);
        
        sc.close();
    }
}