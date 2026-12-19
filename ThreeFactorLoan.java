import java.util.*;
public class ThreeFactorLoan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int creditScore = sc.nextInt();
        double annualIncome = sc.nextDouble();
        double debtRatio = sc.nextDouble();

        String decision;
        if(creditScore < 600) {
            decision = "Rejected";
        } else if(creditScore >= 750 && debtRatio <= 40.0) {
            decision = "Approved (Prime 9.0%)";
        } else if(creditScore >= 600 && creditScore <= 749 && debtRatio <= 35.0 && annualIncome >= 400000.0) {
            decision = "Approved (Standard 11.5%)";
        } else {
            decision = "Manual Review";
        }
        System.out.println("Loan Decision: " + decision);
        sc.close();
    }
}
