package g3;

import e3.s0;
import e3.t0;
import g3.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import q3.b;

/* loaded from: classes.dex */
class l implements q {

    /* renamed from: a, reason: collision with root package name */
    private final n f28046a;

    public l(t3.b bVar) {
        String l10 = bVar.l("@exprDataType");
        n c10 = s.c(l10);
        this.f28046a = c10;
        q.a aVar = c10.f28050a;
        if (aVar == q.a.SDT || aVar == q.a.COLLECTION || aVar == q.a.BC || aVar == q.a.BC_LEVEL) {
            return;
        }
        throw new IllegalArgumentException("Unexpected @exprDataType in constructor expression: " + l10);
    }

    @Override // g3.q
    public void C(HashMap hashMap) {
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        t0 f10;
        n nVar = this.f28046a;
        q.a aVar = nVar.f28050a;
        q.a aVar2 = q.a.SDT;
        if (aVar != aVar2) {
            q.a aVar3 = q.a.BC;
            if (aVar == aVar3) {
                return q.b.r(r3.d.c(nVar.f28052c));
            }
            if (aVar == q.a.BC_LEVEL) {
                b.a aVar4 = q3.b.f32907i;
                String b10 = aVar4.b(nVar.f28052c);
                String a10 = aVar4.a(this.f28046a.f28052c);
                if (x3.v.d(b10) && x3.v.d(a10)) {
                    return q.b.s(r3.d.d(b10, a10));
                }
                throw new IllegalArgumentException(String.format("Invalid definition for BC '%s'.", this.f28046a.f28052c));
            }
            if (aVar != q.a.COLLECTION) {
                throw new IllegalArgumentException(String.format("Unexpected mType in constructor expression: '%s'.", this.f28046a));
            }
            n nVar2 = nVar.f28051b;
            if (nVar2 != null) {
                if (nVar2.f28050a.e()) {
                    return q.b.u(new r3.l(this.f28046a.f28051b.f28050a));
                }
                q.a aVar5 = this.f28046a.f28051b.f28050a;
                if (aVar5 == aVar2) {
                    s0 v10 = u3.g0.f34456a.getDefinition().v(this.f28046a.f28051b.f28052c);
                    if (v10 != null) {
                        r3.f fVar = new r3.f(v10.i());
                        fVar.H(aVar2);
                        return q.b.u(fVar);
                    }
                } else if (aVar5 == aVar3 && (f10 = u3.g0.f34456a.getDefinition().f(this.f28046a.f28051b.f28052c)) != null) {
                    r3.f fVar2 = new r3.f(f10);
                    fVar2.H(aVar3);
                    return q.b.u(fVar2);
                }
            }
            return q.b.u(new r3.f());
        }
        s0 v11 = u3.g0.f34456a.getDefinition().v(this.f28046a.f28052c);
        if (v11 != null) {
            if (v11.d()) {
                r3.f fVar3 = new r3.f(v11.i());
                fVar3.H(aVar2);
                return q.b.u(fVar3);
            }
            r3.b f11 = r3.d.f(v11.i());
            f11.initialize();
            return q.b.F(f11);
        }
        ArrayList arrayList = new ArrayList();
        String str = this.f28046a.f28052c;
        while (true) {
            int lastIndexOf = str.lastIndexOf(".");
            if (lastIndexOf == -1) {
                throw new IllegalArgumentException(String.format("SDT definition for '%s' is missing.", this.f28046a.f28052c));
            }
            arrayList.add(0, str.substring(lastIndexOf + 1));
            str = str.substring(0, lastIndexOf);
            s0 v12 = u3.g0.f34456a.getDefinition().v(str);
            if (v12 != null) {
                e3.j0 P0 = v12.P0();
                Iterator it = arrayList.iterator();
                while (it.hasNext() && (P0 = P0.p1((String) it.next())) != null) {
                }
                if (P0 != null) {
                    r3.b g10 = r3.d.g(v12.i(), P0);
                    g10.initialize();
                    return q.b.F(g10);
                }
            }
        }
    }

    @Override // g3.q
    public boolean U0() {
        return false;
    }
}
