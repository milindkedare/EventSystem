package com.example.eventsystem.processor;
import com.example.eventsystem.model.Event;
import com.example.eventsystem.model.EventStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.eventsystem.service.CallbackService;

import java.time.Instant;
import java.util.Random;
import java.util.concurrent.BlockingQueue;

public class EventWorker implements Runnable
{
    private static final Logger log = LoggerFactory.getLogger(EventWorker.class);

    private final String name;
    private final BlockingQueue<Event> queue;
    private final long processingDelayMillis;
    private final CallbackService callbackService;
    private final Random random = new Random();
    private volatile boolean running = true;

    public EventWorker(String name,
                       BlockingQueue<Event> queue,
                       long processingDelayMillis,
                       CallbackService callbackService) {
        this.name = name;
        this.queue = queue;
        this.processingDelayMillis = processingDelayMillis;
        this.callbackService = callbackService;
    }

    public void shutdown() {
        running = false;
    }

    @Override
    public void run() {
        log.info("Worker {} started", name);
        while (running || !queue.isEmpty()) {
            try {
                Event event = queue.take(); // FIFO
                log.info("Worker {} processing event {}", name, event.getEventId());

                // Simulate processing time
                Thread.sleep(processingDelayMillis);

                // 10% random failure
                boolean fail = random.nextDouble() < 0.10;

                event.setProcessedAt(Instant.now());

                if (fail) {
                    event.setStatus(EventStatus.FAILED);
                    event.setErrorMessage("Simulated processing failure");
                    log.warn("Worker {} failed event {}", name, event.getEventId());
                } else {
                    event.setStatus(EventStatus.COMPLETED);
                    log.info("Worker {} completed event {}", name, event.getEventId());
                }

                // Send callback
                callbackService.sendCallback(event);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log.info("Worker {} interrupted", name);
            } catch (Exception ex) {
                log.error("Worker {} encountered error: {}", name, ex.getMessage());
            }
        }
        log.info("Worker {} stopped", name);
    }
}
