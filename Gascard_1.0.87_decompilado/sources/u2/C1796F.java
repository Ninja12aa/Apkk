package u2;

import B.C0006d;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import t2.C1709e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u2.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1796F extends x {

    /* renamed from: b, reason: collision with root package name */
    public final b3.j f13494b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13495c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f13496d;

    public C1796F(int i6, b3.j jVar) {
        super(i6);
        this.f13494b = jVar;
    }

    @Override // u2.AbstractC1798H
    public final void a(Status status) {
        this.f13494b.c(new C1709e(status));
    }

    @Override // u2.AbstractC1798H
    public final void b(Exception exc) {
        this.f13494b.c(exc);
    }

    @Override // u2.AbstractC1798H
    public final void c(t tVar) {
        try {
            h(tVar);
        } catch (DeadObjectException e5) {
            a(AbstractC1798H.e(e5));
            throw e5;
        } catch (RemoteException e6) {
            a(AbstractC1798H.e(e6));
        } catch (RuntimeException e7) {
            this.f13494b.c(e7);
        }
    }

    @Override // u2.AbstractC1798H
    public final /* bridge */ /* synthetic */ void d(io.sentry.util.q qVar, boolean z3) {
        int i6 = this.f13495c;
    }

    @Override // u2.x
    public final boolean f(t tVar) {
        switch (this.f13495c) {
            case 0:
                return ((C1792B) this.f13496d).f13483a.f235H;
            default:
                C1792B c1792b = (C1792B) tVar.j.get((C1811j) this.f13496d);
                if (c1792b != null && c1792b.f13483a.f235H) {
                    return true;
                }
                return false;
        }
    }

    @Override // u2.x
    public final s2.d[] g(t tVar) {
        switch (this.f13495c) {
            case 0:
                return null;
            default:
                return null;
        }
    }

    public final void h(t tVar) {
        switch (this.f13495c) {
            case 0:
                C0006d c0006d = ((C1792B) this.f13496d).f13483a;
                ((o) c0006d.f237M).f13540a.accept(tVar.f13556f, this.f13494b);
                C1811j c1811j = (C1811j) ((l) ((C1792B) this.f13496d).f13483a.f236L).f13538c;
                if (c1811j != null) {
                    tVar.j.put(c1811j, (C1792B) this.f13496d);
                    return;
                }
                return;
            default:
                b3.j jVar = this.f13494b;
                C1792B c1792b = (C1792B) tVar.j.remove((C1811j) this.f13496d);
                if (c1792b != null) {
                    ((o) c1792b.f13484b.f7823L).f13541b.accept(tVar.f13556f, jVar);
                    l lVar = (l) c1792b.f13483a.f236L;
                    lVar.f13537b = null;
                    lVar.f13538c = null;
                    return;
                }
                jVar.d(Boolean.FALSE);
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1796F(C1811j c1811j, b3.j jVar) {
        this(4, jVar);
        this.f13495c = 1;
        this.f13496d = c1811j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1796F(C1792B c1792b, b3.j jVar) {
        this(3, jVar);
        this.f13495c = 0;
        this.f13496d = c1792b;
    }

    private final /* bridge */ /* synthetic */ void i(io.sentry.util.q qVar, boolean z3) {
    }

    private final /* bridge */ /* synthetic */ void j(io.sentry.util.q qVar, boolean z3) {
    }
}
