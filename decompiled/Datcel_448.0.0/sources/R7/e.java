package R7;

import I.RunnableC0054c;
import Q7.A;
import Q7.B;
import Q7.C0231j;
import Q7.C0234m;
import Q7.E0;
import Q7.InterfaceC0226g0;
import Q7.J;
import Q7.M;
import Q7.O;
import Q7.w0;
import V7.o;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import u7.AbstractC1330t;
import z7.k;

/* loaded from: classes.dex */
public final class e extends A implements J {

    /* renamed from: c, reason: collision with root package name */
    public final Handler f5850c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f5851d;

    /* renamed from: e, reason: collision with root package name */
    public final e f5852e;

    public e(Handler handler, boolean z8) {
        this.f5850c = handler;
        this.f5851d = z8;
        this.f5852e = z8 ? this : new e(handler, true);
    }

    @Override // Q7.J
    public final void a(long j9, C0234m c0234m) {
        RunnableC0054c runnableC0054c = new RunnableC0054c(7, c0234m, this);
        if (j9 > 4611686018427387903L) {
            j9 = 4611686018427387903L;
        }
        if (!this.f5850c.postDelayed(runnableC0054c, j9)) {
            e(c0234m.f5583e, runnableC0054c);
            return;
        }
        d dVar = new d(0, this, runnableC0054c);
        c0234m.getClass();
        c0234m.t(new C0231j(dVar, 1));
    }

    @Override // Q7.J
    public final O b(long j9, final E0 e02, k kVar) {
        if (j9 > 4611686018427387903L) {
            j9 = 4611686018427387903L;
        }
        if (this.f5850c.postDelayed(e02, j9)) {
            return new O() { // from class: R7.c
                @Override // Q7.O
                public final void a() {
                    e.this.f5850c.removeCallbacks(e02);
                }
            };
        }
        e(kVar, e02);
        return w0.f5617a;
    }

    @Override // Q7.A
    public final void c(k kVar, Runnable runnable) {
        if (this.f5850c.post(runnable)) {
            return;
        }
        e(kVar, runnable);
    }

    @Override // Q7.A
    public final boolean d() {
        return (this.f5851d && kotlin.jvm.internal.k.a(Looper.myLooper(), this.f5850c.getLooper())) ? false : true;
    }

    public final void e(k kVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) kVar.get(B.f5504b);
        if (interfaceC0226g0 != null) {
            interfaceC0226g0.cancel(cancellationException);
        }
        M.f5530b.c(kVar, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return eVar.f5850c == this.f5850c && eVar.f5851d == this.f5851d;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f5850c) ^ (this.f5851d ? 1231 : 1237);
    }

    @Override // Q7.A
    public final String toString() {
        e eVar;
        String str;
        X7.e eVar2 = M.f5529a;
        e eVar3 = o.f7148a;
        if (this == eVar3) {
            str = "Dispatchers.Main";
        } else {
            try {
                eVar = eVar3.f5852e;
            } catch (UnsupportedOperationException unused) {
                eVar = null;
            }
            str = this == eVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.f5850c.toString();
        return this.f5851d ? AbstractC1330t.c(handler, ".immediate") : handler;
    }
}
