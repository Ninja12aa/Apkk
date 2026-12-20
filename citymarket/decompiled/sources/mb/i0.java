package mb;

/* loaded from: classes3.dex */
public class i0 extends h0 {

    /* renamed from: j, reason: collision with root package name */
    protected String f31358j;

    /* renamed from: k, reason: collision with root package name */
    protected String f31359k;

    /* renamed from: l, reason: collision with root package name */
    transient lc.u f31360l;

    protected i0(i iVar, String str) {
        super(iVar, str);
    }

    private void n1(String str, String str2) {
        this.f31358j = str;
        if (str != null) {
            this.f31358j = str.length() == 0 ? null : str;
        }
        if (str2 == null) {
            throw new he.e((short) 14, l.a("http://www.w3.org/dom/DOMTR", "NAMESPACE_ERR", null));
        }
        int indexOf = str2.indexOf(58);
        int lastIndexOf = str2.lastIndexOf(58);
        this.f31430e.n1(str2, indexOf, lastIndexOf);
        if (indexOf >= 0) {
            String substring = str2.substring(0, indexOf);
            this.f31359k = str2.substring(lastIndexOf + 1);
            if (this.f31430e.f31353u) {
                if (str == null || (substring.equals("xml") && !str.equals(ic.b.f29466a))) {
                    throw new he.e((short) 14, l.a("http://www.w3.org/dom/DOMTR", "NAMESPACE_ERR", null));
                }
                this.f31430e.o1(substring, this.f31359k);
                this.f31430e.m1(substring, str);
                return;
            }
            return;
        }
        this.f31359k = str2;
        i iVar = this.f31430e;
        if (iVar.f31353u) {
            iVar.o1(null, str2);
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
        return this.f31358j;
    }

    @Override // mb.n0, he.n
    public String T() {
        if (V0()) {
            Z0();
        }
        return this.f31359k;
    }

    @Override // mb.n0, he.n
    public String g() {
        if (V0()) {
            Z0();
        }
        int indexOf = this.f31337h.indexOf(58);
        if (indexOf < 0) {
            return null;
        }
        return this.f31337h.substring(0, indexOf);
    }

    public void o1(lc.u uVar) {
        this.f31360l = uVar;
    }

    protected i0(i iVar, String str, String str2) {
        super(iVar, str2);
        n1(str, str2);
    }

    protected i0(i iVar, String str, String str2, String str3) {
        super(iVar, str2);
        this.f31359k = str3;
        this.f31358j = str;
    }
}
