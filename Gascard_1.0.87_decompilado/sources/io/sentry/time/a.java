package io.sentry.time;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements MonotonicTicker {

    /* renamed from: a, reason: collision with root package name */
    public static final a f10337a = new Object();

    @Override // io.sentry.time.MonotonicTicker
    public final long a() {
        return System.nanoTime();
    }
}
