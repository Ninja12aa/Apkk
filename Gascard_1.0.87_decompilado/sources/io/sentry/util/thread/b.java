package io.sentry.util.thread;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements IThreadChecker {

    /* renamed from: a, reason: collision with root package name */
    public static final long f10421a = Thread.currentThread().getId();

    /* renamed from: b, reason: collision with root package name */
    public static final b f10422b = new Object();

    @Override // io.sentry.util.thread.IThreadChecker
    public final String a() {
        return Thread.currentThread().getName();
    }

    @Override // io.sentry.util.thread.IThreadChecker
    public final long b() {
        return Thread.currentThread().getId();
    }

    @Override // io.sentry.util.thread.IThreadChecker
    public final boolean c() {
        if (f10421a == Thread.currentThread().getId()) {
            return true;
        }
        return false;
    }
}
