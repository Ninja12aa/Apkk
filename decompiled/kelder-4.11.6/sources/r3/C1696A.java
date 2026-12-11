package r3;

import com.google.android.gms.internal.measurement.G2;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: r3.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1696A extends P {

    /* renamed from: U, reason: collision with root package name */
    public final Executor f11600U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ B f11601V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f11602W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ B f11603X;

    /* renamed from: Y, reason: collision with root package name */
    public final Object f11604Y;

    public C1696A(B b2, Executor executor) {
        this.f11601V = b2;
        executor.getClass();
        this.f11600U = executor;
    }

    @Override // r3.P
    public final void a(Throwable th) {
        B b2 = this.f11601V;
        b2.f11608f0 = null;
        if (th instanceof ExecutionException) {
            b2.n(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            b2.cancel(false);
        } else {
            b2.n(th);
        }
    }

    @Override // r3.P
    public final void b(Object obj) {
        this.f11601V.f11608f0 = null;
        switch (this.f11602W) {
            case 0:
                this.f11603X.o((ListenableFuture) obj);
                break;
            default:
                this.f11603X.m(obj);
                break;
        }
    }

    @Override // r3.P
    public final boolean d() {
        return this.f11601V.isDone();
    }

    @Override // r3.P
    public final Object e() {
        switch (this.f11602W) {
            case 0:
                return ((G2) this.f11604Y).call();
            default:
                return ((Callable) this.f11604Y).call();
        }
    }

    @Override // r3.P
    public final String f() {
        switch (this.f11602W) {
            case 0:
                return ((G2) this.f11604Y).toString();
            default:
                return ((Callable) this.f11604Y).toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1696A(B b2, G2 g2, S s6) {
        this(b2, s6);
        this.f11602W = 0;
        this.f11603X = b2;
        this.f11604Y = g2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1696A(r3.B r2, java.util.concurrent.Callable r3) {
        /*
            r1 = this;
            r0 = 1
            r1.f11602W = r0
            r3.C r0 = r3.C.f11609S
            r1.f11603X = r2
            r1.<init>(r2, r0)
            r1.f11604Y = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.C1696A.<init>(r3.B, java.util.concurrent.Callable):void");
    }
}
