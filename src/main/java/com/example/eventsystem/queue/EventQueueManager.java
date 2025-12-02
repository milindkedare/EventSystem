package com.example.eventsystem.queue;

import com.example.eventsystem.model.Event;
import com.example.eventsystem.model.EventType;
import org.springframework.stereotype.Component;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
@Component
public class EventQueueManager
{
    private final BlockingQueue<Event> emailQueue = new LinkedBlockingQueue<>();
    private final BlockingQueue<Event> smsQueue = new LinkedBlockingQueue<>();
    private final BlockingQueue<Event> pushQueue = new LinkedBlockingQueue<>();

    public void submit(Event event) {
        if (event.getEventType() == EventType.EMAIL) {
            emailQueue.add(event);
        } else if (event.getEventType() == EventType.SMS) {
            smsQueue.add(event);
        } else if (event.getEventType() == EventType.PUSH) {
            pushQueue.add(event);
        } else {
            throw new IllegalArgumentException("Unsupported event type: " + event.getEventType());
        }
    }

    public BlockingQueue<Event> getEmailQueue() {
        return emailQueue;
    }

    public BlockingQueue<Event> getSmsQueue() {
        return smsQueue;
    }

    public BlockingQueue<Event> getPushQueue() {
        return pushQueue;
    }
}
