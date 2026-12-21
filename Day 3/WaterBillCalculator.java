import java.util.Scanner;
public class WaterBillCalculator {
    public static double calculateUsageCharge(double usage) {
        double charge = 0.0;
        double remaining = usage;

        if(remaining > 50){
            charge += (remaining - 50) * 42.0;
            remaining = 50;
        } 
        if(remaining > 20){
            charge += (remaining - 20) * 28.0;
            remaining = 20;
        }
        if(remaining > 0){
            charge += remaining * 15.0;
        }
        return charge;
    }

    public static double calculateRebate(double usage){
        return usage < 15 ? 100.0 : 0.0;
    }

    public static double calculateLevy(double usage, double usageCharge){
        return usage < 60 ? usageCharge * 0.12 : 0.0;
    }

    public static void printBill(double usage){
        double usageCharge = calculateUsageCharge(usage);
        double rebate = calculateRebate(usage);
        double levy = calculateLevy(usage, usageCharge);
        double total = usageCharge - rebate + levy;

        if(levy > 0){
            System.out.println("Usage Charge: Rs. " + usageCharge + " | Levy(12%): Rs.  " + levy + " | Total: Rs.  " + total);
        } else if(rebate > 0){
            System.out.println("Usage Charge: Rs. " + usageCharge + " | Rebate: Rs.  " + rebate + " | Total: Rs.  " + total);
        } else{
            System.out.println("Usage Charge: Rs. " + usageCharge + " | Total: Rs.  " + total);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double usage = sc.nextDouble();
        printBill(usage);

        sc.close();
    }
}
