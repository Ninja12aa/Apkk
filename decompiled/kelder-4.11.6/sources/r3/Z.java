package r3;

import X2.E4;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class Z extends P {

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ int f11649U = 1;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ a0 f11650V;

    /* renamed from: W, reason: collision with root package name */
    public final Object f11651W;

    public Z(a0 a0Var, Callable callable) {
        this.f11650V = a0Var;
        callable.getClass();
        this.f11651W = callable;
    }

    @Override // r3.P
    public final void a(Throwable th) {
        switch (this.f11649U) {
            case 0:
                this.f11650V.n(th);
                break;
            default:
                this.f11650V.n(th);
                break;
        }
    }

    @Override // r3.P
    public final void b(Object obj) {
        switch (this.f11649U) {
            case 0:
                this.f11650V.o((ListenableFuture) obj);
                break;
            default:
                this.f11650V.m(obj);
                break;
        }
    }

    @Override // r3.P
    public final boolean d() {
        switch (this.f11649U) {
        }
        return this.f11650V.isDone();
    }

    @Override // r3.P
    public final Object e() {
        switch (this.f11649U) {
            case 0:
                InterfaceC1720y interfaceC1720y = (InterfaceC1720y) this.f11651W;
                ListenableFuture call = interfaceC1720y.call();
                E4.e(call, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", interfaceC1720y);
                return call;
            default:
                return ((Callable) this.f11651W).call();
        }
    }

    @Override // r3.P
    public final String f() {
        switch (this.f11649U) {
            case 0:
                return ((InterfaceC1720y) this.f11651W).toString();
            default:
                return ((Callable) this.f11651W).toString();
        }
    }

    public Z(a0 a0Var, InterfaceC1720y interfaceC1720y) {
        this.f11650V = a0Var;
        this.f11651W = interfaceC1720y;
    }
}
