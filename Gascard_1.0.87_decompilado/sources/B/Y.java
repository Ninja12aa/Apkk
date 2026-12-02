package B;

import H.C0072e0;
import H.C0085l;
import H.C0101t0;
import H.Y0;
import O2.AbstractC0161a6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import u.C1737A;
import u.C1754n;
import u.RunnableC1755o;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class Y implements H.D0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f213a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f214b;

    public /* synthetic */ Y(int i6, Object obj) {
        this.f213a = i6;
        this.f214b = obj;
    }

    @Override // H.D0
    public final void a(H.G0 g02, H.E0 e02) {
        switch (this.f213a) {
            case 0:
                C0003b0 c0003b0 = (C0003b0) this.f214b;
                if (c0003b0.c() != null) {
                    G.e eVar = c0003b0.f229v;
                    eVar.getClass();
                    O2.M0.a();
                    eVar.f1032Q = true;
                    c0003b0.D(true);
                    String e5 = c0003b0.e();
                    C0072e0 c0072e0 = (C0072e0) c0003b0.f150g;
                    C0085l c0085l = c0003b0.f151h;
                    c0085l.getClass();
                    H.B0 E6 = c0003b0.E(e5, c0072e0, c0085l);
                    c0003b0.f227t = E6;
                    Object[] objArr = {E6.c()};
                    ArrayList arrayList = new ArrayList(1);
                    Object obj = objArr[0];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                    c0003b0.C(Collections.unmodifiableList(arrayList));
                    c0003b0.p();
                    G.e eVar2 = c0003b0.f229v;
                    eVar2.getClass();
                    O2.M0.a();
                    eVar2.f1032Q = false;
                    eVar2.c();
                    return;
                }
                return;
            case 1:
                t0 t0Var = (t0) this.f214b;
                if (t0Var.c() != null) {
                    t0Var.F((C0101t0) t0Var.f150g, t0Var.f151h);
                    t0Var.p();
                    return;
                }
                return;
            case 2:
                Iterator it = ((H.F0) this.f214b).f1150n.iterator();
                while (it.hasNext()) {
                    ((H.D0) it.next()).a(g02, e02);
                }
                return;
            default:
                u.f0 f0Var = (u.f0) this.f214b;
                f0Var.f13240L = f0Var.f();
                C1754n c1754n = (C1754n) f0Var.f13243X;
                if (c1754n != null) {
                    C1737A c1737a = c1754n.f13330L;
                    try {
                        if (((Boolean) AbstractC0161a6.a(new C1754n(c1737a, 4)).f5390L.get()).booleanValue()) {
                            u.f0 f0Var2 = c1737a.f13114u0;
                            H.G0 g03 = (H.G0) f0Var2.f13240L;
                            u.e0 e0Var = (u.e0) f0Var2.f13241M;
                            Object obj2 = null;
                            c1737a.f13091M.execute(new RunnableC1755o(c1737a, C1737A.x(f0Var2), g03, e0Var, obj2, Collections.singletonList(Y0.METERING_REPEATING), 2));
                            return;
                        }
                        return;
                    } catch (InterruptedException | ExecutionException e6) {
                        throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e6);
                    }
                }
                return;
        }
    }
}
