package hc;

import com.google.android.gms.common.api.Api;

/* loaded from: classes3.dex */
public class t implements ic.d {

    /* renamed from: a, reason: collision with root package name */
    protected boolean f28813a;

    /* renamed from: b, reason: collision with root package name */
    protected int f28814b;

    /* renamed from: c, reason: collision with root package name */
    protected int f28815c;

    /* renamed from: d, reason: collision with root package name */
    protected a[] f28816d;

    /* renamed from: e, reason: collision with root package name */
    protected a[] f28817e;

    /* renamed from: f, reason: collision with root package name */
    protected int[] f28818f;

    /* renamed from: g, reason: collision with root package name */
    protected int f28819g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f28820h;

    /* renamed from: i, reason: collision with root package name */
    protected int[] f28821i;

    static class a {

        /* renamed from: b, reason: collision with root package name */
        public String f28823b;

        /* renamed from: c, reason: collision with root package name */
        public String f28824c;

        /* renamed from: d, reason: collision with root package name */
        public String f28825d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f28826e;

        /* renamed from: g, reason: collision with root package name */
        public a f28828g;

        /* renamed from: a, reason: collision with root package name */
        public final ic.c f28822a = new ic.c();

        /* renamed from: f, reason: collision with root package name */
        public ic.a f28827f = new hc.a();

        a() {
        }
    }

    public t() {
        this(101);
    }

    private String B(String str) {
        return str.charAt(0) == '(' ? "NMTOKEN" : str;
    }

    private void E() {
        int i10 = this.f28815c;
        int i11 = this.f28819g;
        while (true) {
            i11 = (i11 << 1) + 1;
            if (i11 < 0) {
                i11 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
                break;
            } else if (i10 <= i11) {
                break;
            }
        }
        this.f28819g = i11;
        this.f28817e = null;
        this.f28814b = 1;
    }

    private int F(String str) {
        return this.f28821i == null ? str.hashCode() : H(str);
    }

    private int G(String str, String str2) {
        int H;
        int H2;
        if (this.f28821i == null) {
            H = str.hashCode();
            H2 = str2.hashCode() * 31;
        } else {
            H = H(str);
            H2 = H(str2) * this.f28821i[32];
        }
        return H + H2;
    }

