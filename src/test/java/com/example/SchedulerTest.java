
package com.example;

import com.example.scheduler.Scheduler;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.*;

class SchedulerTest {

    @Test
    void testDelayedExecution() throws InterruptedException {
        Scheduler scheduler = new Scheduler();

        try {
            CountDownLatch latch = new CountDownLatch(1);
            long startTime = System.nanoTime();

            scheduler.schedule(latch::countDown, 2);

            assertTrue(
                latch.await(4, TimeUnit.SECONDS),
                "Task should execute within 4 seconds"
            );

            long elapsed = TimeUnit.NANOSECONDS.toMillis(
                System.nanoTime() - startTime
            );

            assertTrue(
                elapsed >= 2000,
                "Task should not execute before 2 seconds"
            );
        } finally {
            scheduler.shutdown();
        }
    }

    @Test
    void testConcurrentTasksDoNotOverlap()
            throws InterruptedException {

        Scheduler scheduler = new Scheduler();

        try {
            AtomicInteger runningTasks = new AtomicInteger(0);
            AtomicBoolean overlapDetected = new AtomicBoolean(false);
            CountDownLatch latch = new CountDownLatch(2);

            Runnable task = () -> {
                int running = runningTasks.incrementAndGet();

                if (running > 1) {
                    overlapDetected.set(true);
                }

                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    runningTasks.decrementAndGet();
                    latch.countDown();
                }
            };

            scheduler.schedule(task, 0);
            scheduler.schedule(task, 0);

            assertTrue(
                latch.await(3, TimeUnit.SECONDS),
                "Both tasks should complete"
            );

            assertFalse(
                overlapDetected.get(),
                "Tasks should not overlap"
            );
        } finally {
            scheduler.shutdown();
        }
    }

    @Test
    void testNegativeDelay() {
        Scheduler scheduler = new Scheduler();

        try {
            assertThrows(
                IllegalArgumentException.class,
                () -> scheduler.schedule(() -> {}, -1)
            );
        } finally {
            scheduler.shutdown();
        }
    }
}
