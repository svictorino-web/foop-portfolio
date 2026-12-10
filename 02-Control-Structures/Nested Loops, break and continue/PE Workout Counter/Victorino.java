import java.util.Scanner;

public class Victorino {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        String exerciseName = sc.nextLine();
        int sets = sc.nextInt();
        int repsPerSet = sc.nextInt();
        int totalReps = 0;
        
        System.out.println("Exercise: " + exerciseName);
        
        for (int set = 1; set <= sets; set++) {
            System.out.print("Set " + set + ":");
            for (int rep = 1; rep <= repsPerSet; rep++) {
                System.out.print(" " + rep);
                totalReps++;
            }
            
            System.out.println();
        }
        
        System.out.println("Total Reps: " + totalReps);
        
        sc.close();
    }
}