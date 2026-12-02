package Q5;

import B.AbstractC0025m0;
import G5.i;
import P5.A;
import P5.C0598s;
import P5.E;
import P5.S;
import P5.r;
import U5.o;
import W5.e;
import W5.f;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import v5.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends r implements A {

    /* renamed from: M, reason: collision with root package name */
    public final Handler f3876M;

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f3877Q;

    /* renamed from: X, reason: collision with root package name */
    public final c f3878X;

    public c(Handler handler, boolean z3) {
        c cVar;
        this.f3876M = handler;
        this.f3877Q = z3;
        if (z3) {
            cVar = this;
        } else {
            cVar = new c(handler, true);
        }
        this.f3878X = cVar;
    }

    @Override // P5.r
    public final void N(j jVar, Runnable runnable) {
        if (!this.f3876M.post(runnable)) {
            CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
            S s6 = (S) jVar.c(C0598s.f3816L);
            if (s6 != null) {
                s6.b(cancellationException);
            }
            f fVar = E.f3751a;
            e.f5007M.N(jVar, runnable);
        }
    }

    @Override // P5.r
    public final boolean P(j jVar) {
        if (this.f3877Q && i.a(Looper.myLooper(), this.f3876M.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (cVar.f3876M == this.f3876M && cVar.f3877Q == this.f3877Q) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int identityHashCode = System.identityHashCode(this.f3876M);
        if (this.f3877Q) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return identityHashCode ^ i6;
    }

    @Override // P5.r
    public final String toString() {
        c cVar;
        String str;
        f fVar = E.f3751a;
        c cVar2 = o.f4526a;
        if (this == cVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = cVar2.f3878X;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            if (this == cVar) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.f3876M.toString();
            if (this.f3877Q) {
                return AbstractC0025m0.l(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
