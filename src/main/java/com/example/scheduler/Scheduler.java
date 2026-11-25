
package com.example.scheduler;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Scheduler {

    private final ScheduledExecutorService executor =
            Executors.newScheduledThreadPool(2);

    public void schedule(Runnable task, long delaySeconds) {
        if (delaySeconds < 0) {
            throw new IllegalArgumentException(
                    "Delay cannot be negative.");
        }

        executor.schedule(() -> {
            System.out.println(
                    "Task started at: " + java.time.LocalDateTime.now());

            task.run();

            System.out.println(
                    "Task completed at: " + java.time.LocalDateTime.now());
        }, delaySeconds, TimeUnit.SECONDS);

        System.out.println("Task scheduled for " + delaySeconds
                + " seconds later.");
    }

    public void shutdown() {
        executor.shutdown();
    }
}
