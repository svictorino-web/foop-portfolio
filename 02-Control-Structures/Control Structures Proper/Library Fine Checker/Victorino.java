import java.util.Locale;
import java.util.Scanner;

public class Victorino {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine().trim();
        char type = sc.next().trim(). charAt(0);
        int daysOverdue = sc.nextInt();
        
        double ratePerDay;
        if (type == 'R') {
            ratePerDay = 20.00;
        } else if (type == 'F') {
            ratePerDay = 10.00;
        } else {
            ratePerDay = 5.00;
        }
        
        double totalFine = daysOverdue * ratePerDay;
        String formattedFine = String.format(Locale.US, "%.2f", totalFine);
        
        String borrowingStatus;
        if (totalFine >= 100.00) {
            borrowingStatus = "Suspended";
        } else {
            borrowingStatus = "Allowed";
        }
        
        System.out.println("Borrower: " + name);
        System.out.println("Days Overdue: " + daysOverdue);
        System.out.println("Fine: P" + formattedFine);
        System.out.println("Borrowing: " + borrowingStatus);
        
        sc.close();
    }
}