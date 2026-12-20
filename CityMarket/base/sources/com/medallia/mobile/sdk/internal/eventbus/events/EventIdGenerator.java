package com.medallia.mobile.sdk.internal.eventbus.events;

import com.medallia.mobile.sdk.internal.concurrency.AndroidLockKt;
import com.medallia.mobile.sdk.internal.concurrency.Lockable;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: EventIdGenerator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/EventIdGenerator;", "", "<init>", "()V", "lock", "Lcom/medallia/mobile/sdk/internal/concurrency/Lockable;", "currentId", "", "nextId", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EventIdGenerator {
    private static int currentId;

    @NotNull
    public static final EventIdGenerator INSTANCE = new EventIdGenerator();

    @NotNull
    private static final Lockable lock = AndroidLockKt.getLock();

    private EventIdGenerator() {
    }

    public final int nextId() {
        lock.lock();
        try {
            int i10 = currentId;
            currentId = i10 + 1;
            return i10;
        } finally {
            lock.unlock();
        }
    }
}
