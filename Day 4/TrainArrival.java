import java.util.Scanner;
public class TrainArrival {
    public static int calculateTotalMinutes(int hour, int minute, int duration) {
        return (hour * 60 + minute) + duration;
    }
    public static void displayArrivalTime(int totalMinutes){
        int daysAhead = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;
        
        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        if(daysAhead == 1){
            System.out.println("Arrival Time: " + arrivalHour + ":" + arrivalMinute + " (+" + daysAhead + " day)");
        } else if(daysAhead > 1){
            System.out.println("Arrival Time: " + arrivalHour + ":" + arrivalMinute + " (+" + daysAhead + " days)");
        } else {
            System.out.println("Arrival Time: " + arrivalHour + ":" + arrivalMinute);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String timeInput = sc.next();
        String[] parts = timeInput.split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);
        int duration = sc.nextInt();

        int totalMinutes = calculateTotalMinutes(hour, minute, duration);
        displayArrivalTime(totalMinutes);

        sc.close();
    }
}
