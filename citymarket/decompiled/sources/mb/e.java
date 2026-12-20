package mb;

/* loaded from: classes3.dex */
public abstract class e extends f {

    /* renamed from: f, reason: collision with root package name */
    private static final transient he.o f31302f = new a();

    /* renamed from: e, reason: collision with root package name */
    protected String f31303e;

    static class a implements he.o {
        a() {
        }

        @Override // he.o
        public he.n d(int i10) {
            return null;
        }

        @Override // he.o
        public int getLength() {
            return 0;
        }
    }

    protected e(i iVar, String str) {
        super(iVar);
        this.f31303e = str;
    }

    @Override // mb.n0, he.n
    public String D() {
        if (V0()) {
            Z0();
        }
        return this.f31303e;
    }

    public void W(String str) {
        m0(str);
    }

    public void b0(String str) {
        if (O0()) {
            throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
        }
        if (str == null) {
            return;
        }
        if (V0()) {
            Z0();
        }
        m0(this.f31303e + str);
    }

    protected void b1(String str) {
        c1(str, false);
    }

    protected void c1(String str, boolean z10) {
        i W0 = W0();
        if (W0.f31353u && O0()) {
            throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
        }
        if (V0()) {
            Z0();
        }
        String str2 = this.f31303e;
        W0.L1(this, z10);
        this.f31303e = str;
        W0.K1(this, str2, str, z10);
    }

    public String getData() {
        if (V0()) {
            Z0();
        }
        return this.f31303e;
    }

    @Override // mb.n0, he.o
    public int getLength() {
        if (V0()) {
            Z0();
        }
        return this.f31303e.length();
    }

    @Override // mb.n0, he.n
    public void m0(String str) {
        b1(str);
        W0().Q1(this);
    }

    @Override // mb.n0, he.n
    public he.o o0() {
        return f31302f;
    }
}
