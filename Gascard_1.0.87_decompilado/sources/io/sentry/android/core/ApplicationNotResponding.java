package io.sentry.android.core;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
final class ApplicationNotResponding extends RuntimeException {

    /* renamed from: H, reason: collision with root package name */
    public final Thread f8863H;

    public ApplicationNotResponding(String str) {
        super(str);
        this.f8863H = null;
    }

    public ApplicationNotResponding(String str, Thread thread) {
        super(str);
        io.sentry.util.a.s("Thread must be provided.", thread);
        this.f8863H = thread;
        setStackTrace(thread.getStackTrace());
    }
}
