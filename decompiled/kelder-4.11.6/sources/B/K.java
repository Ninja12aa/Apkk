package B;

import D.C0078e0;
import D.C0080f0;
import D.C0091l;
import D.C0117y0;
import D.M0;
import D.N0;
import D.O0;
import D.P0;
import D.Q0;
import D.c1;
import X2.AbstractC0294o;
import X2.K3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import u.C1774n;
import u.C1785z;

/* loaded from: classes.dex */
public final /* synthetic */ class K implements O0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f119a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f120b;

    public /* synthetic */ K(int i5, Object obj) {
        this.f119a = i5;
        this.f120b = obj;
    }

    @Override // D.O0
    public final void a(Q0 q0) {
        switch (this.f119a) {
            case 0:
                P p6 = (P) this.f120b;
                if (p6.d() == null) {
                    return;
                }
                AbstractC0294o.a();
                N0 n02 = p6.f130t;
                if (n02 != null) {
                    n02.b();
                    p6.f130t = null;
                }
                A0 a02 = p6.f129s;
                if (a02 != null) {
                    a02.a();
                    p6.f129s = null;
                }
                p6.f125o.d();
                p6.f();
                C0078e0 c0078e0 = (C0078e0) p6.f103f;
                C0091l c0091l = p6.f104g;
                c0091l.getClass();
                M0 E5 = p6.E(c0078e0, c0091l);
                p6.f128r = E5;
                Object[] objArr = {E5.d()};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                p6.D(Collections.unmodifiableList(arrayList));
                p6.p();
                return;
            case 1:
                C0013e0 c0013e0 = (C0013e0) this.f120b;
                if (c0013e0.d() == null) {
                    return;
                }
                C.t tVar = c0013e0.f207w;
                tVar.getClass();
                AbstractC0294o.a();
                tVar.f478X = true;
                C.r rVar = tVar.f476V;
                if (rVar != null) {
                    AbstractC0294o.a();
                    if (!rVar.f465d.f5597T.isDone()) {
                        C0015f0 c0015f0 = new C0015f0("The request is aborted silently and retried.", null);
                        AbstractC0294o.a();
                        rVar.f468g = true;
                        H.b bVar = rVar.f470i;
                        Objects.requireNonNull(bVar);
                        bVar.cancel(true);
                        rVar.f466e.d(c0015f0);
                        rVar.f467f.b(null);
                        C.f fVar = rVar.f462a;
                        C.t tVar2 = rVar.f463b;
                        tVar2.getClass();
                        AbstractC0294o.a();
                        B5.a.b("TakePictureManager", "Add a new request for retrying.");
                        tVar2.f473S.addFirst(fVar);
                        tVar2.c();
                    }
                }
                c0013e0.E(true);
                String f6 = c0013e0.f();
                C0080f0 c0080f0 = (C0080f0) c0013e0.f103f;
                C0091l c0091l2 = c0013e0.f104g;
                c0091l2.getClass();
                M0 F5 = c0013e0.F(f6, c0080f0, c0091l2);
                c0013e0.f205u = F5;
                Object[] objArr2 = {F5.d()};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                c0013e0.D(Collections.unmodifiableList(arrayList2));
                c0013e0.p();
                C.t tVar3 = c0013e0.f207w;
                tVar3.getClass();
                AbstractC0294o.a();
                tVar3.f478X = false;
                tVar3.c();
                return;
            case 2:
                r0 r0Var = (r0) this.f120b;
                if (r0Var.d() == null) {
                    return;
                }
                r0Var.G((C0117y0) r0Var.f103f, r0Var.f104g);
                r0Var.p();
                return;
            case 3:
                Iterator it = ((P0) this.f120b).f963l.iterator();
                while (it.hasNext()) {
                    ((O0) it.next()).a(q0);
                }
                return;
            case 4:
                ((V.O) this.f120b).M();
                return;
            default:
                u.o0 o0Var = (u.o0) this.f120b;
                o0Var.f12062b = o0Var.d();
                C1774n c1774n = (C1774n) o0Var.f12065e;
                if (c1774n != null) {
                    C1785z c1785z = c1774n.f12056T;
                    c1785z.getClass();
                    try {
                        if (((Boolean) K3.a(new C1774n(c1785z, 0)).f5597T.get()).booleanValue()) {
                            u.o0 o0Var2 = c1785z.f12185o0;
                            Q0 q02 = (Q0) o0Var2.f12062b;
                            c1785z.f12166U.execute(new N.f(c1785z, C1785z.w(o0Var2), q02, (u.n0) o0Var2.f12063c, null, Collections.singletonList(c1.f1069X), 1));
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
