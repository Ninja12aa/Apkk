package d5;

import B.AbstractC0020i;
import I4.k;
import V.J;
import android.os.Handler;
import android.os.Looper;
import c5.C0751e;
import c5.C0754h;
import c5.C0764s;
import c5.E;
import c5.InterfaceC0771z;
import c5.U;
import c5.r;
import h5.o;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class d extends r implements InterfaceC0771z {

    /* renamed from: U, reason: collision with root package name */
    public final Handler f8454U;

    /* renamed from: V, reason: collision with root package name */
    public final boolean f8455V;

    /* renamed from: W, reason: collision with root package name */
    public final d f8456W;

    public d(Handler handler, boolean z2) {
        this.f8454U = handler;
        this.f8455V = z2;
        this.f8456W = z2 ? this : new d(handler, true);
    }

    @Override // c5.InterfaceC0771z
    public final void d(long j, C0754h c0754h) {
        J j6 = new J(29, c0754h, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (!this.f8454U.postDelayed(j6, j)) {
            z(c0754h.f6613W, j6);
            return;
        }
        c cVar = new c(0, this, j6);
        c0754h.getClass();
        c0754h.t(new C0751e(1, cVar));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.f8454U == this.f8454U && dVar.f8455V == this.f8455V;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f8454U) ^ (this.f8455V ? 1231 : 1237);
    }

    @Override // c5.r
    public final String toString() {
        d dVar;
        String str;
        j5.e eVar = E.f6563a;
        d dVar2 = o.f9947a;
        if (this == dVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = dVar2.f8456W;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            str = this == dVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.f8454U.toString();
        return this.f8455V ? AbstractC0020i.i(handler, ".immediate") : handler;
    }

    @Override // c5.r
    public final void w(k kVar, Runnable runnable) {
        if (this.f8454U.post(runnable)) {
            return;
        }
        z(kVar, runnable);
    }

    @Override // c5.r
    public final boolean x(k kVar) {
        return (this.f8455V && l.a(Looper.myLooper(), this.f8454U.getLooper())) ? false : true;
    }

    public final void z(k kVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        U u3 = (U) kVar.f(C0764s.f6636T);
        if (u3 != null) {
            u3.c(cancellationException);
        }
        j5.e eVar = E.f6563a;
        j5.d.f10381U.w(kVar, runnable);
    }
}
