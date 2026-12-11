package r3;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* loaded from: classes.dex */
public final class a0 extends F implements RunnableFuture {

    /* renamed from: a0, reason: collision with root package name */
    public volatile P f11652a0;

    public a0(Callable callable) {
        this.f11652a0 = new Z(this, callable);
    }

    @Override // r3.r
    public final void c() {
        P p6;
        if (p() && (p6 = this.f11652a0) != null) {
            p6.c();
        }
        this.f11652a0 = null;
    }

    @Override // r3.r
    public final String k() {
        P p6 = this.f11652a0;
        if (p6 == null) {
            return super.k();
        }
        return "task=[" + p6 + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        P p6 = this.f11652a0;
        if (p6 != null) {
            p6.run();
        }
        this.f11652a0 = null;
    }
}
