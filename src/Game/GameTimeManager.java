package Game;

import java.util.Timer;
import java.util.TimerTask;

public class GameTimeManager {
    public enum Speed {
        HOUR(1000),
        DAY(500),
        WEEK(200);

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
        start();
    }

    public Speed getCurrentSpeed() {
        return currentSpeed;
    }

    public void stop() {
        if (timer != null) timer.cancel();
    }
}
