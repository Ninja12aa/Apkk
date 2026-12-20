package e3;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public class a extends r3.k {

    /* renamed from: g, reason: collision with root package name */
    private String f27037g;

    /* renamed from: h, reason: collision with root package name */
    private final h0 f27038h;

    /* renamed from: i, reason: collision with root package name */
    private String f27039i;

    /* renamed from: j, reason: collision with root package name */
    private String f27040j;

    /* renamed from: k, reason: collision with root package name */
    private Boolean f27041k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f27042l = false;

    /* renamed from: m, reason: collision with root package name */
    private final ArrayList f27043m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    private List f27044n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    private short f27045o = 0;

    /* renamed from: p, reason: collision with root package name */
    private String f27046p = null;

    /* renamed from: q, reason: collision with root package name */
    private t3.b f27047q = null;

    /* renamed from: r, reason: collision with root package name */
    private boolean f27048r = false;

    /* renamed from: s, reason: collision with root package name */
    ReentrantLock f27049s = new ReentrantLock();

    /* renamed from: t, reason: collision with root package name */
    private final ArrayList f27050t = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    private final ArrayList f27051u = new ArrayList();

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final String f27052a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f27053b;

        private b(a aVar) {
            this.f27052a = aVar.k("@ForEachLineGrid");
            this.f27053b = aVar.k("@ForEachLineType").equalsIgnoreCase("selected");
        }

        public String a() {
            return this.f27052a;
        }

        public boolean b() {
            return this.f27053b;
        }
    }

    public a(h0 h0Var) {
        this.f27038h = h0Var;
    }

    private void N0() {
        if (this.f27048r || this.f27047q == null) {
            return;
        }
        this.f27049s.lock();
        try {
            if (this.f27048r) {
                u3.g0.f34465j.b("ActionDefinition deserializeActionsMetadata Already Deserialize ");
                return;
            }
            String k10 = k("@call");
            if (!x3.v.d(k10)) {
                k10 = k("@Data");
            }
            d1(f3.e.b(k10));
            c1(l3.i.g(k10));
            l3.m.v(this.f27038h, this.f27043m, this.f27047q);
            l3.m.r(this.f27038h, this.f27044n, this.f27047q);
            this.f27048r = true;
            this.f27047q = null;
        } finally {
            this.f27049s.unlock();
        }
    }

    private void O0(t3.b bVar, String str) {
        t3.b c10 = bVar.c(str);
        if (c10 != null) {
            b(str, c10);
        }
    }

    @Override // r3.k
    protected void D0(t3.b bVar) {
        super.D0(bVar);
        O0(bVar, "expression");
        O0(bVar, "assignExpression");
        O0(bVar, "targetExpression");
        O0(bVar, "commandExpression");
        O0(bVar, "ForInCollectionExpression");
    }

    public String P0() {
        if (this.f27040j == null) {
            this.f27040j = k("@androidPackage");
        }
        return this.f27040j;
    }

    public String Q0() {
        if (this.f27039i == null) {
            this.f27039i = k("@actionType");
        }
        return this.f27039i;
    }

    public List R0() {
        N0();
        return this.f27043m;
    }

    public String S0() {
        N0();
        return this.f27046p;
    }

    public short T0() {
        N0();
        return this.f27045o;
    }

    public List V0() {
        return this.f27051u;
    }

    public boolean W0() {
        if (this.f27041k == null) {
            this.f27041k = Boolean.valueOf(A0("@mode", "composite").equals("composite"));
        }
        return this.f27041k.booleanValue();
    }

    public boolean X0() {
        return this.f27042l;
    }

    public b Y0() {
        if (u3.g0.f34473r.i(k("@ForEachLineType"))) {
            return new b();
        }
        return null;
    }

    public List Z0() {
        return this.f27050t;
    }

    public e3.b a1(int i10) {
        N0();
        if (i10 < this.f27044n.size()) {
            return (e3.b) this.f27044n.get(i10);
        }
        return null;
    }

    public h0 b1() {
        return this.f27038h;
    }

    public List c() {
        N0();
        return this.f27044n;
    }

    public void c1(String str) {
        this.f27046p = str;
    }

    public void d1(short s10) {
        this.f27045o = s10;
    }

    public void e1(boolean z10) {
        this.f27042l = z10;
    }

    public void f1(List list) {
        this.f27044n = list;
    }

    @Override // r3.k
    public void g0(t3.b bVar) {
        super.g0(bVar);
        this.f27047q = bVar;
    }

    public String getName() {
        if (this.f27037g == null) {
            this.f27037g = k("@name");
        }
        return this.f27037g;
    }

    public String toString() {
        return "ActionDefinition{mName='" + this.f27037g + "', mActionType='" + this.f27039i + "', mActionPackage='" + this.f27040j + "', mEventParameters=" + this.f27043m + ", mParameters=" + this.f27044n + ", mGxObjectType=" + ((int) this.f27045o) + ", mGxObject='" + this.f27046p + "', mNextActions=" + this.f27050t + ", mInnerActions=" + this.f27051u + '}';
    }
}
