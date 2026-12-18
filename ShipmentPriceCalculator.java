import java.util.Scanner;
public class ShipmentPriceCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char zone = sc.next().charAt(0);
        double weight = sc.nextDouble();
        String hazardous = sc.next();
        String priority = sc.next();

        double rate = 0.0;
        switch (zone) {
            case 'N':
                rate = 12.0;
                break;
            case 'S':
                rate = 15.0;
                break;
            case 'E':
                rate = 18.0;
                break;
            case 'W':
                rate = 14.0;
                break;
        }
        double baseCharge = weight * rate;
        double heavyCharge = (weight > 50) ? baseCharge * 0.10 : 0.0;
        double hazardFee = hazardous.equalsIgnoreCase("Yes") ? 500.0 : 0.0;
        double total = baseCharge + heavyCharge + hazardFee;

        if(priority.equalsIgnoreCase("Yes")){
            total *= 1.25;
        }

        System.out.println("Zone Base Charge : " + baseCharge);
        System.out.println("Heavy Fees (10%) : " + heavyCharge);
        System.out.println("Hazard Escort Fee : " + hazardFee);
        System.out.println("Priority Total: " + total);
        sc.close();
    }
}
