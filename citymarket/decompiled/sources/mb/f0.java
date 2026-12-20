package mb;

import java.util.Hashtable;

/* loaded from: classes3.dex */
public class f0 extends v0 implements he.i {

    /* renamed from: h, reason: collision with root package name */
    protected String f31309h;

    /* renamed from: i, reason: collision with root package name */
    protected m0 f31310i;

    /* renamed from: j, reason: collision with root package name */
    protected m0 f31311j;

    /* renamed from: k, reason: collision with root package name */
    protected m0 f31312k;

    /* renamed from: l, reason: collision with root package name */
    protected String f31313l;

    /* renamed from: m, reason: collision with root package name */
    protected String f31314m;

    /* renamed from: n, reason: collision with root package name */
    protected String f31315n;

    /* renamed from: o, reason: collision with root package name */
    private int f31316o;

    /* renamed from: p, reason: collision with root package name */
    private Hashtable f31317p;

    public f0(i iVar, String str) {
        super(iVar);
        this.f31316o = 0;
        this.f31317p = null;
        this.f31309h = str;
        this.f31310i = new m0(this);
        this.f31311j = new m0(this);
        this.f31312k = new m0(this);
    }

    @Override // mb.n0
    protected Hashtable A0() {
        return this.f31317p;
    }

    @Override // he.i
    public String R() {
        if (V0()) {
            Z0();
        }
        return this.f31315n;
    }

    @Override // he.i
    public he.m S() {
        if (S0()) {
            j1();
        }
        return this.f31310i;
    }

    @Override // mb.n0, he.n
    public String U() {
        if (V0()) {
            Z0();
        }
        return this.f31309h;
    }

    @Override // mb.v0, mb.n0
    public void Y0(boolean z10, boolean z11) {
        if (S0()) {
            j1();
        }
        super.Y0(z10, z11);
        this.f31312k.n(z10, true);
        this.f31310i.n(z10, true);
        this.f31311j.n(z10, true);
    }

    @Override // he.i
    public String a() {
        if (V0()) {
            Z0();
        }
        return this.f31313l;
    }

    @Override // he.i
    public String c() {
        if (V0()) {
            Z0();
        }
        return this.f31314m;
    }

    @Override // mb.v0, mb.f, mb.n0, he.n
    public he.n j(boolean z10) {
        f0 f0Var = (f0) super.j(z10);
        f0Var.f31310i = this.f31310i.b(f0Var);
        f0Var.f31311j = this.f31311j.b(f0Var);
        f0Var.f31312k = this.f31312k.b(f0Var);
        return f0Var;
    }

    public he.m k1() {
        if (S0()) {
            j1();
        }
        return this.f31312k;
    }

    @Override // he.i
    public he.m l() {
        if (S0()) {
            j1();
        }
        return this.f31311j;
    }

    public void l1(String str) {
        if (V0()) {
            Z0();
        }
        this.f31315n = str;
    }

    @Override // mb.n0, he.n
    public short t0() {
        return (short) 10;
    }

    public f0(i iVar, String str, String str2, String str3) {
        this(iVar, str);
        this.f31313l = str2;
        this.f31314m = str3;
    }
}
