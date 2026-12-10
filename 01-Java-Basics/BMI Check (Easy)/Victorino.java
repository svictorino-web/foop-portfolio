import java.util.Scanner;

public class Victorino{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        // System.out.print("Name: ");
        String name = input.nextLine();
        // System.out.print("Weight: ");
        double weight = input.nextDouble();
        // System.out.print("Height: ");
        double height = input.nextDouble();


        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weight);
        double heightm = height / 100;
        System.out.printf("Height: %.2f m%n", heightm);
        
        double height_squared = (heightm * heightm);
        double bmi = (weight / height_squared);
        System.out.printf("BMI: %.2f%n", bmi);
        
        double lowest_normal = 18.5;
        int overweight = 25;
        boolean normal = bmi >= lowest_normal && bmi < overweight;
        System.out.printf("Normal BMI: %b%n", normal);
    }
}