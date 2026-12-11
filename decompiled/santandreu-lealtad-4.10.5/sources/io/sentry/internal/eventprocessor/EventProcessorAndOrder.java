package io.sentry.internal.eventprocessor;

import io.sentry.EventProcessor;

/* loaded from: classes4.dex */
public final class EventProcessorAndOrder implements Comparable<EventProcessorAndOrder> {
    private final EventProcessor eventProcessor;
    private final long order;

    public EventProcessorAndOrder(EventProcessor eventProcessor, Long l) {
        this.eventProcessor = eventProcessor;
        if (l == null) {
            this.order = System.nanoTime();
        } else {
            this.order = l.longValue();
        }
    }

    public EventProcessor getEventProcessor() {
        return this.eventProcessor;
    }

    public Long getOrder() {
        return Long.valueOf(this.order);
    }

    @Override // java.lang.Comparable
    public int compareTo(EventProcessorAndOrder eventProcessorAndOrder) {
        return Long.compare(this.order, eventProcessorAndOrder.order);
    }
}
