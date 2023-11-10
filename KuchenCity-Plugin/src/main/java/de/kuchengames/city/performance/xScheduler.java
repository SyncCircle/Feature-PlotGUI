/*
 * Copyright (c) 2023 - present | LuciferMorningstarDev <contact@lucifer-morningstar.dev>
 * Copyright (c) 2023 - present | kuchengames.de <contact@kuchengames.de>
 * Copyright (c) 2023 - present | kuchengames.de team and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package de.kuchengames.city.performance;

import de.kuchengames.city.KuchenCityPlugin;
import de.kuchengames.city.performance.concurrent.CatchingRunnable;
import io.netty.util.concurrent.DefaultThreadFactory;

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
