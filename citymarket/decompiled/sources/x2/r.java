package x2;

import android.content.Intent;
import android.util.Pair;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.activities.BTDeviceListActivity;
import com.genexus.android.core.activities.GenexusActivity;
import g3.q;
import java.util.List;

/* loaded from: classes.dex */
public class r extends l {

    /* renamed from: l, reason: collision with root package name */
    private static int f36004l;

    /* renamed from: m, reason: collision with root package name */
    private static final Object f36005m = new Object();

    /* renamed from: i, reason: collision with root package name */
    private q.b f36006i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f36007j;

    /* renamed from: k, reason: collision with root package name */
    private c3.b f36008k;

    r(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        this.f36007j = false;
        this.f36008k = null;
    }

    private static void M() {
        synchronized (f36005m) {
            f36004l++;
        }
    }

    private static void N() {
        synchronized (f36005m) {
            f36004l--;
        }
    }

    private static int P(b bVar, e3.b bVar2) {
        int indexOf;
        e3.s0 v10;
        e3.h h10;
        if (bVar2.f()) {
            String c10 = bVar2.c();
            s4.j i10 = bVar.getContext().i();
            if (i10 != null) {
                k3.v O = i10.O();
                if (O != null) {
                    k3.w k10 = O.k(c10);
                    if (k10 != null) {
                        return k10.q1();
                    }
                    e3.u0 U = O.o().U(c10);
                    if (U != null) {
                        return U.W0();
                    }
                } else {
                    e3.u0 U2 = i10.getDefinition().U(c10);
                    if (U2 != null) {
                        return U2.W0();
                    }
                }
            }
            e3.d e10 = u3.g0.f34456a.getDefinition().e(c10);
            if (e10 != null) {
                return e10.N0();
            }
            if (i10 != null && (indexOf = c10.indexOf(".")) != -1) {
                String substring = c10.substring(0, indexOf);
                String substring2 = c10.substring(indexOf + 1);
                e3.u0 U3 = (i10.O() != null ? i10.O().o() : i10.getDefinition()).U(substring);
                if (U3 != null && U3.getType() != null && U3.getType().equalsIgnoreCase("gx_sdt") && (v10 = u3.g0.f34456a.getDefinition().v(U3.getName())) != null && (h10 = v10.h(substring2)) != null) {
                    return h10.W0();
                }
            }
        }
        return 1;
    }

    private boolean R() {
        c3.g a10 = a();
        return a10 != null && a10.f();
    }

    static x3.r T(s3.b bVar, b bVar2, e3.a aVar, e3.a0 a0Var, r3.b bVar3) {
        r3.k kVar = new r3.k();
        x3.r rVar = null;
        if (a0Var != null) {
            List c10 = aVar.c();
            for (int i10 = 0; i10 < c10.size() && i10 < a0Var.c().size(); i10++) {
                e3.k0 k0Var = (e3.k0) a0Var.c().get(i10);
                if (k0Var.k1()) {
                    kVar.b(k0Var.getName(), g3.v.h(bVar2.v((e3.b) c10.get(i10), bVar3), k0Var));
                    x3.r b10 = o.b(bVar, a0Var.getName(), f3.g.c(P(bVar2, (e3.b) c10.get(i10)), k0Var.W0()), kVar, k0Var);
                    if (rVar == null && !b10.f()) {
                        rVar = b10;
                    }
                }
            }
        }
        return rVar == null ? x3.r.h(kVar) : x3.r.c(rVar.e(), kVar);
    }

    public static x3.r U(s3.b bVar, e3.a0 a0Var, r3.k kVar) {
        r3.k kVar2 = new r3.k();
        x3.r rVar = null;
        if (a0Var != null) {
            List c10 = a0Var.c();
            for (int i10 = 0; i10 < c10.size() && i10 < a0Var.c().size(); i10++) {
                e3.k0 k0Var = (e3.k0) a0Var.c().get(i10);
                if (k0Var.k1()) {
                    Object d10 = h.d(kVar, String.valueOf(i10).toString());
                    if (d10 instanceof List) {
                        List list = (List) d10;
                        if (list.size() == 0 || (list.get(0) instanceof r3.b)) {
                            d10 = new r3.f(list, ((r3.b) list.get(0)).getDefinition());
                        }
                    }
                    kVar2.b(k0Var.getName(), d10);
                    x3.r b10 = o.b(bVar, a0Var.getName(), f3.g.c(2, k0Var.W0()), kVar2, k0Var);
                    if (rVar == null && !b10.f()) {
                        rVar = b10;
                    }
                }
            }
        }
        return rVar == null ? x3.r.h(kVar2) : x3.r.c(rVar.e(), kVar2);
    }

