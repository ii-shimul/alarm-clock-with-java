package alarmclock;

import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class AlarmClock implements Runnable {

    private final LocalTime alarmTime;
    private final String filePath;

    AlarmClock(LocalTime alarmTime, String filePath) {
        this.alarmTime = alarmTime;
        this.filePath = filePath;
    }

    @Override
    public void run() {
        while (true) {
            try {
                LocalTime now = LocalTime.now();
                int hour = now.getHour() % 12;
                if (hour == 0)
                    hour = 12; // 0 should be displayed as 12 in 12-hour format
                String amPm = now.getHour() >= 12 ? "PM" : "AM";
                System.out.printf("\r%02d:%02d:%02d %s", hour, now.getMinute(), now.getSecond(), amPm);

                if (now.equals(alarmTime) || (now.isAfter(alarmTime) && now.isBefore(alarmTime.plusMinutes(1)))) {
                    break;
                }

                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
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

    private void playSound()
            throws UnsupportedAudioFileException, IOException, LineUnavailableException, InterruptedException {
        File audioFile = new File(filePath);
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
        Clip clip = AudioSystem.getClip();
        clip.open(audioStream);
        clip.start();

        Thread.sleep(5000);
    }
}
