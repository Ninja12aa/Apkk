package x2;

import android.content.Intent;
import com.genexus.android.core.externalobjects.FileBaseAPI;
import g3.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class i1 extends b {

    /* renamed from: h, reason: collision with root package name */
    private final String f35953h;

    /* renamed from: i, reason: collision with root package name */
    private final String f35954i;

    /* renamed from: j, reason: collision with root package name */
    private final String f35955j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f35956k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f35957l;

    /* renamed from: m, reason: collision with root package name */
    private String f35958m;

    i1(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        this.f35953h = p().S0();
        this.f35954i = p().k("@instanceComponent");
        this.f35955j = p().k("@bcVariable");
        this.f35956k = true;
    }

    private Map L() {
        return h.e(this);
    }

    private Intent M() {
        e3.h0 O = O();
        if (O == null) {
            u3.g0.f34465j.c("WW Action Intent null: DataView not found " + this.f35953h);
            return null;
        }
        short N = N();
        Map L = N != 0 ? L() : null;
        List arrayList = new ArrayList();
        if (N != 3) {
            arrayList = P();
        }
        Intent h10 = com.genexus.android.core.activities.d0.h(getContext(), O, arrayList, N, L);
        if (N == 3 && x3.v.d(this.f35955j)) {
            h10.putExtra("com.artech.actions.WorkWithAction.IS_BC_INSERT", true);
        }
        return h10;
    }

    private short N() {
        if (p().k("@bcMode").equalsIgnoreCase(FileBaseAPI.METHOD_DELETE)) {
            return (short) 2;
        }
        if (p().k("@bcMode").equalsIgnoreCase("Update")) {
            return (short) 1;
        }
        if (p().k("@bcMode").equalsIgnoreCase("Insert")) {
            return (short) 3;
        }
        return p().k("@bcMode").equalsIgnoreCase("Edit") ? (short) 1 : (short) 0;
    }

    public static List Q(Intent intent) {
        return y3.f1.a(intent, "Parameters");
    }

    @Override // x2.b
    public boolean A() {
        return this.f35957l;
    }

    e3.h0 O() {
        e3.x0 x0Var = (e3.x0) u3.g0.f34456a.getDefinition().s(this.f35953h);
        e3.c0 c0Var = null;
        if (x0Var == null || x0Var.g().size() == 0) {
            return null;
        }
        for (e3.c0 c0Var2 : x0Var.c()) {
            if (!u3.g0.f34473r.i(this.f35954i) || x3.v.i(c0Var2.getName()).endsWith(x3.v.i(this.f35954i))) {
                c0Var = c0Var2;
                break;
            }
        }
        return c0Var == null ? x0Var.e(0).b() : c0Var;
    }

    protected List P() {
        ArrayList arrayList = new ArrayList();
        for (e3.b bVar : p().c()) {
            Object h10 = g3.v.h(u(bVar), bVar.d());
            arrayList.add(h10 != null ? h10.toString() : "");
        }
        return arrayList;
    }

    protected boolean R(e3.b bVar) {
        return bVar.f();
    }

    protected void S(e3.k0 k0Var, e3.b bVar, q.b bVar2) {
        E(bVar, bVar2);
    }

    @Override // x2.b
    public boolean d() {
        this.f35956k = true;
        this.f35957l = false;
        Intent M = M();
        if (M == null) {
            this.f35958m = "DataView not found " + this.f35953h;
            return false;
        }
        e5.l lVar = new e5.l(getContext(), new z2.b(O(), N(), P(), L()));
        e5.j b10 = e5.h.b(lVar, M);
        if (b10 != e5.j.NOT_HANDLED) {
            this.f35956k = b10 == e5.j.HANDLED_WAIT_FOR_RESULT;
        } else {
            this.f35957l = e5.b.a(lVar.d(), lVar.c()).a() == e5.d.REPLACE;
            com.genexus.android.core.activities.k.z(b(), M, 20);
        }
        this.f35958m = "";
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    @Override // x2.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i f(int i10, int i11, Intent intent) {
        boolean z10;
        List Q;
        List c10;
        Object obj;
        if (i11 != -1) {
            return i.SUCCESS_CONTINUE;
        }
        if (N() == 3 && x3.v.d(this.f35955j)) {
            r3.b bVar = (r3.b) y3.f1.d(intent, "com.artech.actions.WorkWithAction.INSERTED_ENTITY", r3.b.class);
            if (bVar != null) {
                F(this.f35955j, q.b.r(bVar));
                z10 = true;
                if (N() == 0 && (Q = Q(intent)) != null && O() != null) {
                    c10 = O().c();
                    for (int i12 = 0; i12 < c10.size(); i12++) {
                        e3.b a12 = p().a1(i12);
                        e3.k0 k0Var = (e3.k0) c10.get(i12);
                        if (a12 == null) {
                            u3.g0.f34465j.c("afterActivityResult callParameter is null. WWAction");
                        }
                        if (a12 != null && R(a12) && k0Var.l1() && Q.size() > i12 && (obj = Q.get(i12)) != null) {
                            S(k0Var, a12, q.b.H(obj));
                            z10 = true;
                        }
                    }
                }
                return !z10 ? i.SUCCESS_CONTINUE_NO_REFRESH : i.SUCCESS_CONTINUE;
            }
            u3.g0.f34465j.d("WorkWithAction with mode INS didn't return the inserted BC data.");
        }
        z10 = false;
        if (N() == 0) {
            c10 = O().c();
            while (i12 < c10.size()) {
            }
        }
        if (!z10) {
        }
    }

    @Override // x2.b
    public boolean h() {
        return this.f35956k;
    }

    @Override // x2.b
    public String r() {
        return this.f35958m;
    }
}