    private Pair V(b bVar, c3.b bVar2, e3.a0 a0Var, e3.a aVar, g gVar) {
        e3.b bVar3;
        M();
        try {
            List c10 = aVar.c();
            x3.r T = T(bVar.m(a0Var), bVar, aVar, a0Var, gVar.b());
            q.b bVar4 = null;
            if (!T.f()) {
                return new Pair(c3.g.a(T.e()), null);
            }
            r3.k kVar = (r3.k) T.d();
            c3.g b10 = bVar2.b(kVar);
            if (b10.f()) {
                for (int i10 = 0; i10 < a0Var.c().size(); i10++) {
                    e3.k0 b11 = a0Var.b(i10);
                    if (b11.l1()) {
                        Object a10 = kVar.a(b11.getName());
                        if (b11.d1()) {
                            a10 = b6.b.g(a10);
                        }
                        try {
                            bVar4 = g3.v.e(g3.v.a(b11.e()), a10, b11);
                        } catch (IllegalArgumentException unused) {
                            bVar4 = q.b.I(a10);
                        }
                        if (i10 < c10.size() && (bVar3 = (e3.b) c10.get(i10)) != null && S(bVar3)) {
                            X(bVar, b11, bVar3, bVar4);
                        }
                    }
                }
            }
            return new Pair(b10, bVar4);
        } finally {
            N();
        }
    }

    public static r3.k W(String str, r3.k kVar) {
        e3.a0 n10 = u3.g0.f34456a.getDefinition().n(str);
        s3.b s10 = u3.g0.f34456a.s(f3.b.Online);
        c3.b c10 = s10.c(str);
        n10.c();
        x3.r U = U(s10, n10, kVar);
        if (!U.f()) {
            return null;
        }
        r3.k kVar2 = (r3.k) U.d();
        c3.g b10 = c10.b(kVar2);
        if (!b10.f()) {
            if (ActivityHelper.j() instanceof GenexusActivity) {
                GenexusActivity genexusActivity = (GenexusActivity) ActivityHelper.j();
                e3.z zVar = u3.g0.f34456a.get();
                String l10 = zVar.l();
                String Y = genexusActivity.K() != null ? genexusActivity.K().Y() : null;
                if (Y != null && !Y.equals(l10)) {
                    zVar.A().r(genexusActivity.p(), b10.d(), b10.b(), null);
                }
            }
            return null;
        }
        r3.k kVar3 = new r3.k();
        r3.b f10 = r3.d.f(n10.d());
        int i10 = 1;
        for (int i11 = 0; i11 < n10.c().size(); i11++) {
            e3.k0 b11 = n10.b(i11);
            if (b11.l1()) {
                f10.b(b11.getName(), kVar2.a(b11.getName()));
                kVar3.b(String.valueOf(i10).toString(), f10.a(b11.getName()));
                i10++;
            }
        }
        return kVar3;
    }

    private void Y(q.b bVar) {
        this.f36006i = bVar;
    }

    protected e3.a0 O(e3.a aVar) {
        return u3.g0.f34456a.getDefinition().n(aVar.S0());
    }

    public q.b Q() {
        return this.f36006i;
    }

    protected boolean S(e3.b bVar) {
        return bVar.f();
    }

    protected void X(b bVar, e3.k0 k0Var, e3.b bVar2, q.b bVar3) {
        bVar.E(bVar2, bVar3);
    }

    @Override // x2.b
    public boolean d() {
        e3.a p10 = p();
        e3.a0 O = O(p10);
        s3.b m10 = m(O);
        this.f36008k = x3.v.d(p10.P0()) ? m10.g(p10.P0(), p10.S0()) : m10.c(p10.S0());
        c3.b bVar = this.f36008k;
        if ((bVar instanceof v4.i) && ((v4.i) bVar).f() && BTDeviceListActivity.k() == null) {
            this.f36007j = true;
            b().startActivityForResult(new Intent(b(), (Class<?>) BTDeviceListActivity.class), 311);
            ActivityHelper.C(311);
            return c3.g.g().f();
        }
        Pair V = V(this, this.f36008k, O, p10, x());
        L((c3.g) V.first);
        Y((q.b) V.second);
        return R();
    }

    @Override // x2.b
    public i f(int i10, int i11, Intent intent) {
        if (i10 == 311) {
            if (i11 != -1) {
                return i.FAILURE;
            }
            if (BTDeviceListActivity.k() != null) {
                e3.a p10 = p();
                L((c3.g) V(this, this.f36008k, O(p10), p10, x()).first);
                return R() ? i.SUCCESS_CONTINUE : i.FAILURE;
            }
        }
        return i.SUCCESS_CONTINUE;
    }

    @Override // x2.b
    public boolean h() {
        return this.f36007j;
    }
}
