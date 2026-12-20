package com.medallia.mobile.sdk.internal.eventbus;

import com.medallia.mobile.sdk.internal.concurrency.AndroidLockKt;
import com.medallia.mobile.sdk.internal.concurrency.Lockable;
import com.medallia.mobile.sdk.internal.eventbus.EventBus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventBus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rJ\u0012\u0010\u0013\u001a\u00020\u00142\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/EventBus;", "", "<init>", "()V", "STACK_MAX_EVENTS", "", "QUEUE_MAX_EVENTS", "eventsQueue", "Lkotlin/collections/ArrayDeque;", "Lcom/medallia/mobile/sdk/internal/eventbus/Event;", "eventsStack", "subscribers", "", "Lcom/medallia/mobile/sdk/internal/eventbus/Subscriber;", "stateLock", "Lcom/medallia/mobile/sdk/internal/concurrency/Lockable;", "subscribe", "Lcom/medallia/mobile/sdk/internal/eventbus/Subscription;", "subscriber", "emit", "", "event", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EventBus {
    private static final int QUEUE_MAX_EVENTS = 20;
    private static final int STACK_MAX_EVENTS = 20;

    @NotNull
    public static final EventBus INSTANCE = new EventBus();

    @NotNull
    private static final ArrayDeque<Event<?>> eventsQueue = new ArrayDeque<>();

    @NotNull
    private static final ArrayDeque<Event<?>> eventsStack = new ArrayDeque<>();

    @NotNull
    private static final List<Subscriber> subscribers = new ArrayList();

    @NotNull
    private static final Lockable stateLock = AndroidLockKt.getLock();

    private EventBus() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribe$lambda$1(Subscriber subscriber) {
        Lockable lockable = stateLock;
        lockable.lock();
        try {
            subscribers.remove(subscriber);
            Unit unit = Unit.f31176a;
        } finally {
            lockable.unlock();
        }
    }

    public final void emit(@NotNull Event<?> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Lockable lockable = stateLock;
        lockable.lock();
        try {
            ArrayDeque<Event<?>> arrayDeque = eventsQueue;
            if (arrayDeque.getF31201c() < 20) {
                arrayDeque.addLast(event);
            } else {
                ArrayDeque<Event<?>> arrayDeque2 = eventsStack;
                arrayDeque2.addFirst(event);
                if (arrayDeque2.getF31201c() > 20) {
                    arrayDeque2.removeLast();
                }
            }
            List listI0 = CollectionsKt.i0(subscribers);
            lockable.unlock();
            Iterator it = listI0.iterator();
            while (it.hasNext()) {
                ((Subscriber) it.next()).onEvent(event);
            }
        } catch (Throwable th) {
            lockable.unlock();
            throw th;
        }
    }

    @NotNull
    public final Subscription subscribe(@NotNull final Subscriber subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Lockable lockable = stateLock;
        lockable.lock();
        try {
            subscribers.add(subscriber);
            subscriber.onSubscribe(CollectionsKt.i0(eventsQueue), CollectionsKt.i0(eventsStack));
            Unit unit = Unit.f31176a;
            return new Subscription() { // from class: Z8.a
                @Override // com.medallia.mobile.sdk.internal.eventbus.Subscription
                public final void unsubscribe() {
                    EventBus.subscribe$lambda$1(subscriber);
                }
            };
        } finally {
            lockable.unlock();
        }
    }
}
