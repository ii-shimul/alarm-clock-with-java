package alarmclock;

import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.Scanner;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class AlarmClock implements Runnable {

    private final LocalTime alarmTime;
    private final String filePath;
    private final Scanner scanner;

    AlarmClock(LocalTime alarmTime, String filePath, Scanner scanner) {
        this.alarmTime = alarmTime;
        this.filePath = filePath;
        this.scanner = scanner;
    }

    @Override
    public void run() {
        while (true) {
            LocalTime now = LocalTime.now();
            System.out.printf("\r%s", formatTime(now));

            if (now.equals(alarmTime) || (now.isAfter(alarmTime) && now.isBefore(alarmTime.plusMinutes(1)))) {
                break;
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                return;
            }
        }
        try {
            playSound();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException | InterruptedException ex) {
            System.getLogger(AlarmClock.class.getName()).log(System.Logger.Level.ERROR,
                    "Error occurred while playing alarm sound.", ex);
        }
    }

    private String formatTime(LocalTime time) {
        int hour = time.getHour() % 12;
        if (hour == 0)
            hour = 12;
        String amPm = time.getHour() >= 12 ? "PM" : "AM";
        return String.format("%02d:%02d:%02d %s", hour, time.getMinute(), time.getSecond(), amPm);
    }

    private void playSound()
            throws UnsupportedAudioFileException, IOException, LineUnavailableException, InterruptedException {
        File audioFile = new File(filePath);
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
        Clip clip = AudioSystem.getClip();
        clip.open(audioStream);
        clip.loop(Clip.LOOP_CONTINUOUSLY);
        System.out.print("\nPress ENTER to stop the alarm...");
        scanner.nextLine();
        clip.stop();
        scanner.close();
    }
}
