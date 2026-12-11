package E2;

import B.C0009c0;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import k3.C1498k;

/* loaded from: classes.dex */
public final class B extends u {

    /* renamed from: b, reason: collision with root package name */
    public final j f1312b;

    /* renamed from: c, reason: collision with root package name */
    public final C1498k f1313c;

    /* renamed from: d, reason: collision with root package name */
    public final E1.g f1314d;

    public B(int i5, j jVar, C1498k c1498k, E1.g gVar) {
        super(i5);
        this.f1313c = c1498k;
        this.f1312b = jVar;
        this.f1314d = gVar;
        if (i5 == 2 && jVar.f1351b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // E2.u
    public final C2.d[] a(n nVar) {
        return (C2.d[]) this.f1312b.f1350a;
    }

    @Override // E2.u
    public final boolean b(n nVar) {
        return this.f1312b.f1351b;
    }

    @Override // E2.u
    public final int c(n nVar) {
        return this.f1312b.f1352c;
    }

    @Override // E2.u
    public final void d(Status status) {
        C1498k c1498k = this.f1313c;
        this.f1314d.getClass();
        c1498k.c(F2.C.m(status));
    }

    @Override // E2.u
    public final void e(RuntimeException runtimeException) {
        this.f1313c.c(runtimeException);
    }

    @Override // E2.u
    public final void f(C0009c0 c0009c0, boolean z2) {
        Boolean valueOf = Boolean.valueOf(z2);
        Map map = (Map) c0009c0.f193U;
        C1498k c1498k = this.f1313c;
        map.put(c1498k, valueOf);
        c1498k.f10495a.c(new C0009c0(c0009c0, c1498k));
    }

    @Override // E2.u
    public final void g(n nVar) {
        C1498k c1498k = this.f1313c;
        try {
            j jVar = this.f1312b;
            ((i) ((j) jVar.f1353d).f1353d).v(nVar.f1366d, c1498k);
        } catch (DeadObjectException e6) {
            throw e6;
        } catch (RemoteException e7) {
            d(u.h(e7));
        } catch (RuntimeException e8) {
            c1498k.c(e8);
        }
    }
}
