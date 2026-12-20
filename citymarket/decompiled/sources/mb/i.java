package mb;

import hc.r;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class i extends v0 implements he.g {

    /* renamed from: z, reason: collision with root package name */
    private static final int[] f31339z = {0, 442, 40, 0, 0, 442, 442, 0, 0, 1410, 0, 442, 0};

    /* renamed from: h, reason: collision with root package name */
    protected f0 f31340h;

    /* renamed from: i, reason: collision with root package name */
    protected h0 f31341i;

    /* renamed from: j, reason: collision with root package name */
    transient o0 f31342j;

    /* renamed from: k, reason: collision with root package name */
    protected String f31343k;

    /* renamed from: l, reason: collision with root package name */
    protected String f31344l;

    /* renamed from: m, reason: collision with root package name */
    protected String f31345m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f31346n;

    /* renamed from: o, reason: collision with root package name */
    protected String f31347o;

    /* renamed from: p, reason: collision with root package name */
    protected Map f31348p;

    /* renamed from: q, reason: collision with root package name */
    protected Hashtable f31349q;

    /* renamed from: r, reason: collision with root package name */
    transient Object f31350r;

    /* renamed from: s, reason: collision with root package name */
    protected int f31351s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f31352t;

    /* renamed from: u, reason: collision with root package name */
    protected boolean f31353u;

    /* renamed from: v, reason: collision with root package name */
    protected boolean f31354v;

    /* renamed from: w, reason: collision with root package name */
    private int f31355w;

    /* renamed from: x, reason: collision with root package name */
    private int f31356x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f31357y;

    public i() {
        this(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01fb  */
    /* JADX WARN: Type inference failed for: r10v0, types: [mb.i] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v14, types: [mb.j0, mb.n0] */
    /* JADX WARN: Type inference failed for: r2v16, types: [he.q] */
    /* JADX WARN: Type inference failed for: r2v17, types: [he.d] */
    /* JADX WARN: Type inference failed for: r2v20, types: [mb.f0] */
    /* JADX WARN: Type inference failed for: r2v21, types: [he.h] */
    /* JADX WARN: Type inference failed for: r2v22, types: [he.n] */
    /* JADX WARN: Type inference failed for: r2v25, types: [mb.p0] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [he.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v7, types: [he.n] */
    /* JADX WARN: Type inference failed for: r2v8, types: [he.r] */
    /* JADX WARN: Type inference failed for: r2v9, types: [he.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private he.n E1(he.n nVar, boolean z10, boolean z11, HashMap hashMap) {
        n0 e02;
        Object obj;
        Hashtable A0 = nVar instanceof n0 ? ((n0) nVar).A0() : null;
        int i10 = 0;
        switch (nVar.t0()) {
            case 1:
                boolean a10 = nVar.r0().y().a("XML", "2.0");
                e02 = (!a10 || nVar.T() == null) ? e0(nVar.U()) : t(nVar.P(), nVar.U());
                he.m e10 = nVar.e();
                if (e10 != null) {
                    int length = e10.getLength();
                    while (i10 < length) {
                        he.a aVar = (he.a) e10.d(i10);
                        if (aVar.r() || z11) {
                            he.a aVar2 = (he.a) E1(aVar, true, z11, hashMap);
                            if (!a10 || aVar.T() == null) {
                                e02.M(aVar2);
                            } else {
                                e02.E(aVar2);
                            }
                        }
                        i10++;
                    }
                }
                if (hashMap != null && (obj = hashMap.get(nVar)) != null) {
                    if (this.f31349q == null) {
                        this.f31349q = new Hashtable();
                    }
                    this.f31349q.put(obj, e02);
                }
                if (A0 != null) {
                    l1(nVar, e02, (short) 2, A0);
                }
                if (z10) {
                    for (he.n firstChild = nVar.getFirstChild(); firstChild != null; firstChild = firstChild.m()) {
                        e02.d0(E1(firstChild, true, z11, hashMap));
                    }
                }
                if (e02.t0() == 6) {
                    e02.Y0(true, true);
                }
                return e02;
            case 2:
                e02 = (!nVar.r0().y().a("XML", "2.0") || nVar.T() == null) ? q0(nVar.U()) : X(nVar.P(), nVar.U());
                if (nVar instanceof a) {
                    a aVar3 = (a) nVar;
                    if (aVar3.D0()) {
                        ((a) e02).i0(aVar3.getValue());
                        e02 = e02;
                        z10 = false;
                    }
                    z10 = true;
                } else {
                    if (nVar.getFirstChild() == null) {
                        e02.m0(nVar.D());
                        e02 = e02;
                        z10 = false;
                    }
                    z10 = true;
                }
                if (A0 != null) {
                }
                if (z10) {
                }
                if (e02.t0() == 6) {
                }
                return e02;
            case 3:
                e02 = x(nVar.D());
                if (A0 != null) {
                }
                if (z10) {
                }
                if (e02.t0() == 6) {
                }
                return e02;
            case 4:
                e02 = B(nVar.D());
                if (A0 != null) {
                }
                if (z10) {
                }
                if (e02.t0() == 6) {
                }
                return e02;
            case 5:
                e02 = N(nVar.U());
                z10 = false;
                if (A0 != null) {
                }
                if (z10) {
                }
                if (e02.t0() == 6) {
                }
                return e02;
            case 6:
                he.k kVar = (he.k) nVar;
                e02 = (j0) v1(nVar.U());
                e02.o1(kVar.a());
                e02.p1(kVar.c());
                e02.n1(kVar.s0());
                e02.N0(false);
                if (A0 != null) {
                }
                if (z10) {
                }
                if (e02.t0() == 6) {
                }
                return e02;
            case 7:
                e02 = Y(nVar.U(), nVar.D());
                if (A0 != null) {
                }
                if (z10) {
                }
                if (e02.t0() == 6) {
                }
                return e02;
            case 8:
                e02 = L(nVar.D());
                if (A0 != null) {
                }
                if (z10) {
                }
                if (e02.t0() == 6) {
                }
                return e02;
            case 9:
            default:
                throw new he.e((short) 9, l.a("http://www.w3.org/dom/DOMTR", "NOT_SUPPORTED_ERR", null));
            case 10:
                if (!z11) {
                    throw new he.e((short) 9, l.a("http://www.w3.org/dom/DOMTR", "NOT_SUPPORTED_ERR", null));
                }
                he.i iVar = (he.i) nVar;
                e02 = (f0) s1(iVar.U(), iVar.a(), iVar.c());
                e02.l1(iVar.R());
                he.m S = iVar.S();
                he.m S2 = e02.S();
                if (S != null) {
                    for (int i11 = 0; i11 < S.getLength(); i11++) {
                        S2.f(E1(S.d(i11), true, true, hashMap));
                    }
                }
                he.m l10 = iVar.l();
                he.m l11 = e02.l();
                if (l10 != null) {
                    while (i10 < l10.getLength()) {
                        l11.f(E1(l10.d(i10), true, true, hashMap));
                        i10++;
                    }
                }
                if (A0 != null) {
                }
                if (z10) {
                }
                if (e02.t0() == 6) {
                }
                return e02;
            case 11:
                e02 = r1();
                if (A0 != null) {
                }
                if (z10) {
                }
                if (e02.t0() == 6) {
                }
                return e02;
            case 12:
                he.p pVar = (he.p) nVar;
                e02 = (p0) w1(nVar.U());
                e02.b1(pVar.a());
                e02.c1(pVar.c());
                if (A0 != null) {
                }
                if (z10) {
                }
                if (e02.t0() == 6) {
                }
                return e02;
        }
    }

    public static final boolean I1(String str, boolean z10) {
        if (str == null) {
            return false;
        }
        return !z10 ? hc.u.r(str) : hc.s.m(str);
    }

    abstract boolean A1();

    @Override // he.g
    public he.b B(String str) {
        return new d(this, str);
    }

    o0 B1(v0 v0Var) {
        o0 o0Var = this.f31342j;
        if (o0Var == null) {
            return new o0(v0Var);
        }
        this.f31342j = o0Var.f31391e;
        o0Var.f31389c = null;
        o0Var.f31388b = -1;
        o0Var.f31387a = -1;
        v0 v0Var2 = o0Var.f31390d;
        if (v0Var2 != null) {
            v0Var2.f31432g = null;
        }
        o0Var.f31390d = v0Var;
        return o0Var;
    }

    protected Hashtable C1(he.n nVar) {
        Hashtable hashtable;
        Map map = this.f31348p;
        if (map == null || (hashtable = (Hashtable) map.get(nVar)) == null) {
            return null;
        }
        return hashtable;
    }

    public String D1() {
        String str = this.f31345m;
        return str == null ? "1.0" : str;
    }

    abstract void F1(n0 n0Var, n0 n0Var2, boolean z10);

    @Override // he.g
    public he.j G() {
        if (S0()) {
            j1();
        }
        return this.f31341i;
    }

    abstract void G1(n0 n0Var, boolean z10);

    protected boolean H1(he.n nVar, he.n nVar2) {
        return (this.f31352t && nVar.t0() == 10) ? nVar2.t0() == 1 : (f31339z[nVar.t0()] & (1 << nVar2.t0())) != 0;
    }

    abstract void J1(a aVar, String str);

    abstract void K1(n0 n0Var, String str, String str2, boolean z10);

    @Override // he.g
    public he.d L(String str) {
        return new g(this, str);
    }

    abstract void L1(n0 n0Var, boolean z10);

    public void M1(String str, he.j jVar) {
        if (jVar == null) {
            N1(str);
            return;
        }
        if (V0()) {
            Z0();
        }
        if (this.f31349q == null) {
            this.f31349q = new Hashtable();
        }
        this.f31349q.put(str, jVar);
    }

    @Override // he.g
    public he.l N(String str) {
        if (!this.f31353u || I1(str, this.f31357y)) {
            return new k0(this, str);
        }
        throw new he.e((short) 5, l.a("http://www.w3.org/dom/DOMTR", "INVALID_CHARACTER_ERR", null));
    }

    public void N1(String str) {
        if (V0()) {
            Z0();
        }
        Hashtable hashtable = this.f31349q;
        if (hashtable == null) {
            return;
        }
        hashtable.remove(str);
    }

    abstract void O1(n0 n0Var, boolean z10);

    abstract void P1(n0 n0Var, n0 n0Var2, boolean z10);

    abstract void Q1(e eVar);

    abstract void R1(a aVar, a aVar2);

    public void S1(String str) {
        this.f31347o = str;
    }

    public void T1(String str) {
        this.f31344l = str;
    }

    @Override // mb.n0, he.n
    public String U() {
        return "#document";
    }

    abstract void U1(boolean z10);

    public void V1(boolean z10) {
        this.f31353u = z10;
    }

    public void W1(String str) {
        this.f31343k = str;
    }

    @Override // he.g
    public he.a X(String str, String str2) {
        return new b(this, str, str2);
    }

    public void X1(boolean z10) {
        this.f31346n = z10;
    }

    @Override // he.g
    public he.q Y(String str, String str2) {
        if (!this.f31353u || I1(str, this.f31357y)) {
            return new w0(this, str, str2);
        }
        throw new he.e((short) 5, l.a("http://www.w3.org/dom/DOMTR", "INVALID_CHARACTER_ERR", null));
    }

    public void Y1(String str) {
        if (!str.equals("1.0") && !str.equals("1.1")) {
            throw new he.e((short) 9, l.a("http://www.w3.org/dom/DOMTR", "NOT_SUPPORTED_ERR", null));
        }
        if (!D1().equals(str)) {
            this.f31354v = true;
            J0(false);
            this.f31345m = str;
        }
        if (D1().equals("1.1")) {
            this.f31357y = true;
        } else {
            this.f31357y = false;
        }
    }

    public Object clone() {
        i iVar = (i) super.clone();
        iVar.f31340h = null;
        iVar.f31341i = null;
        return iVar;
    }

    @Override // he.g
    public he.j e0(String str) {
        if (!this.f31353u || I1(str, this.f31357y)) {
            return new h0(this, str);
        }
        throw new he.e((short) 5, l.a("http://www.w3.org/dom/DOMTR", "INVALID_CHARACTER_ERR", null));
    }

    @Override // he.g
    public he.i k() {
        if (S0()) {
            j1();
        }
        return this.f31340h;
    }

    @Override // mb.v0, mb.n0, he.n
    public he.n k0(he.n nVar, he.n nVar2) {
        short t02 = nVar.t0();
        if (this.f31353u) {
            if (S0()) {
                j1();
            }
            if ((t02 == 1 && this.f31341i != null) || (t02 == 10 && this.f31340h != null)) {
                throw new he.e((short) 3, l.a("http://www.w3.org/dom/DOMTR", "HIERARCHY_REQUEST_ERR", null));
            }
        }
        if (nVar.r0() == null && (nVar instanceof f0)) {
            ((f0) nVar).f31430e = this;
        }
        super.k0(nVar, nVar2);
        if (t02 == 1) {
            this.f31341i = (h0) nVar;
        } else if (t02 == 10) {
            this.f31340h = (f0) nVar;
        }
        return nVar;
    }

    protected void k1(he.n nVar, he.n nVar2, short s10) {
        Hashtable A0;
        if (this.f31348p == null || !(nVar instanceof n0) || (A0 = ((n0) nVar).A0()) == null || A0.isEmpty()) {
            return;
        }
        l1(nVar, nVar2, s10, A0);
    }

    @Override // mb.v0, mb.n0, he.n
    public he.n l0(he.n nVar) {
        super.l0(nVar);
        short t02 = nVar.t0();
        if (t02 == 1) {
            this.f31341i = null;
        } else if (t02 == 10) {
            this.f31340h = null;
        }
        return nVar;
    }

    void l1(he.n nVar, he.n nVar2, short s10, Hashtable hashtable) {
        if (hashtable == null || hashtable.isEmpty()) {
            return;
        }
        Iterator it = hashtable.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            android.support.v4.media.session.b.a(entry.getValue());
            throw null;
        }
    }

    protected final void m1(String str, String str2) {
        if (this.f31353u) {
            if (str2 == null) {
                throw new he.e((short) 14, l.a("http://www.w3.org/dom/DOMTR", "NAMESPACE_ERR", null));
            }
            if (str.equals("xml") && !str2.equals(ic.b.f29466a)) {
                throw new he.e((short) 14, l.a("http://www.w3.org/dom/DOMTR", "NAMESPACE_ERR", null));
            }
            if ((str.equals("xmlns") && !str2.equals(ic.b.f29467b)) || (!str.equals("xmlns") && str2.equals(ic.b.f29467b))) {
                throw new he.e((short) 14, l.a("http://www.w3.org/dom/DOMTR", "NAMESPACE_ERR", null));
            }
        }
    }

    protected final void n1(String str, int i10, int i11) {
        if (this.f31353u) {
            if (i10 == 0 || i10 == str.length() - 1 || i11 != i10) {
                throw new he.e((short) 14, l.a("http://www.w3.org/dom/DOMTR", "NAMESPACE_ERR", null));
            }
        }
    }

    protected final void o1(String str, String str2) {
        if (this.f31353u) {
            if (this.f31357y) {
                if ((str == null || hc.s.l(str)) && hc.s.l(str2)) {
                    return;
                }
            } else if ((str == null || hc.u.q(str)) && hc.u.q(str2)) {
                return;
            }
            throw new he.e((short) 5, l.a("http://www.w3.org/dom/DOMTR", "INVALID_CHARACTER_ERR", null));
        }
    }

    protected void p1(i iVar, boolean z10) {
        HashMap hashMap;
        if (S0()) {
            j1();
        }
        if (z10) {
            if (this.f31349q != null) {
                hashMap = new HashMap();
                for (Map.Entry entry : this.f31349q.entrySet()) {
                    hashMap.put(entry.getValue(), entry.getKey());
                }
            } else {
                hashMap = null;
            }
            for (f fVar = this.f31431f; fVar != null; fVar = fVar.f31308d) {
                iVar.d0(iVar.E1(fVar, true, true, hashMap));
            }
        }
        iVar.f31352t = this.f31352t;
        iVar.f31353u = this.f31353u;
    }

    @Override // he.g
    public he.a q0(String str) {
        if (!this.f31353u || I1(str, this.f31357y)) {
            return new a(this, str);
        }
        throw new he.e((short) 5, l.a("http://www.w3.org/dom/DOMTR", "INVALID_CHARACTER_ERR", null));
    }

    public he.a q1(String str, String str2, String str3) {
        return new b(this, str, str2, str3);
    }

    @Override // mb.v0, mb.n0, he.n
    public final he.g r0() {
        return null;
    }

    public he.h r1() {
        return new d0(this);
    }

    public he.i s1(String str, String str2, String str3) {
        return new f0(this, str, str2, str3);
    }

    @Override // he.g
    public he.j t(String str, String str2) {
        return new i0(this, str, str2);
    }

    @Override // mb.n0, he.n
    public short t0() {
        return (short) 9;
    }

    public g0 t1(String str) {
        if (!this.f31353u || I1(str, this.f31357y)) {
            return new g0(this, str);
        }
        throw new he.e((short) 5, l.a("http://www.w3.org/dom/DOMTR", "INVALID_CHARACTER_ERR", null));
    }

    public he.j u1(String str, String str2, String str3) {
        return new i0(this, str, str2, str3);
    }

    public he.k v1(String str) {
        if (!this.f31353u || I1(str, this.f31357y)) {
            return new j0(this, str);
        }
        throw new he.e((short) 5, l.a("http://www.w3.org/dom/DOMTR", "INVALID_CHARACTER_ERR", null));
    }

    public he.p w1(String str) {
        if (!this.f31353u || I1(str, this.f31357y)) {
            return new p0(this, str);
        }
        throw new he.e((short) 5, l.a("http://www.w3.org/dom/DOMTR", "INVALID_CHARACTER_ERR", null));
    }

    @Override // he.g
    public he.r x(String str) {
        return new y0(this, str);
    }

    @Override // he.g
    public String x0() {
        return this.f31347o;
    }

    protected abstract boolean x1(n0 n0Var, ie.a aVar);

    @Override // mb.n0
    protected void y0() {
        this.f31351s++;
    }

    void y1(o0 o0Var) {
        o0Var.f31391e = this.f31342j;
        this.f31342j = o0Var;
    }

    public String z1() {
        String str = this.f31347o;
        if (str == null || str.length() == 0) {
            return this.f31347o;
        }
        try {
            return new hc.r(this.f31347o).toString();
        } catch (r.a unused) {
            return null;
        }
    }

    public i(boolean z10) {
        super(null);
        this.f31350r = null;
        this.f31351s = 0;
        this.f31353u = true;
        this.f31354v = false;
        this.f31355w = 0;
        this.f31356x = 0;
        this.f31357y = false;
        this.f31430e = this;
        this.f31352t = z10;
    }
}
