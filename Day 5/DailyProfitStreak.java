import java.util.*;
public class DailyProfitStreak {

    public static int findBestTotal(int[] profits) {
        int currentStreak = profits[0];
        int bestStreak = profits[0];

        for(int i = 1; i < profits.length; i++){
            currentStreak = Math.max(profits[i], currentStreak + profits[i]);
            bestStreak = Math.max(bestStreak, currentStreak);
        }
        return bestStreak;
    }
    public static void displayBestStreak(int bestTotal) {
        System.out.println("Best Unbroken Streak Total: " + bestTotal);        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] profits = new int[n];
        for(int i = 0; i < n; i++){
            profits[i] = sc.nextInt();
        }
        int bestTotal = findBestTotal(profits);
        displayBestStreak(bestTotal);

        sc.close();
    }
}
