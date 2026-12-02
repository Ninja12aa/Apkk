package io.sentry.internal.eventprocessor;

import io.sentry.EventProcessor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements Comparable {

    /* renamed from: H, reason: collision with root package name */
    public final EventProcessor f9935H;

    /* renamed from: L, reason: collision with root package name */
    public final long f9936L;

    public a(EventProcessor eventProcessor, Long l4) {
        this.f9935H = eventProcessor;
        if (l4 == null) {
            this.f9936L = System.nanoTime();
        } else {
            this.f9936L = l4.longValue();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f9936L, ((a) obj).f9936L);
    }
}
