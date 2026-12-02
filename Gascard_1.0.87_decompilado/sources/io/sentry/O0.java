package io.sentry;

import io.sentry.util.AutoClosableReentrantLock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class O0 {

    /* renamed from: d, reason: collision with root package name */
    public static final O0 f8599d = new O0();

    /* renamed from: a, reason: collision with root package name */
    public boolean f8600a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f8601b;

    /* renamed from: c, reason: collision with root package name */
    public final AutoClosableReentrantLock f8602c = new Object();

    public final void a(boolean z3) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8602c;
        autoClosableReentrantLock.a();
        try {
            if (!this.f8600a) {
                this.f8601b = Boolean.valueOf(z3);
                this.f8600a = true;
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
}
