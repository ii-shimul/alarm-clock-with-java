package alarmclock;

import java.time.LocalTime;
import java.awt.Toolkit;

public class AlarmClock implements Runnable {
  private final LocalTime alarmTime;

  AlarmClock(LocalTime alarmTime) {
    this.alarmTime = alarmTime;
  }

  @Override
  public void run() {
    while (LocalTime.now().isBefore(alarmTime)) {
      LocalTime now = LocalTime.now();
      System.out.printf("\r%02d:%02d:%02d", now.getHour(), now.getMinute(), now.getSecond());
    }
    Toolkit.getDefaultToolkit().beep();
  }
}
