package mb;

/* loaded from: classes3.dex */
public class b extends a {

    /* renamed from: f, reason: collision with root package name */
    protected String f31298f;

    /* renamed from: g, reason: collision with root package name */
    protected String f31299g;

    protected b(i iVar, String str) {
        super(iVar, str);
    }

    private void l1(String str, String str2) {
        i W0 = W0();
        this.f31298f = str;
        if (str != null) {
            this.f31298f = str.length() == 0 ? null : str;
        }
        int indexOf = str2.indexOf(58);
        int lastIndexOf = str2.lastIndexOf(58);
        W0.n1(str2, indexOf, lastIndexOf);
        if (indexOf >= 0) {
            String substring = str2.substring(0, indexOf);
            String substring2 = str2.substring(lastIndexOf + 1);
            this.f31299g = substring2;
            W0.o1(substring, substring2);
            W0.m1(substring, str);
            return;
        }
        this.f31299g = str2;
        if (W0.f31353u) {
            W0.o1(null, str2);
            if ((str2.equals("xmlns") && (str == null || !str.equals(ic.b.f29467b))) || (str != null && str.equals(ic.b.f29467b) && !str2.equals("xmlns"))) {
                throw new he.e((short) 14, l.a("http://www.w3.org/dom/DOMTR", "NAMESPACE_ERR", null));
            }
        }
    }

    @Override // mb.n0, he.n
    public String P() {
        if (V0()) {
            Z0();
        }
        return this.f31298f;
    }

    @Override // mb.n0, he.n
    public String T() {
        if (V0()) {
            Z0();
        }
        return this.f31299g;
    }

    @Override // mb.n0, he.n
    public String g() {
        if (V0()) {
            Z0();
        }
        int indexOf = this.f31295d.indexOf(58);
        if (indexOf < 0) {
            return null;
        }
        return this.f31295d.substring(0, indexOf);
    }

    protected b(i iVar, String str, String str2) {
        super(iVar, str2);
        l1(str, str2);
    }

    public b(i iVar, String str, String str2, String str3) {
        super(iVar, str2);
        this.f31299g = str3;
        this.f31298f = str;
    }
}
