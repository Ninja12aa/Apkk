package V;

import B.InterfaceC0026n;
import B.n0;
import G5.i;
import H.B;
import H.C;
import L.g;
import U1.y;
import android.util.Range;
import androidx.lifecycle.EnumC0716n;
import androidx.lifecycle.EnumC0717o;
import androidx.lifecycle.F;
import androidx.lifecycle.InterfaceC0721t;
import androidx.lifecycle.InterfaceC0722u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o4.C1501b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements InterfaceC0721t, InterfaceC0026n {

    /* renamed from: L, reason: collision with root package name */
    public final InterfaceC0722u f4539L;

    /* renamed from: M, reason: collision with root package name */
    public final g f4540M;

    /* renamed from: H, reason: collision with root package name */
    public final Object f4538H = new Object();

    /* renamed from: Q, reason: collision with root package name */
    public boolean f4541Q = false;

    /* renamed from: X, reason: collision with root package name */
    public n0 f4542X = null;

    public b(InterfaceC0722u interfaceC0722u, g gVar) {
        this.f4539L = interfaceC0722u;
        this.f4540M = gVar;
        if (interfaceC0722u.a().f6056c.a(EnumC0717o.STARTED)) {
            gVar.o();
        } else {
            gVar.t();
        }
        interfaceC0722u.a().a(this);
    }

    @Override // B.InterfaceC0026n
    public final C a() {
        return this.f4540M.f1713H.f1280L;
    }

    public final void c(n0 n0Var) {
        synchronized (this.f4538H) {
            try {
                n0 n0Var2 = this.f4542X;
                if (n0Var2 == null) {
                    this.f4542X = n0Var;
                } else if (n0Var.f272a) {
                    if (n0Var2.f272a) {
                        ArrayList arrayList = new ArrayList((List) this.f4542X.f275d);
                        arrayList.addAll((List) n0Var.f275d);
                        this.f4542X = new n0(arrayList, (List) n0Var.f273b);
                    } else {
                        throw new IllegalStateException("Cannot bind use cases when a SessionConfig is already bound to this LifecycleOwner. Please unbind first");
                    }
                } else if (!n0Var2.f272a) {
                    this.f4542X = n0Var;
                    g gVar = this.f4540M;
                    gVar.A((ArrayList) gVar.x());
                } else {
                    throw new IllegalStateException("Cannot bind the SessionConfig when use cases are bound to this LifecycleOwner already. Please unbind first");
                }
                synchronized (this.f4540M.f1723d0) {
                }
                g gVar2 = this.f4540M;
                List list = (List) n0Var.f273b;
                synchronized (gVar2.f1723d0) {
                    gVar2.f1720a0 = list;
                }
                synchronized (this.f4540M.f1723d0) {
                }
                g gVar3 = this.f4540M;
                Range range = (Range) n0Var.f276e;
                synchronized (gVar3.f1723d0) {
                    gVar3.f1721b0 = range;
                }
                C a6 = a();
                i.f("cameraInfoInternal", a6);
                D.c B6 = C1501b.B(n0Var, a6);
                ((J.c) n0Var.f279h).execute(new y(B6, 1, n0Var));
                this.f4540M.c((List) n0Var.f275d, B6);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final B e() {
        return this.f4540M.f1713H.f1281M;
    }

    public final InterfaceC0722u i() {
        InterfaceC0722u interfaceC0722u;
        synchronized (this.f4538H) {
            interfaceC0722u = this.f4539L;
        }
        return interfaceC0722u;
    }

    @F(EnumC0716n.ON_DESTROY)
    public void onDestroy(InterfaceC0722u interfaceC0722u) {
        synchronized (this.f4538H) {
            g gVar = this.f4540M;
            gVar.A((ArrayList) gVar.x());
        }
    }

    @F(EnumC0716n.ON_PAUSE)
    public void onPause(InterfaceC0722u interfaceC0722u) {
        this.f4540M.f1713H.d(false);
    }

    @F(EnumC0716n.ON_RESUME)
    public void onResume(InterfaceC0722u interfaceC0722u) {
        this.f4540M.f1713H.d(true);
    }

    @F(EnumC0716n.ON_START)
    public void onStart(InterfaceC0722u interfaceC0722u) {
        synchronized (this.f4538H) {
            try {
                if (!this.f4541Q) {
                    this.f4540M.o();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @F(EnumC0716n.ON_STOP)
    public void onStop(InterfaceC0722u interfaceC0722u) {
        synchronized (this.f4538H) {
            try {
                if (!this.f4541Q) {
                    this.f4540M.t();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List q() {
        List unmodifiableList;
        synchronized (this.f4538H) {
            unmodifiableList = Collections.unmodifiableList(this.f4540M.x());
        }
        return unmodifiableList;
    }

    public final void r() {
        synchronized (this.f4538H) {
            try {
                if (this.f4541Q) {
                    return;
                }
                onStop(this.f4539L);
                this.f4541Q = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s() {
        synchronized (this.f4538H) {
            g gVar = this.f4540M;
            gVar.A((ArrayList) gVar.x());
            this.f4542X = null;
        }
    }

    public final void t() {
        synchronized (this.f4538H) {
            try {
                if (!this.f4541Q) {
                    return;
                }
                this.f4541Q = false;
                if (this.f4539L.a().f6056c.a(EnumC0717o.STARTED)) {
                    onStart(this.f4539L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
