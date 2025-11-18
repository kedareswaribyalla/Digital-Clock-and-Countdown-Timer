import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ClockTimer {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== DIGITAL CLOCK / COUNTDOWN TIMER ===");
            System.out.println("1. Digital Clock");
            System.out.println("2. Countdown Timer");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                runDigitalClock();
            } else if (choice == 2) {
                runCountdownTimer();
            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }

    // Digital Clock
    public static void runDigitalClock() throws InterruptedException {
        System.out.println("\n--- DIGITAL CLOCK RUNNING ---");
        System.out.println("Press CTRL + C to stop.\n");

        DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm:ss");

        while (true) {
            LocalTime now = LocalTime.now();
            System.out.print("\rCurrent Time: " + now.format(format));
            Thread.sleep(1000);  // update every second
        }
    }

    // Countdown Timer
    public static void runCountdownTimer() throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter countdown time in seconds: ");
        int seconds = sc.nextInt();

        System.out.println("\n--- COUNTDOWN STARTED ---");

        while (seconds >= 0) {
            System.out.print("\rTime Left: " + seconds + " sec ");
            Thread.sleep(1000);
            seconds--;
        }

        System.out.println("\n\n Timer Completed!");
    }
}

