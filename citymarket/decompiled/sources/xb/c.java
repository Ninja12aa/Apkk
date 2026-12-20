package xb;

import lc.p;
import wb.l;

/* loaded from: classes3.dex */
public abstract class c implements p {

    /* renamed from: a, reason: collision with root package name */
    protected short f36183a;

    /* renamed from: b, reason: collision with root package name */
    protected final String f36184b;

    /* renamed from: c, reason: collision with root package name */
    protected final String f36185c;

    /* renamed from: d, reason: collision with root package name */
    protected final String f36186d;

    /* renamed from: e, reason: collision with root package name */
    protected e f36187e;

    /* renamed from: f, reason: collision with root package name */
    protected int f36188f;

    /* renamed from: g, reason: collision with root package name */
    protected a[] f36189g;

    /* renamed from: h, reason: collision with root package name */
    protected l[] f36190h = null;

    /* renamed from: i, reason: collision with root package name */
    protected int f36191i;

    protected c(String str, String str2, String str3) {
        this.f36184b = str;
        this.f36185c = str2;
        this.f36186d = str3;
    }

    static final a[] r(a[] aVarArr, int i10) {
        a[] aVarArr2 = new a[i10];
        System.arraycopy(aVarArr, 0, aVarArr2, 0, aVarArr.length);
        return aVarArr2;
    }

    @Override // lc.p
    public String getName() {
        return this.f36185c;
    }

    @Override // lc.p
    public String i() {
        return this.f36184b;
    }

    public void j(l lVar) {
        if (lVar == null) {
            return;
        }
        l[] lVarArr = this.f36190h;
        if (lVarArr == null) {
            this.f36190h = new l[2];
        } else {
            int i10 = this.f36191i;
            if (i10 == lVarArr.length) {
                l[] lVarArr2 = new l[i10 << 1];
                System.arraycopy(lVarArr, 0, lVarArr2, 0, i10);
                this.f36190h = lVarArr2;
            }
        }
        l[] lVarArr3 = this.f36190h;
        int i11 = this.f36191i;
        this.f36191i = i11 + 1;
        lVarArr3[i11] = lVar;
    }

    public void k(a aVar) {
        a[] aVarArr = this.f36189g;
        if (aVarArr == null) {
            this.f36189g = new a[4];
        } else {
            int i10 = this.f36188f;
            if (i10 == aVarArr.length) {
                this.f36189g = r(aVarArr, i10 * 2);
            }
        }
        a[] aVarArr2 = this.f36189g;
        int i11 = this.f36188f;
        this.f36188f = i11 + 1;
        aVarArr2[i11] = aVar;
    }

    public short l() {
        return this.f36183a;
    }

    public String m() {
        return this.f36186d;
    }

    public a n(int i10) {
        return this.f36189g[i10];
    }

    public int o() {
        return this.f36188f;
    }

    public String p() {
        return this.f36185c;
    }

    public e q() {
        return this.f36187e;
    }

    public void s(e eVar) {
        this.f36187e = eVar;
    }

    public String toString() {
        String obj = super.toString();
        int lastIndexOf = obj.lastIndexOf(36);
        return (lastIndexOf == -1 && (lastIndexOf = obj.lastIndexOf(46)) == -1) ? obj : obj.substring(lastIndexOf + 1);
    }
}
