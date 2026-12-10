import java.util.Scanner;

public class Victorino {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("How many grades will you input? ");
        int inGrades = sc.nextInt();
        
        int passCount = 0;
        int failCount = 0;
        
        for (int i = 1; i <= inGrades; i++){
            System.out.print("Enter grade " + i + ": ");
            int grade = sc.nextInt();
            
            if (grade >= 75) {
                passCount++;
            } else {
                failCount++;
            }
        }
            System.out.println("\nResults:");
    System.out.println("Pass: " + passCount);
    System.out.println("Fail: " + failCount);
    
    sc.close();
    }
}