package com.codex.bobbob;

/** Shared animation clock that freezes cleanly while paused. */
public final class Playback {
    private long previous;
    private double seconds;
    private boolean paused;

    public double advance(long now, boolean pause) {
        if (!pause && !paused && previous != 0)
            seconds += Math.max(0, now - previous) * 1e-9;
        previous = now;
        paused = pause;
        return seconds %= Motion.LENGTH;
    }
}
