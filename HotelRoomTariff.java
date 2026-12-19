import java.util.*;
public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char room = sc.next().toUpperCase().charAt(0);
        int nights = sc.nextInt();
        String peakSeason = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        double baseRate = 0.0;
        switch (room) {
            case 'S':
                baseRate = 2500.0;
                break;
            case 'D':
                baseRate = 4000.0;
                break;
            case 'U':
                baseRate = 7000.0;
                break;
        }

        double nightlyRate = baseRate;
        if (peakSeason.equalsIgnoreCase("Yes")) {
            nightlyRate += baseRate * 0.25;
        }
        if (weekend.equalsIgnoreCase("Yes")) {
            nightlyRate += 500.0;
        }
        if (breakfast.equalsIgnoreCase("Yes")) {
            nightlyRate += 350.0;
        }

        double total = nightlyRate * nights;

        System.out.println("Nightly Rate : Rs " + nightlyRate);
        System.out.println(nights + "-Night Total: Rs " + total);

        sc.close();
    }
}
