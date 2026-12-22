import java.util.Scanner;
public class PriorityAssigner {
    public static int calculatePriorityScore(String fragile, String perishable, String express, int distance) {
        int score = 0;
        if (fragile.equalsIgnoreCase("Yes")) {
            score += 40;
        }
        if (perishable.equalsIgnoreCase("Yes")) {
            score += 50;
        }
        if (express.equalsIgnoreCase("Yes")) {
            score += 30;
        }
        if (distance > 200) {
            score += 20;
        }
        return score;
    }

    public static String determineTier(int score) {
        if (score >= 80) {
            return "Tier-1 Urgent";
        } else if (score >= 40) {
            return "Tier-2 Fast";
        } else {
            return "Tier-3 Standard";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fragile = sc.next();
        String perishable = sc.next();
        String express = sc.next();
        int distance = sc.nextInt();
        int score = calculatePriorityScore(fragile, perishable, express, distance);
        String tier = determineTier(score);
        System.out.printf("Priority Score: %d | Tier: %s%n", score, tier);
        sc.close();
    }
}