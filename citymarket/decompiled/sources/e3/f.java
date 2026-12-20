package e3;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class f extends r3.k {

    /* renamed from: g, reason: collision with root package name */
    private final ArrayList f27098g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private final List f27099h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    private String f27100i;

    /* renamed from: j, reason: collision with root package name */
    private String f27101j;

    /* renamed from: k, reason: collision with root package name */
    private String f27102k;

    /* renamed from: l, reason: collision with root package name */
    private String f27103l;

    /* renamed from: m, reason: collision with root package name */
    private String f27104m;

    /* renamed from: n, reason: collision with root package name */
    private short f27105n;

    /* renamed from: o, reason: collision with root package name */
    private String f27106o;

    /* renamed from: p, reason: collision with root package name */
    private final h0 f27107p;

    /* renamed from: q, reason: collision with root package name */
    private a f27108q;

    public f(h0 h0Var) {
        this.f27107p = h0Var;
    }

    private void N0(t3.b bVar, String str) {
        t3.b c10 = bVar.c(str);
        if (c10 != null) {
            b(str, c10);
        }
    }

    @Override // r3.k
    protected void D0(t3.b bVar) {
        super.D0(bVar);
        N0(bVar, "expression");
        N0(bVar, "assignExpression");
        N0(bVar, "targetExpression");
        N0(bVar, "commandExpression");
        N0(bVar, "ForInCollectionExpression");
    }

    public a O0() {
        if (this.f27108q == null) {
            a aVar = new a(this.f27107p);
            this.f27108q = aVar;
            aVar.M0(z0());
            this.f27108q.c1(Y());
            this.f27108q.d1(R0());
            this.f27108q.c().addAll(this.f27099h);
            if (getItems().size() > 0) {
                for (int i10 = 0; i10 < getItems().size(); i10++) {
                    this.f27108q.Z0().add(((f) getItems().get(i10)).O0());
                }
            }
        }
        return this.f27108q;
    }

    public String P0() {
        return this.f27101j;
    }

    public int Q0() {
        h0 h0Var = this.f27107p;
        if (h0Var instanceof g) {
            return ((g) h0Var).A().indexOf(this);
        }
        return -1;
    }

    public short R0() {
        return this.f27105n;
    }

    public String S0() {
        return this.f27106o;
    }

    public String T0() {
        return u3.g0.f34463h.d(this.f27103l);
    }

    public String V0() {
        return this.f27102k;
    }

    public boolean W0() {
        return x3.v.d(this.f27101j);
    }

    public void X0(String str) {
        this.f27101j = l3.i.a(str);
    }

    public String Y() {
        return this.f27100i;
    }

    public void Y0(short s10) {
        this.f27105n = s10;
    }

    public void Z0(String str) {
        this.f27100i = str;
    }

    public void a1(String str) {
        this.f27106o = str;
    }

    public void b1(String str) {
        this.f27103l = str;
    }

    public List c() {
        return this.f27099h;
    }

    public void c1(String str) {
        this.f27102k = l3.i.a(str);
    }

    public List getItems() {
        return this.f27098g;
    }

    public String getName() {
        return this.f27104m;
    }

    public void setName(String str) {
        this.f27104m = str;
    }
}
