package A;

import O2.AbstractC0161a6;
import u.C1737A;
import u.C1746f;
import u.C1752l;
import u.EnumC1763x;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f2H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ boolean f3L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f4M;

    public /* synthetic */ b(Object obj, boolean z3, int i6) {
        this.f2H = i6;
        this.f4M = obj;
        this.f3L = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2H) {
            case 0:
                e eVar = (e) this.f4M;
                boolean z3 = this.f3L;
                if (eVar.f10a != z3) {
                    eVar.f10a = z3;
                    if (z3) {
                        if (eVar.f11b) {
                            C1752l c1752l = eVar.f12c;
                            c1752l.getClass();
                            K.i.d(AbstractC0161a6.a(new C1746f(c1752l, 0))).a(new d(0, eVar), eVar.f13d);
                            eVar.f11b = false;
                            return;
                        }
                        return;
                    }
                    Exception exc = new Exception("The camera control has became inactive.");
                    a0.i iVar = eVar.f16g;
                    if (iVar != null) {
                        iVar.b(exc);
                        eVar.f16g = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                C1737A c1737a = (C1737A) this.f4M;
                boolean z4 = this.f3L;
                c1737a.f13084A0 = z4;
                if (z4) {
                    if (c1737a.f13093X == EnumC1763x.PENDING_OPEN || c1737a.f13093X == EnumC1763x.OPENING_WITH_ERROR) {
                        c1737a.I(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
