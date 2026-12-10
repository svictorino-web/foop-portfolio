import java.util.Scanner;

public class Victorino{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String leader = input.nextLine();
        int group_Size = input.nextInt();
        int travel_Minutes = input.nextInt();
        double budget_Per_Person = input.nextDouble();
        
        double boat_Fare = group_Size * 30.00 * 2;
        double entrance_Fee = group_Size * 150.00;
        double cottage = 1500.00;
        double total = boat_Fare + entrance_Fee + cottage;
        double per_Person = total / group_Size;
        
        int hours = travel_Minutes / 60;
        int minutes = travel_Minutes % 60;
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.println("Leader: " + leader);
        System.out.println("Group Size: " + group_Size);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", boat_Fare);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", entrance_Fee);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottage);
        System.out.printf("%-14s%12.2f%n", "Total", total);
        System.out.printf("%-14s%12.2f%n", "Per Person", per_Person);
        System.out.println("Travel Time: " + hours + " hr " + minutes + " min");
        System.out.println("Within Budget: " + (per_Person <= budget_Per_Person));
    }
}