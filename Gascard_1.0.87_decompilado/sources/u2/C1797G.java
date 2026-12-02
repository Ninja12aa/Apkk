package u2;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u2.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1797G extends x {

    /* renamed from: b, reason: collision with root package name */
    public final V4.D f13497b;

    /* renamed from: c, reason: collision with root package name */
    public final b3.j f13498c;

    /* renamed from: d, reason: collision with root package name */
    public final C1802a f13499d;

    public C1797G(int i6, V4.D d6, b3.j jVar, C1802a c1802a) {
        super(i6);
        this.f13498c = jVar;
        this.f13497b = d6;
        this.f13499d = c1802a;
        if (i6 == 2 && d6.f4674a) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // u2.AbstractC1798H
    public final void a(Status status) {
        this.f13499d.getClass();
        this.f13498c.c(v2.v.l(status));
    }

    @Override // u2.AbstractC1798H
    public final void b(Exception exc) {
        this.f13498c.c(exc);
    }

    @Override // u2.AbstractC1798H
    public final void c(t tVar) {
        b3.j jVar = this.f13498c;
        try {
            V4.D d6 = this.f13497b;
            ((p) ((V4.D) d6.f4677d).f4676c).accept(tVar.f13556f, jVar);
        } catch (DeadObjectException e5) {
            throw e5;
        } catch (RemoteException e6) {
            a(AbstractC1798H.e(e6));
        } catch (RuntimeException e7) {
            jVar.c(e7);
        }
    }

    @Override // u2.AbstractC1798H
    public final void d(io.sentry.util.q qVar, boolean z3) {
        Boolean valueOf = Boolean.valueOf(z3);
        Map map = (Map) qVar.f10418M;
        b3.j jVar = this.f13498c;
        map.put(jVar, valueOf);
        jVar.f6233a.h(new io.sentry.util.q(qVar, jVar, 15, false));
    }

    @Override // u2.x
    public final boolean f(t tVar) {
        return this.f13497b.f4674a;
    }

    @Override // u2.x
    public final s2.d[] g(t tVar) {
        return (s2.d[]) this.f13497b.f4676c;
    }
}
