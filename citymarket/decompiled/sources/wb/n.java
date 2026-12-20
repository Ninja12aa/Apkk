package wb;

/* loaded from: classes3.dex */
public class n implements lc.p {

    /* renamed from: g, reason: collision with root package name */
    public lc.q f35745g;

    /* renamed from: a, reason: collision with root package name */
    public String f35739a = null;

    /* renamed from: b, reason: collision with root package name */
    public String f35740b = null;

    /* renamed from: c, reason: collision with root package name */
    int f35741c = 0;

    /* renamed from: d, reason: collision with root package name */
    o[] f35742d = new o[5];

    /* renamed from: e, reason: collision with root package name */
    public c0 f35743e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f35744f = null;

    /* renamed from: h, reason: collision with root package name */
    protected bc.f f35746h = null;

    /* renamed from: i, reason: collision with root package name */
    private lc.n f35747i = null;

    static final o[] q(o[] oVarArr, int i10) {
        o[] oVarArr2 = new o[i10];
        System.arraycopy(oVarArr, 0, oVarArr2, 0, Math.min(oVarArr.length, i10));
        return oVarArr2;
    }

    @Override // lc.p
    public String getName() {
        return this.f35739a;
    }

    @Override // lc.p
    public String i() {
        return this.f35740b;
    }

    public String j(o oVar) {
        if (oVar.f35749b != 2) {
            oVar.f35748a.getClass();
            throw null;
        }
        int i10 = this.f35741c;
        o[] oVarArr = this.f35742d;
        if (i10 == oVarArr.length) {
            this.f35742d = q(oVarArr, i10 * 2);
        }
        o[] oVarArr2 = this.f35742d;
        int i11 = this.f35741c;
        this.f35741c = i11 + 1;
        oVarArr2[i11] = oVar;
        return null;
    }

    public lc.h k(String str, String str2) {
        for (int i10 = 0; i10 < this.f35741c; i10++) {
            o oVar = this.f35742d[i10];
            m mVar = oVar.f35748a;
            if (mVar.f35731b == str && mVar.f35730a == str2) {
                return oVar;
            }
        }
        return null;
    }

    public lc.h l(String str, String str2) {
        for (int i10 = 0; i10 < this.f35741c; i10++) {
            o oVar = this.f35742d[i10];
            m mVar = oVar.f35748a;
            if (mVar.f35731b == str && mVar.f35730a == str2 && oVar.f35749b != 2) {
                return oVar;
            }
        }
        return null;
    }

    public lc.q m() {
        if (this.f35746h == null) {
            this.f35746h = this.f35741c > 0 ? new bc.f(this.f35742d, this.f35741c) : bc.f.f5314c;
        }
        return this.f35746h;
    }

    public lc.n n() {
        return this.f35747i;
    }

    public void o() {
        int i10 = this.f35741c;
        if (i10 == 0) {
            return;
        }
        o[] oVarArr = new o[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < this.f35741c; i12++) {
            o oVar = this.f35742d[i12];
            if (oVar.f35749b != 2) {
                oVarArr[i11] = oVar;
                i11++;
            }
        }
        this.f35742d = oVarArr;
        this.f35741c = i11;
    }

    public void p(lc.h hVar, o oVar) {
        for (int i10 = 0; i10 < this.f35741c; i10++) {
            o[] oVarArr = this.f35742d;
            if (oVarArr[i10] == hVar) {
                oVarArr[i10] = oVar;
            }
        }
    }

    void r(lc.n nVar) {
        this.f35747i = nVar;
    }

    public Object[] s(String str, n nVar) {
        for (int i10 = 0; i10 < this.f35741c; i10++) {
            o oVar = this.f35742d[i10];
            m mVar = oVar.f35748a;
            o oVar2 = (o) nVar.k(mVar.f35731b, mVar.f35730a);
            if (oVar2 == null) {
                c0 c0Var = nVar.f35743e;
                if (c0Var == null) {
                    return new Object[]{str, mVar.f35730a, "derivation-ok-restriction.2.2.a"};
                }
                if (!c0Var.j(mVar.f35731b)) {
                    Object[] objArr = new Object[4];
                    objArr[0] = str;
                    objArr[1] = mVar.f35730a;
                    String str2 = mVar.f35731b;
                    if (str2 == null) {
                        str2 = "";
                    }
                    objArr[2] = str2;
                    objArr[3] = "derivation-ok-restriction.2.2.b";
                    return objArr;
                }
            } else {
                if (oVar2.j() && !oVar.j()) {
                    Object[] objArr2 = new Object[4];
                    objArr2[0] = str;
                    objArr2[1] = mVar.f35730a;
                    objArr2[2] = oVar.f35749b == 0 ? "optional" : "prohibited";
                    objArr2[3] = "derivation-ok-restriction.2.1.1";
                    return objArr2;
                }
                if (oVar.f35749b != 2) {
                    oVar2.f35748a.getClass();
                    throw null;
                }
            }
        }
        for (int i11 = 0; i11 < nVar.f35741c; i11++) {
            o oVar3 = nVar.f35742d[i11];
            if (oVar3.f35749b == 1) {
                m mVar2 = oVar3.f35748a;
                if (k(mVar2.f35731b, mVar2.f35730a) == null) {
                    return new Object[]{str, oVar3.f35748a.f35730a, "derivation-ok-restriction.3"};
                }
            }
        }
        c0 c0Var2 = this.f35743e;
        if (c0Var2 != null) {
            c0 c0Var3 = nVar.f35743e;
            if (c0Var3 == null) {
                return new Object[]{str, "derivation-ok-restriction.4.1"};
            }
            if (!c0Var2.o(c0Var3)) {
                return new Object[]{str, "derivation-ok-restriction.4.2"};
            }
            if (this.f35743e.t(nVar.f35743e)) {
                return new Object[]{str, this.f35743e.m(), nVar.f35743e.m(), "derivation-ok-restriction.4.3"};
            }
        }
        return null;
    }
}
