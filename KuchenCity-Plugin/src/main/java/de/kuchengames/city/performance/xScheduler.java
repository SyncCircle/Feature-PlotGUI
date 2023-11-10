package de.kuchengames.city.performance;

import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.performance.concurrent.CatchingRunnable;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class xScheduler {

    private final KuchenCityPlugin plugin;
    private final ScheduledExecutorService scheduledExecutorService;

    public xScheduler(KuchenCityPlugin plugin) {
        this.plugin = plugin;
        this.scheduledExecutorService = Executors.newScheduledThreadPool(4, new DefaultThreadFactory(plugin.getName() + " - Scheduler"));
    }

    public ScheduledFuture<?> asyncInterval(Runnable task, long delay, long interval) {
        return this.scheduledExecutorService.scheduleAtFixedRate(new CatchingRunnable(task), delay, interval, TimeUnit.MILLISECONDS);
    }

    public ScheduledFuture<?> asyncSchedule(Runnable task, long delay) {
        return this.scheduledExecutorService.schedule(new CatchingRunnable(task), delay, TimeUnit.MILLISECONDS);
    }

    public ScheduledFuture<?> asyncSchedule(Runnable task, long delay, TimeUnit timeUnit) {
        return this.scheduledExecutorService.schedule(new CatchingRunnable(task), delay, timeUnit);
    }

    public void async(Runnable task) {
        this.scheduledExecutorService.execute(new CatchingRunnable(task));
    }

    public void shutdown() {
        this.plugin.getServer().getConsoleSender().sendMessage("Shutting down Scheduler-Service.");
        this.scheduledExecutorService.shutdown();
    }
}
