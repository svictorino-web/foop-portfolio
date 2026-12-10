public class Victorino {
    public static void main(String[] args) {
        int seconds = 4000;
        int score_1 = 85, score_2 = 90, score_3 = 78;
        
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int secs = seconds % 60;
        
        System.out.println(seconds + " seconds = " + hours + " hr " + minutes + " min " + secs + " sec");
        
        double average = (double) (score_1 + score_2 + score_3) / 3;
        System.out.println("Average of " + score_1 + ", " + score_2 + ", " + score_3 + " = " + average);
        
        System.out.println("Is " + seconds + " even? " + (seconds % 2 == 0));
     }
}