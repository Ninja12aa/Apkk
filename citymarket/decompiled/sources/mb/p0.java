package mb;

/* loaded from: classes3.dex */
public class p0 extends n0 implements he.p {

    /* renamed from: c, reason: collision with root package name */
    protected String f31393c;

    /* renamed from: d, reason: collision with root package name */
    protected String f31394d;

    /* renamed from: e, reason: collision with root package name */
    protected String f31395e;

    /* renamed from: f, reason: collision with root package name */
    protected String f31396f;

    public p0(i iVar, String str) {
        super(iVar);
        this.f31393c = str;
    }

    @Override // mb.n0, he.n
    public String U() {
        if (V0()) {
            Z0();
        }
        return this.f31393c;
    }

    @Override // he.p
    public String a() {
        if (V0()) {
            Z0();
        }
        return this.f31394d;
    }

    public void a1(String str) {
        if (V0()) {
            Z0();
        }
        this.f31396f = str;
    }

    public void b1(String str) {
        if (O0()) {
            throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
        }
        if (V0()) {
            Z0();
        }
        this.f31394d = str;
    }

    @Override // he.p
    public String c() {
        if (V0()) {
            Z0();
        }
        return this.f31395e;
    }

    public void c1(String str) {
        if (O0()) {
            throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
        }
        if (V0()) {
            Z0();
        }
        this.f31395e = str;
    }

    @Override // mb.n0, he.n
    public short t0() {
        return (short) 12;
    }
}
