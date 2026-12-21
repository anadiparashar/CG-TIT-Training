import java.util.Scanner;
public class ScoreConverter {
    public static double calculatePercentage(int m1, int m2, int m3){
        return (m1 + m2 + m3) / 3.0;
    }
    
    public static double calculateScore(double percentage){
        return percentage / 10.0;
    }

    public static String selectedStanding(int m1, int m2, int m3, double score) {
        if(m1 < 40 || m2 < 40 || m3 < 40){
            return "Fail";
        } else if(score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50){
            return "First Division with Distinction";
        } else if(score >= 6.0) {
            return "First Division";
        } else{
            return "Pass";
        }
    }

    public static void main (String []args) {
        Scanner sc = new Scanner(System.in);
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        double percentage = calculatePercentage(m1, m2, m3);
        double score = calculateScore(percentage);
        String standing = selectedStanding(m1, m2, m3, score);

        System.out.println("Percentage: " + percentage + " | Score: " + score + "/10 | Standing: " + standing);

        sc.close();
    }    
}
