package wb;

/* loaded from: classes3.dex */
public class p implements lc.i {

    /* renamed from: a, reason: collision with root package name */
    String f35753a = null;

    /* renamed from: b, reason: collision with root package name */
    String f35754b = null;

    /* renamed from: c, reason: collision with root package name */
    lc.u f35755c = null;

    /* renamed from: d, reason: collision with root package name */
    short f35756d = 2;

    /* renamed from: e, reason: collision with root package name */
    short f35757e = 0;

    /* renamed from: f, reason: collision with root package name */
    short f35758f = 0;

    /* renamed from: g, reason: collision with root package name */
    short f35759g = 0;

    /* renamed from: h, reason: collision with root package name */
    n f35760h = null;

    /* renamed from: i, reason: collision with root package name */
    short f35761i = 0;

    /* renamed from: j, reason: collision with root package name */
    b0 f35762j = null;

    /* renamed from: k, reason: collision with root package name */
    yb.h f35763k = null;

    /* renamed from: l, reason: collision with root package name */
    yb.h f35764l = null;

    /* renamed from: m, reason: collision with root package name */
    bc.f f35765m = null;

    /* renamed from: n, reason: collision with root package name */
    private lc.n f35766n = null;

    @Override // lc.u
    public short c() {
        return this.f35757e;
    }

    @Override // lc.u
    public lc.u e() {
        return this.f35755c;
    }

    @Override // lc.u
    public short g() {
        return (short) 15;
    }

    @Override // lc.i
    public short getContentType() {
        return this.f35761i;
    }

    @Override // lc.p
    public String getName() {
        if (m()) {
            return null;
        }
        return this.f35753a;
    }

    @Override // lc.p
    public String i() {
        return this.f35754b;
    }

    void j(StringBuffer stringBuffer) {
        String[] strArr = {"EMPTY", "SIMPLE", "ELEMENT", "MIXED"};
        String[] strArr2 = {"EMPTY", "EXTENSION", "RESTRICTION"};
        stringBuffer.append("Complex type name='");
        stringBuffer.append(this.f35754b);
        stringBuffer.append(',');
        stringBuffer.append(t());
        stringBuffer.append("', ");
        if (this.f35755c != null) {
            stringBuffer.append(" base type name='");
            stringBuffer.append(this.f35755c.getName());
            stringBuffer.append("', ");
        }
        stringBuffer.append(" content type='");
        stringBuffer.append(strArr[this.f35761i]);
        stringBuffer.append("', ");
        stringBuffer.append(" isAbstract='");
        stringBuffer.append(l());
        stringBuffer.append("', ");
        stringBuffer.append(" hasTypeId='");
        stringBuffer.append(k());
        stringBuffer.append("', ");
        stringBuffer.append(" final='");
        stringBuffer.append((int) this.f35757e);
        stringBuffer.append("', ");
        stringBuffer.append(" block='");
        stringBuffer.append((int) this.f35758f);
        stringBuffer.append("', ");
        if (this.f35762j != null) {
            stringBuffer.append(" particle='");
            stringBuffer.append(this.f35762j.toString());
            stringBuffer.append("', ");
        }
        stringBuffer.append(" derivedBy='");
        stringBuffer.append(strArr2[this.f35756d]);
        stringBuffer.append("'. ");
    }

    public boolean k() {
        return (this.f35759g & 2) != 0;
    }

    public boolean l() {
        return (this.f35759g & 1) != 0;
    }

    public boolean m() {
        return (this.f35759g & 4) != 0;
    }

    public n n() {
        return this.f35760h;
    }

    public yb.h o(yb.a aVar) {
        return p(aVar, false);
    }

    public synchronized yb.h p(yb.a aVar, boolean z10) {
        try {
            if (this.f35763k == null) {
                if (z10) {
                    if (this.f35764l == null) {
                        yb.h h10 = aVar.h(this, true);
                        this.f35764l = h10;
                        if (h10 != null && !h10.d()) {
                            this.f35763k = this.f35764l;
                        }
                    }
                    return this.f35764l;
                }
                this.f35763k = aVar.h(this, false);
            }
            return this.f35763k;
        } catch (Throwable th) {
            throw th;
        }
    }

    public lc.n q() {
        return this.f35766n;
    }

    public lc.r r() {
        return this.f35762j;
    }

    public lc.s s() {
        return null;
    }

    public String t() {
        return this.f35753a;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        j(stringBuffer);
        return stringBuffer.toString();
    }

    public void u() {
        this.f35759g = (short) (this.f35759g | 4);
    }

    public void v(String str) {
        this.f35753a = str;
    }

    void w(lc.n nVar) {
        this.f35766n = nVar;
    }

    public void x(String str, String str2, lc.u uVar, short s10, short s11, short s12, short s13, boolean z10, n nVar, org.apache.xerces.impl.dv.k kVar, b0 b0Var, bc.f fVar) {
        this.f35754b = str2;
        this.f35755c = uVar;
        this.f35756d = s10;
        this.f35757e = s11;
        this.f35758f = s12;
        this.f35761i = s13;
        if (z10) {
            this.f35759g = (short) (this.f35759g | 1);
        }
        this.f35760h = nVar;
        this.f35762j = b0Var;
        this.f35765m = fVar;
    }
}
