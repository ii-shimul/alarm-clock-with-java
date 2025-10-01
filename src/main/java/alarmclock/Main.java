package alarmclock;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
        LocalTime alarmTime = null;

        String filePath = "/home/bax/NetBeansProjects/AlarmClock/src/main/java/alarmclock/alarmSound.wav";

        while (alarmTime == null) {
            try {
                System.out.print("Enter an alarm time (hh:mm AM/PM): ");
                String inputTime = scanner.nextLine();

                alarmTime = LocalTime.parse(inputTime, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid time format.");
            }
        }
        AlarmClock alarmClock = new AlarmClock(alarmTime, filePath);
        Thread alarmThread = new Thread(alarmClock);
        alarmThread.start();

        scanner.close();
    }
}
