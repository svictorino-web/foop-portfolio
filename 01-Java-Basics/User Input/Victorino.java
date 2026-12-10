import java.util.Scanner;

public class Victorino{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Written Work: ");
        double writtenWork = input.nextDouble();
        System.out.print("Performance Task: ");
        double performanceTask = input.nextDouble();
        
        // Calc for Grade Before Exam
        double gradebeforeWW = (writtenWork * .20);
        double gradebeforePT = (performanceTask * .50);
        double gradeBeforeExam = (gradebeforeWW + gradebeforePT);
        
        //Calc for Exam Score Needed
        double examScore = (75 - gradeBeforeExam);
        double examScoreNeeded = (examScore / 0.30);
        
        //Calc for Highest Possible Grade
        double highestPossibleGrade = gradeBeforeExam + (100 * 0.30);
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", writtenWork);
        System.out.printf("Performance Task: %.2f%n", performanceTask);
        System.out.printf("Grade Before Exam: %.2f%n", gradeBeforeExam);
        System.out.printf("Exam Score Needed: %.2f%n", examScoreNeeded);
        System.out.printf("Highest Possible Grade: %.2f%n", highestPossibleGrade);
    }
}