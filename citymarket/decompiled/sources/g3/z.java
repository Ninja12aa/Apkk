package g3;

import e3.x0;
import g3.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
class z implements q {

    /* renamed from: a, reason: collision with root package name */
    private final String f28107a;

    /* renamed from: b, reason: collision with root package name */
    private final List f28108b;

    public z(t3.b bVar) {
        this.f28107a = bVar.getString("@exprValue");
        t3.b c10 = bVar.c("parameters");
        if (c10 == null) {
            this.f28108b = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.f28108b = arrayList;
        l3.m.q(null, arrayList, c10);
    }

    @Override // g3.q
    public void C(HashMap hashMap) {
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        short b10 = f3.e.b(this.f28107a);
        if (b10 != 1) {
            if (b10 == 4) {
                String g10 = l3.i.g(this.f28107a);
                x0 x0Var = (x0) u3.g0.f34456a.getDefinition().s(g10);
                if (x0Var == null || x0Var.g().size() == 0) {
                    throw new IllegalArgumentException(String.format("Could not found panel '%s'.", g10));
                }
                return new q.b(q.a.PANEL, x0Var);
            }
            if (b10 == 9) {
                throw null;
            }
            if (b10 != 6 && b10 != 7) {
                return null;
            }
        }
        String g11 = l3.i.g(this.f28107a);
        e3.a aVar = new e3.a(null);
        aVar.d1(b10);
        aVar.c1(g11);
        aVar.e1(true);
        x3.l z02 = c0Var.getAction().p().z0();
        t3.b bVar = (t3.b) n5.d.a(t3.b.class, z02.get("expression"));
        t3.b bVar2 = (t3.b) n5.d.a(t3.b.class, z02.get("assignExpression"));
        if (bVar != null && bVar2 != null) {
            String string = bVar.getString("@methName");
            aVar.b("@returnValue", bVar.getString("@assignVariable"));
            aVar.b("assignExpression", bVar2);
            aVar.b("@exoMethod", string);
        }
        List list = this.f28108b;
        if (list != null) {
            aVar.f1(list);
        }
        x2.b bVar3 = (x2.b) x2.e.a(c0Var.g().c(), aVar, new x2.g(c0Var.g().b()), c0Var.getAction().p().W0()).M().iterator().next();
        if (b10 != 6) {
            x2.r rVar = (x2.r) bVar3;
            rVar.d();
            return (!rVar.a().f() || rVar.Q() == null) ? q.b.A(rVar.a()) : rVar.Q();
        }
        com.genexus.android.core.externalapi.h h10 = u3.g0.f34456a.t().h(g11, (x2.m) bVar3);
        if (h10 != null) {
            return new q.b(q.a.EXTERNAL_OBJECT, h10);
        }
        throw new IllegalArgumentException(String.format("Could not found api '%s'.", g11));
    }

    @Override // g3.q
    public boolean U0() {
        short b10 = f3.e.b(this.f28107a);
        return b10 == 1 || b10 == 7;
    }

    public String toString() {
        return this.f28107a;
    }
}
