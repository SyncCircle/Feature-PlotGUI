package de.kuchengames.city.performance.concurrent;

public class CatchingRunnable implements Runnable {

    private final Runnable delegate;

    public CatchingRunnable(Runnable delegate) {
        this.delegate = delegate;
    }

    public void run() {
        try {
            this.delegate.run();
        } catch (Throwable var2) {
            var2.printStackTrace();
            throw var2;
        }
    }
}
