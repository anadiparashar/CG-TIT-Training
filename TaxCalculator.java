import java.util.Scanner;
public class TaxCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double income = sc.nextDouble();
        double baseTax = 0;
        double remaining = income;

        if (remaining > 1200000){
            baseTax += (remaining - 1200000) * 0.15;
            remaining = 1200000;
        }
        if (remaining > 700000){
            baseTax += (remaining - 700000) * 0.10;
            remaining = 700000;
        }
        if (remaining > 300000){
            baseTax += (remaining - 300000) * 0.05;
            remaining = 300000;
        }
        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netTakeHome = income - totalTax;

        System.out.println("Base Tax: " + baseTax);
        System.out.println("Cess (4%): " + cess);
        System.out.println("Total Tax: " + totalTax);
        System.out.println("Net Take Home: " + netTakeHome);
        sc.close();
    }
}
