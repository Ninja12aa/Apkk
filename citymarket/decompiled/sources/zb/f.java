package zb;

import he.m;
import he.n;

/* loaded from: classes3.dex */
public class f extends c {

    /* renamed from: g, reason: collision with root package name */
    i f36998g;

    /* renamed from: h, reason: collision with root package name */
    he.a[] f36999h;

    /* renamed from: i, reason: collision with root package name */
    int f37000i = -1;

    /* renamed from: j, reason: collision with root package name */
    int f37001j = -1;

    /* renamed from: k, reason: collision with root package name */
    int f37002k = -1;

    /* renamed from: l, reason: collision with root package name */
    int f37003l;

    /* renamed from: m, reason: collision with root package name */
    int f37004m;

    /* renamed from: n, reason: collision with root package name */
    int f37005n;

    /* renamed from: o, reason: collision with root package name */
    String f37006o;

    /* renamed from: p, reason: collision with root package name */
    String f37007p;

    public f(int i10, int i11, int i12) {
        this.f37013e = (short) 1;
        this.f37003l = i10;
        this.f37004m = i11;
        this.f37005n = i12;
    }

    private static boolean s(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    @Override // he.j
    public String b(String str) {
        int i10 = 0;
        while (true) {
            he.a[] aVarArr = this.f36999h;
            if (i10 >= aVarArr.length) {
                return "";
            }
            if (aVarArr[i10].getName().equals(str)) {
                return this.f36999h[i10].getValue();
            }
            i10++;
        }
    }

    @Override // he.j
    public he.a c0(String str, String str2) {
        int i10 = 0;
        while (true) {
            he.a[] aVarArr = this.f36999h;
            if (i10 >= aVarArr.length) {
                return null;
            }
            if (aVarArr[i10].getName().equals(str2) && s(this.f36999h[i10].P(), str)) {
                return this.f36999h[i10];
            }
            i10++;
        }
    }

    @Override // zb.d, he.n
    public m e() {
        return new g(this.f36999h);
    }

    @Override // zb.d, he.n
    public n g0() {
        int i10 = this.f37001j;
        if (i10 == 1) {
            return null;
        }
        return this.f36998g.f37015h[this.f37000i][i10 - 1];
    }

    @Override // zb.d, he.n
    public n getFirstChild() {
        int i10 = this.f37002k;
        if (i10 == -1) {
            return null;
        }
        return this.f36998g.f37015h[i10][1];
    }

    public String h() {
        return this.f37006o;
    }

    @Override // zb.d, he.n
    public n h0() {
        if (this.f37002k == -1) {
            return null;
        }
        int i10 = 1;
        while (true) {
            h[] hVarArr = this.f36998g.f37015h[this.f37002k];
            if (i10 >= hVarArr.length) {
                if (i10 == 1) {
                    i10++;
                }
                return hVarArr[i10 - 1];
            }
            if (hVarArr[i10] == null) {
                return hVarArr[i10 - 1];
            }
            i10++;
        }
    }

    public int i() {
        return this.f37005n;
    }

    @Override // zb.d, he.n
    public n m() {
        int i10 = this.f37001j;
        h[] hVarArr = this.f36998g.f37015h[this.f37000i];
        if (i10 == hVarArr.length - 1) {
            return null;
        }
        return hVarArr[i10 + 1];
    }

    @Override // he.j
    public String n(String str, String str2) {
        int i10 = 0;
        while (true) {
            he.a[] aVarArr = this.f36999h;
            if (i10 >= aVarArr.length) {
                return "";
            }
            if (aVarArr[i10].T().equals(str2) && s(this.f36999h[i10].P(), str)) {
                return this.f36999h[i10].getValue();
            }
            i10++;
        }
    }

    @Override // he.j
    public he.a n0(String str) {
        int i10 = 0;
        while (true) {
            he.a[] aVarArr = this.f36999h;
            if (i10 >= aVarArr.length) {
                return null;
            }
            if (aVarArr[i10].getName().equals(str)) {
                return this.f36999h[i10];
            }
            i10++;
        }
    }

    public int o() {
        return this.f37004m;
    }

    public int p() {
        return this.f37003l;
    }

    @Override // he.j
    public void p0(String str, String str2) {
        int i10 = 0;
        while (true) {
            he.a[] aVarArr = this.f36999h;
            if (i10 >= aVarArr.length) {
                return;
            }
            if (aVarArr[i10].getName().equals(str)) {
                this.f36999h[i10].i0(str2);
                return;
            }
            i10++;
        }
    }

    public String q() {
        return this.f37007p;
    }

    @Override // zb.d, he.n
    public he.g r0() {
        return this.f36998g;
    }

    @Override // zb.d, he.n
    public boolean w0() {
        return this.f37002k != -1;
    }

    @Override // zb.d, he.n
    public n z() {
        return this.f36998g.f37015h[this.f37000i][0];
    }
}
