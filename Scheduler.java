
package com.example.scheduler;

import java.time.LocalDateTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Scheduler {

    private final ScheduledExecutorService executor =
            Executors.newSingleThreadScheduledExecutor();

    public void schedule(Runnable task, long delaySeconds) {
        if (delaySeconds < 0) {
            throw new IllegalArgumentException(
                    "Delay cannot be negative.");
        }

        executor.schedule(() -> {
            System.out.println(
                    "Task started at: " + LocalDateTime.now());

            try {
                task.run();
            } finally {
                System.out.println(
                        "Task completed at: " + LocalDateTime.now());
            }
        }, delaySeconds, TimeUnit.SECONDS);

        System.out.println("Task scheduled for "
                + delaySeconds + " seconds later.");
    }

    public void shutdown() {
        executor.shutdown();
    }
}
