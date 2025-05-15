package Game;

import java.util.Timer;
import java.util.TimerTask;

public class GameTimeManager {
    public enum Speed {
        HOUR(1000), // 1 másodpercenként tickel (játékóra)
        DAY(500),   // fél másodperc (játék nap)
        WEEK(200);  // gyorsított hét

        private final int delayMs;

        Speed(int delayMs) {
            this.delayMs = delayMs;
        }

        public int getDelayMs() {
            return delayMs;
        }
    }

    private Timer timer;
    private Speed currentSpeed = Speed.HOUR;
    private Runnable tickCallback;

    public GameTimeManager(Runnable tickCallback) {
        this.tickCallback = tickCallback;
    }

    public void start() {
        if (timer != null) timer.cancel();
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                tickCallback.run();
            }
        }, 0, currentSpeed.getDelayMs());
    }

    public void setSpeed(Speed newSpeed) {
        currentSpeed = newSpeed;
        start(); // újraindítja a timer-t
    }

    public Speed getCurrentSpeed() {
        return currentSpeed;
    }

    public void stop() {
        if (timer != null) timer.cancel();
    }
}