    private int H(String str) {
        int length = str.length();
        int[] iArr = this.f28821i;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i10 = (i10 * iArr[i11 & 31]) + str.charAt(i11);
        }
        return i10;
    }

    private void J(int i10) {
        L();
        for (int i11 = 0; i11 < i10; i11++) {
            a aVar = this.f28816d[i11];
            int C = C(aVar.f28822a.f29470c);
            int[] iArr = this.f28818f;
            int i12 = iArr[C];
            int i13 = this.f28814b;
            if (i12 != i13) {
                iArr[C] = i13;
                aVar.f28828g = null;
                this.f28817e[C] = aVar;
            } else {
                a[] aVarArr = this.f28817e;
                aVar.f28828g = aVarArr[C];
                aVarArr[C] = aVar;
            }
        }
    }

    private void K(int i10) {
        L();
        for (int i11 = 0; i11 < i10; i11++) {
            a aVar = this.f28816d[i11];
            ic.c cVar = aVar.f28822a;
            int D = D(cVar.f29469b, cVar.f29471d);
            int[] iArr = this.f28818f;
            int i12 = iArr[D];
            int i13 = this.f28814b;
            if (i12 != i13) {
                iArr[D] = i13;
                aVar.f28828g = null;
                this.f28817e[D] = aVar;
            } else {
                a[] aVarArr = this.f28817e;
                aVar.f28828g = aVarArr[D];
                aVarArr[D] = aVar;
            }
        }
    }

    private void M(int i10) {
        if (this.f28821i == null) {
            this.f28821i = new int[33];
        }
        m.a(this.f28821i);
        J(i10);
    }

    private void N(int i10) {
        if (this.f28821i == null) {
            this.f28821i = new int[33];
        }
        m.a(this.f28821i);
        K(i10);
    }

    private ic.c v() {
        this.f28820h = false;
        L();
        int i10 = this.f28815c;
        a[] aVarArr = this.f28816d;
        a[] aVarArr2 = this.f28817e;
        int[] iArr = this.f28818f;
        int i11 = this.f28814b;
        for (int i12 = 0; i12 < i10; i12++) {
            a aVar = aVarArr[i12];
            ic.c cVar = aVar.f28822a;
            int D = D(cVar.f29469b, cVar.f29471d);
            if (iArr[D] != i11) {
                iArr[D] = i11;
                aVar.f28828g = null;
                aVarArr2[D] = aVar;
            } else {
                a aVar2 = aVarArr2[D];
                int i13 = 0;
                while (aVar2 != null) {
                    ic.c cVar2 = aVar2.f28822a;
                    String str = cVar2.f29469b;
                    ic.c cVar3 = aVar.f28822a;
                    if (str == cVar3.f29469b && cVar2.f29471d == cVar3.f29471d) {
                        return cVar3;
                    }
                    aVar2 = aVar2.f28828g;
                    i13++;
                }
                if (i13 >= 40) {
                    N(i12 + 1);
                    i11 = this.f28814b;
                } else {
                    aVar.f28828g = aVarArr2[D];
                    aVarArr2[D] = aVar;
                }
            }
        }
        return null;
    }

    public int A(String str, String str2) {
        for (int i10 = 0; i10 < this.f28815c; i10++) {
            ic.c cVar = this.f28816d[i10].f28822a;
            if (cVar.f29469b == str2 && cVar.f29471d == str) {
                return i10;
            }
        }
        return -1;
    }

    protected int C(String str) {
        return (F(str) & Api.BaseClientBuilder.API_PRIORITY_OTHER) % this.f28819g;
    }

    protected int D(String str, String str2) {
        return ((str2 == null ? F(str) : G(str, str2)) & Api.BaseClientBuilder.API_PRIORITY_OTHER) % this.f28819g;
    }

    protected void I() {
        J(this.f28815c);
    }

    protected void L() {
        if (this.f28815c > this.f28819g) {
            E();
        }
        if (this.f28817e != null) {
            w();
            return;
        }
        int i10 = this.f28819g;
        this.f28817e = new a[i10];
        this.f28818f = new int[i10];
    }

    public void O(boolean z10) {
        this.f28813a = z10;
    }

    public void P(int i10, String str) {
        this.f28816d[i10].f28822a.f29471d = str;
    }

    @Override // ic.d
    public String a(int i10) {
        if (!this.f28813a) {
            return "";
        }
        if (i10 < 0 || i10 >= this.f28815c) {
            return null;
        }
        return this.f28816d[i10].f28822a.f29469b;
    }

    @Override // ic.d
    public String b(String str) {
        int x10 = x(str);
        if (x10 != -1) {
            return this.f28816d[x10].f28824c;
        }
        return null;
    }

    @Override // ic.d
    public String c(int i10) {
        if (i10 < 0 || i10 >= this.f28815c) {
            return null;
        }
        String str = this.f28816d[i10].f28822a.f29470c;
        return str != null ? str : "";
    }

    @Override // ic.d
    public String d(int i10) {
        if (i10 < 0 || i10 >= this.f28815c) {
            return null;
        }
        return this.f28816d[i10].f28822a.f29471d;
    }

    @Override // ic.d
    public String e(int i10) {
        if (i10 < 0 || i10 >= this.f28815c) {
            return null;
        }
        return this.f28816d[i10].f28824c;
    }

    @Override // ic.d
    public void f() {
        this.f28815c = 0;
    }

    @Override // ic.d
    public void g(int i10, boolean z10) {
        this.f28816d[i10].f28826e = z10;
    }

    @Override // ic.d
    public int getLength() {
        return this.f28815c;
    }

    @Override // ic.d
    public String getType(int i10) {
        if (i10 < 0 || i10 >= this.f28815c) {
            return null;
        }
        return B(this.f28816d[i10].f28823b);
    }

    @Override // ic.d
    public void h(int i10, String str) {
        a aVar = this.f28816d[i10];
        aVar.f28824c = str;
        aVar.f28825d = str;
    }

    @Override // ic.d
    public String i(String str, String str2) {
        int y10 = y(str, str2);
        if (y10 != -1) {
            return e(y10);
        }
        return null;
    }

    @Override // ic.d
    public ic.a j(int i10) {
        if (i10 < 0 || i10 >= this.f28815c) {
            return null;
        }
        return this.f28816d[i10].f28827f;
    }

    @Override // ic.d
    public String k(int i10) {
        return this.f28816d[i10].f28825d;
    }

    @Override // ic.d
    public void l(int i10) {
        this.f28820h = false;
        if (i10 < this.f28815c - 1) {
            a[] aVarArr = this.f28816d;
            a aVar = aVarArr[i10];
            System.arraycopy(aVarArr, i10 + 1, aVarArr, i10, (r0 - i10) - 1);
            this.f28816d[this.f28815c - 1] = aVar;
        }
        this.f28815c--;
    }

    @Override // ic.d
    public boolean m(int i10) {
        return this.f28816d[i10].f28826e;
    }

    @Override // ic.d
    public void n(int i10, ic.c cVar) {
        this.f28816d[i10].f28822a.b(cVar);
    }

    @Override // ic.d
    public int o(ic.c cVar, String str, String str2) {
        int z10;
        int i10;
        int i11;
        if (this.f28815c < 20) {
            String str3 = cVar.f29471d;
            z10 = (str3 == null || str3.length() == 0) ? z(cVar.f29470c) : A(cVar.f29471d, cVar.f29469b);
            if (z10 == -1) {
                z10 = this.f28815c;
                this.f28815c = z10 + 1;
                a[] aVarArr = this.f28816d;
                if (z10 == aVarArr.length) {
                    int length = aVarArr.length + 4;
                    a[] aVarArr2 = new a[length];
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, aVarArr.length);
                    for (int length2 = this.f28816d.length; length2 < length; length2++) {
                        aVarArr2[length2] = new a();
                    }
                    this.f28816d = aVarArr2;
                }
            }
        } else {
            String str4 = cVar.f29471d;
            if (str4 == null || str4.length() == 0 || (z10 = A(cVar.f29471d, cVar.f29469b)) == -1) {
                if (!this.f28820h || (i11 = this.f28815c) == 20 || (i11 > 20 && i11 > this.f28819g)) {
                    I();
                    this.f28820h = true;
                }
                int C = C(cVar.f29470c);
                if (this.f28818f[C] != this.f28814b) {
                    i10 = this.f28815c;
                    this.f28815c = i10 + 1;
                    a[] aVarArr3 = this.f28816d;
                    if (i10 == aVarArr3.length) {
                        int length3 = aVarArr3.length << 1;
                        a[] aVarArr4 = new a[length3];
                        System.arraycopy(aVarArr3, 0, aVarArr4, 0, aVarArr3.length);
                        for (int length4 = this.f28816d.length; length4 < length3; length4++) {
                            aVarArr4[length4] = new a();
                        }
                        this.f28816d = aVarArr4;
                    }
                    this.f28818f[C] = this.f28814b;
                    a aVar = this.f28816d[i10];
                    aVar.f28828g = null;
                    this.f28817e[C] = aVar;
                } else {
                    a aVar2 = this.f28817e[C];
                    int i12 = 0;
                    while (aVar2 != null && aVar2.f28822a.f29470c != cVar.f29470c) {
                        aVar2 = aVar2.f28828g;
                        i12++;
                    }
                    if (aVar2 == null) {
                        i10 = this.f28815c;
                        this.f28815c = i10 + 1;
                        a[] aVarArr5 = this.f28816d;
                        if (i10 == aVarArr5.length) {
                            int length5 = aVarArr5.length << 1;
                            a[] aVarArr6 = new a[length5];
                            System.arraycopy(aVarArr5, 0, aVarArr6, 0, aVarArr5.length);
                            for (int length6 = this.f28816d.length; length6 < length5; length6++) {
                                aVarArr6[length6] = new a();
                            }
                            this.f28816d = aVarArr6;
                        }
                        if (i12 >= 40) {
                            this.f28816d[i10].f28822a.b(cVar);
                            M(this.f28815c);
                        } else {
                            a aVar3 = this.f28816d[i10];
                            a[] aVarArr7 = this.f28817e;
                            aVar3.f28828g = aVarArr7[C];
                            aVarArr7[C] = aVar3;
                        }
                    } else {
                        z10 = z(cVar.f29470c);
                    }
                }
                z10 = i10;
            }
        }
        a aVar4 = this.f28816d[z10];
        aVar4.f28822a.b(cVar);
        aVar4.f28823b = str;
        aVar4.f28824c = str2;
        aVar4.f28825d = str2;
        aVar4.f28826e = false;
        aVar4.f28827f.i();
        return z10;
    }

    @Override // ic.d
    public void p(int i10, String str) {
        this.f28816d[i10].f28823b = str;
    }

    @Override // ic.d
    public void q(int i10, String str) {
        if (str == null) {
            str = this.f28816d[i10].f28824c;
        }
        this.f28816d[i10].f28825d = str;
    }

    @Override // ic.d
    public String r(int i10) {
        if (i10 < 0 || i10 >= this.f28815c) {
            return null;
        }
        String str = this.f28816d[i10].f28822a.f29468a;
        return str != null ? str : "";
    }

    @Override // ic.d
    public void s(int i10, ic.c cVar) {
        cVar.b(this.f28816d[i10].f28822a);
    }

    public void t(ic.c cVar, String str, String str2) {
        int i10 = this.f28815c;
        int i11 = i10 + 1;
        this.f28815c = i11;
        a[] aVarArr = this.f28816d;
        if (i10 == aVarArr.length) {
            a[] aVarArr2 = new a[i11 < 20 ? aVarArr.length + 4 : aVarArr.length << 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, aVarArr.length);
            for (int length = this.f28816d.length; length < aVarArr2.length; length++) {
                aVarArr2[length] = new a();
            }
            this.f28816d = aVarArr2;
        }
        a aVar = this.f28816d[i10];
        aVar.f28822a.b(cVar);
        aVar.f28823b = str;
        aVar.f28824c = str2;
        aVar.f28825d = str2;
        aVar.f28826e = false;
        aVar.f28827f.i();
    }

    public ic.c u() {
        int i10 = this.f28815c;
        if (i10 > 20) {
            return v();
        }
        a[] aVarArr = this.f28816d;
        int i11 = 0;
        while (i11 < i10 - 1) {
            a aVar = aVarArr[i11];
            i11++;
            for (int i12 = i11; i12 < i10; i12++) {
                a aVar2 = aVarArr[i12];
                ic.c cVar = aVar.f28822a;
                String str = cVar.f29469b;
                ic.c cVar2 = aVar2.f28822a;
                if (str == cVar2.f29469b && cVar.f29471d == cVar2.f29471d) {
                    return cVar2;
                }
            }
        }
        return null;
    }

    protected void w() {
        int i10 = this.f28814b + 1;
        this.f28814b = i10;
        if (i10 < 0) {
            if (this.f28818f != null) {
                for (int i11 = this.f28819g - 1; i11 >= 0; i11--) {
                    this.f28818f[i11] = 0;
                }
            }
            this.f28814b = 1;
        }
    }

    public int x(String str) {
        for (int i10 = 0; i10 < this.f28815c; i10++) {
            String str2 = this.f28816d[i10].f28822a.f29470c;
            if (str2 != null && str2.equals(str)) {
                return i10;
            }
        }
        return -1;
    }

    public int y(String str, String str2) {
        String str3;
        for (int i10 = 0; i10 < this.f28815c; i10++) {
            a aVar = this.f28816d[i10];
            String str4 = aVar.f28822a.f29469b;
            if (str4 != null && str4.equals(str2) && (str == (str3 = aVar.f28822a.f29471d) || (str != null && str3 != null && str3.equals(str)))) {
                return i10;
            }
        }
        return -1;
    }

    public int z(String str) {
        for (int i10 = 0; i10 < this.f28815c; i10++) {
            if (this.f28816d[i10].f28822a.f29470c == str) {
                return i10;
            }
        }
        return -1;
    }

    public t(int i10) {
        this.f28813a = true;
        this.f28814b = 1;
        this.f28816d = new a[4];
        this.f28819g = i10;
        int i11 = 0;
        while (true) {
            a[] aVarArr = this.f28816d;
            if (i11 >= aVarArr.length) {
                return;
            }
            aVarArr[i11] = new a();
            i11++;
        }
    }
}
