import java.util.Scanner;
public class EnergyModeSelector{

    public static String getSeasonName(char season) {
        if (season == 'S') {
            return "Summer";
        } else if (season == 'W') {
            return "Winter";
        }
        return "Invalid";
    }

    public static String determineMode(char season, int temp) {
        if (season == 'S') {
            if (temp > 28) {
                return "High Cool";
            } else if (temp >= 23) {
                return "Eco Cool";
            } else {
                return "Fan Only";
            }
        } else if (season == 'W') {
            if (temp < 16) {
                return "High Heat";
            } else if (temp <= 22) {
                return "Eco Heat";
            } else {
                return "Fan Only";
            }
        }
        return "Invalid Season";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char season = sc.next().toUpperCase().charAt(0);
        int temp = sc.nextInt();

        String seasonName = getSeasonName(season);
        String mode = determineMode(season, temp);

        System.out.printf("Season: " + seasonName + " | Temp: " + temp + " C -> Mode: " + mode);

        sc.close();
    }
}