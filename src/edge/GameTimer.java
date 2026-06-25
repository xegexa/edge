package edge;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

/**
 * Drives the main game loop with a one-shot {@link javax.swing.Timer} chain: each tick runs
 * {@link c#tickFrame()}, which schedules the next delay.
 */
final class GameTimer {

    private final c canvas;
    private Timer timer;

    GameTimer(c canvas) {
        this.canvas = canvas;
    }

    void start() {
        scheduleNext(0L);
    }

    void scheduleNext(long delayMs) {
        if (timer != null) {
            timer.stop();
        }
        int delay = (int) Math.min(Math.max(delayMs, 0L), Integer.MAX_VALUE);
        timer = new Timer(delay, new GameTick(canvas));
        timer.setRepeats(false);
        timer.start();
    }

    void stop() {
        if (timer != null) {
            timer.stop();
            timer = null;
        }
    }

    static long computeFrameDelayMs(
            boolean edgeConfigB,
            int configSleepMs,
            boolean skipRepaint,
            long workMs,
            int frameBudgetMs) {
        if (edgeConfigB) {
            return configSleepMs;
        } else if (!skipRepaint && workMs <= frameBudgetMs) {
            return frameBudgetMs - workMs;
        } else if (!skipRepaint) {
            return 1L;
        } else {
            return 0L;
        }
    }

    private static final class GameTick implements ActionListener {
        private final c canvas;

        GameTick(c canvas) {
            this.canvas = canvas;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            canvas.tickFrame();
        }
    }
}
