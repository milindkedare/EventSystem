package com.example.eventsystem.processor;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import com.example.eventsystem.queue.EventQueueManager;
import com.example.eventsystem.service.CallbackService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EventProcessingManager
{
    private final EventQueueManager queueManager;
    private final CallbackService callbackService;

    private ExecutorService emailExecutor;
    private ExecutorService smsExecutor;
    private ExecutorService pushExecutor;

    private EventWorker emailWorker;
    private EventWorker smsWorker;
    private EventWorker pushWorker;

    public EventProcessingManager(EventQueueManager queueManager,
                                  CallbackService callbackService) {
        this.queueManager = queueManager;
        this.callbackService = callbackService;
    }

    @PostConstruct
    public void startWorkers() {
        emailWorker = new EventWorker("EMAIL-WORKER",
                queueManager.getEmailQueue(), 5000L, callbackService);
        smsWorker = new EventWorker("SMS-WORKER",
                queueManager.getSmsQueue(), 3000L, callbackService);
        pushWorker = new EventWorker("PUSH-WORKER",
                queueManager.getPushQueue(), 2000L, callbackService);

        emailExecutor = Executors.newSingleThreadExecutor();
        smsExecutor = Executors.newSingleThreadExecutor();
        pushExecutor = Executors.newSingleThreadExecutor();

        emailExecutor.submit(emailWorker);
        smsExecutor.submit(smsWorker);
        pushExecutor.submit(pushWorker);
    }

    @PreDestroy
    public void shutdownWorkers() {
        // Stop workers from taking new events
        emailWorker.shutdown();
        smsWorker.shutdown();
        pushWorker.shutdown();

        emailExecutor.shutdown();
        smsExecutor.shutdown();
        pushExecutor.shutdown();
    }
}
