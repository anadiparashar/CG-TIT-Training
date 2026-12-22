import java.util.Scanner;
public class ExactChange {
    public static int calculateChange(int paid, int fare) {
        return paid - fare;
    }

    public static void printDenomination(int change) {
        int []denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        StringBuilder result = new StringBuilder();
        for(int denom : denominations) {
            int count = change / denom;
            if(count > 0){
                if(result.length() > 0) {
                    result.append(" | ");
                }
                result.append(denom).append("x").append(count);
                change %= denom;
            }
        }
        System.out.println(result.toString());
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int paid = sc.nextInt();
        int fare = sc.nextInt();

        int change = calculateChange(paid, fare);
        System.out.println("Change Owed: Rs " + change);
        printDenomination(change);

        sc.close();
    }
}