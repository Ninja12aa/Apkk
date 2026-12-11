package E2;

import B.C0009c0;
import D.C0102q0;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import k3.C1498k;

/* loaded from: classes.dex */
public final class A extends u {

    /* renamed from: b, reason: collision with root package name */
    public final C1498k f1309b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1310c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1311d;

    public A(int i5, C1498k c1498k) {
        super(i5);
        this.f1309b = c1498k;
    }

    @Override // E2.u
    public final C2.d[] a(n nVar) {
        switch (this.f1310c) {
            case 0:
                return (C2.d[]) ((w) this.f1311d).f1400a.f1405V;
            default:
                w wVar = (w) nVar.f1370h.get((g) this.f1311d);
                if (wVar == null) {
                    return null;
                }
                return (C2.d[]) wVar.f1400a.f1405V;
        }
    }

    @Override // E2.u
    public final boolean b(n nVar) {
        switch (this.f1310c) {
            case 0:
                return ((w) this.f1311d).f1400a.f1402S;
            default:
                w wVar = (w) nVar.f1370h.get((g) this.f1311d);
                return wVar != null && wVar.f1400a.f1402S;
        }
    }

    @Override // E2.u
    public final int c(n nVar) {
        switch (this.f1310c) {
            case 0:
                return ((w) this.f1311d).f1400a.f1403T;
            default:
                w wVar = (w) nVar.f1370h.get((g) this.f1311d);
                if (wVar != null) {
                    return wVar.f1400a.f1403T;
                }
                return -1;
        }
    }

    @Override // E2.u
    public final void d(Status status) {
        this.f1309b.c(new D2.d(status));
    }

    @Override // E2.u
    public final void e(RuntimeException runtimeException) {
        this.f1309b.c(runtimeException);
    }

    @Override // E2.u
    public final /* bridge */ /* synthetic */ void f(C0009c0 c0009c0, boolean z2) {
        int i5 = this.f1310c;
    }

    @Override // E2.u
    public final void g(n nVar) {
        try {
            k(nVar);
        } catch (DeadObjectException e6) {
            d(u.h(e6));
            throw e6;
        } catch (RemoteException e7) {
            d(u.h(e7));
        } catch (RuntimeException e8) {
            this.f1309b.c(e8);
        }
    }

    public final void k(n nVar) {
        switch (this.f1310c) {
            case 0:
                w wVar = (w) this.f1311d;
                x xVar = wVar.f1400a;
                ((i) ((C0102q0) xVar.f1406W).f1157U).v(nVar.f1366d, this.f1309b);
                g gVar = (g) ((C2.k) xVar.f1404U).f831b;
                if (gVar != null) {
                    nVar.f1370h.put(gVar, wVar);
                    break;
                }
                break;
            default:
                w wVar2 = (w) nVar.f1370h.remove((g) this.f1311d);
                if (wVar2 == null) {
                    this.f1309b.d(Boolean.FALSE);
                    break;
                } else {
                    ((i) ((C0102q0) wVar2.f1401b.f193U).f1158V).v(nVar.f1366d, this.f1309b);
                    ((C2.k) wVar2.f1400a.f1404U).f831b = null;
                    break;
                }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public A(g gVar, C1498k c1498k) {
        this(4, c1498k);
        this.f1310c = 1;
        this.f1311d = gVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public A(w wVar, C1498k c1498k) {
        this(3, c1498k);
        this.f1310c = 0;
        this.f1311d = wVar;
    }

    private final /* bridge */ /* synthetic */ void i(C0009c0 c0009c0, boolean z2) {
    }

    private final /* bridge */ /* synthetic */ void j(C0009c0 c0009c0, boolean z2) {
    }
}
