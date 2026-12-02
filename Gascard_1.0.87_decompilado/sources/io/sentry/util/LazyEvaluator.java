package io.sentry.util;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class LazyEvaluator {

    /* renamed from: b, reason: collision with root package name */
    public final f f10393b;

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f10392a = null;

    /* renamed from: c, reason: collision with root package name */
    public final AutoClosableReentrantLock f10394c = new Object();

    /* JADX WARN: Type inference failed for: r0v1, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public LazyEvaluator(f fVar) {
        this.f10393b = fVar;
    }

    public final Object a() {
        if (this.f10392a == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f10394c;
            autoClosableReentrantLock.a();
            try {
                if (this.f10392a == null) {
                    this.f10392a = this.f10393b.f();
                }
                autoClosableReentrantLock.close();
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return this.f10392a;
    }

    public final void b(Object obj) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10394c;
        autoClosableReentrantLock.a();
        try {
            this.f10392a = obj;
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
