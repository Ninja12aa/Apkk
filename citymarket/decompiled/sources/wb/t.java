package wb;

import com.fasterxml.jackson.core.JsonFactory;

/* loaded from: classes3.dex */
public class t implements lc.j {

    /* renamed from: a, reason: collision with root package name */
    public String f35774a = null;

    /* renamed from: b, reason: collision with root package name */
    public String f35775b = null;

    /* renamed from: c, reason: collision with root package name */
    public lc.u f35776c = null;

    /* renamed from: d, reason: collision with root package name */
    public ic.c f35777d = null;

    /* renamed from: e, reason: collision with root package name */
    short f35778e = 0;

    /* renamed from: f, reason: collision with root package name */
    public short f35779f = 0;

    /* renamed from: g, reason: collision with root package name */
    p f35780g = null;

    /* renamed from: h, reason: collision with root package name */
    public short f35781h = 0;

    /* renamed from: i, reason: collision with root package name */
    public short f35782i = 0;

    /* renamed from: j, reason: collision with root package name */
    public lc.q f35783j = null;

    /* renamed from: k, reason: collision with root package name */
    public org.apache.xerces.impl.dv.h f35784k = null;

    /* renamed from: l, reason: collision with root package name */
    public t f35785l = null;

    /* renamed from: m, reason: collision with root package name */
    int f35786m = 0;

    /* renamed from: n, reason: collision with root package name */
    xb.c[] f35787n = new xb.c[2];

    /* renamed from: o, reason: collision with root package name */
    private lc.n f35788o = null;

    /* renamed from: p, reason: collision with root package name */
    private String f35789p = null;

    static final xb.c[] o(xb.c[] cVarArr, int i10) {
        xb.c[] cVarArr2 = new xb.c[i10];
        System.arraycopy(cVarArr, 0, cVarArr2, 0, Math.min(cVarArr.length, i10));
        return cVarArr2;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // lc.p
    public String getName() {
        return this.f35774a;
    }

    public int hashCode() {
        int hashCode = this.f35774a.hashCode();
        String str = this.f35775b;
        return str != null ? (hashCode << 16) + str.hashCode() : hashCode;
    }

    @Override // lc.p
    public String i() {
        return this.f35775b;
    }

    public void j(xb.c cVar) {
        int i10 = this.f35786m;
        xb.c[] cVarArr = this.f35787n;
        if (i10 == cVarArr.length) {
            this.f35787n = o(cVarArr, i10 * 2);
        }
        xb.c[] cVarArr2 = this.f35787n;
        int i11 = this.f35786m;
        this.f35786m = i11 + 1;
        cVarArr2[i11] = cVar;
    }

    public boolean k() {
        return (this.f35778e & 8) != 0;
    }

    public short l() {
        return (short) (this.f35778e & 3);
    }

    public lc.n m() {
        return this.f35788o;
    }

    public boolean n() {
        return (this.f35778e & 4) != 0;
    }

    public void p(short s10) {
        short s11 = this.f35778e;
        this.f35778e = (short) ((s10 & 3) | ((short) (s11 ^ (s11 & 3))));
    }

    public void q() {
        this.f35778e = (short) (this.f35778e | 8);
    }

    public void r() {
        this.f35779f = (short) 1;
    }

    public void s(p pVar) {
        this.f35779f = (short) 2;
        this.f35780g = pVar;
    }

    public void t() {
        this.f35778e = (short) (this.f35778e | 4);
    }

    public String toString() {
        String str;
        if (this.f35789p == null) {
            String str2 = this.f35775b;
            if (str2 != null) {
                int length = str2.length();
                String str3 = this.f35774a;
                StringBuffer stringBuffer = new StringBuffer(length + (str3 != null ? str3.length() : 4) + 3);
                stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
                stringBuffer.append(this.f35775b);
                stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
                stringBuffer.append(':');
                stringBuffer.append(this.f35774a);
                str = stringBuffer.toString();
            } else {
                str = this.f35774a;
            }
            this.f35789p = str;
        }
        return this.f35789p;
    }

    void u(lc.n nVar) {
        this.f35788o = nVar;
    }
}
