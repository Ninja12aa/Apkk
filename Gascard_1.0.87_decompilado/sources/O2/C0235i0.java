package O2;

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0235i0 implements InterfaceFutureC0275m0 {

    /* renamed from: H, reason: collision with root package name */
    public final Float f2947H;

    static {
        new C0265l0(C0235i0.class);
    }

    public C0235i0(Float f2) {
        this.f2947H = f2;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f2947H;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f2947H.toString() + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f2947H;
    }
}
