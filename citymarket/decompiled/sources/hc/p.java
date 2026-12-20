package hc;

import com.google.android.gms.common.api.Api;

/* loaded from: classes3.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    protected int f28786a;

    /* renamed from: b, reason: collision with root package name */
    protected a[] f28787b;

    /* renamed from: c, reason: collision with root package name */
    protected int f28788c;

    /* renamed from: d, reason: collision with root package name */
    protected int[] f28789d;

    protected static final class a {

        /* renamed from: a, reason: collision with root package name */
        public Object f28790a;

        /* renamed from: b, reason: collision with root package name */
        public Object f28791b;

        /* renamed from: c, reason: collision with root package name */
        public a f28792c;

        public a() {
            this.f28790a = null;
            this.f28791b = null;
            this.f28792c = null;
        }

        public a a() {
            a aVar = new a();
            aVar.f28790a = this.f28790a;
            aVar.f28791b = this.f28791b;
            a aVar2 = this.f28792c;
            if (aVar2 != null) {
                aVar.f28792c = aVar2.a();
            }
            return aVar;
        }

        public a(Object obj, Object obj2, a aVar) {
            this.f28790a = obj;
            this.f28791b = obj2;
            this.f28792c = aVar;
        }
    }

    public p() {
        this(101);
    }

    private int f(String str) {
        int length = str.length();
        int[] iArr = this.f28789d;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i10 = (i10 * iArr[i11 & 31]) + str.charAt(i11);
        }
        return Integer.MAX_VALUE & i10;
    }

    private void k(int i10) {
        a[] aVarArr = this.f28787b;
        int length = aVarArr.length;
        a[] aVarArr2 = new a[i10];
        this.f28787b = aVarArr2;
        this.f28786a = aVarArr2.length;
        while (true) {
            int i11 = length - 1;
            if (length <= 0) {
                return;
            }
            a aVar = aVarArr[i11];
            while (aVar != null) {
                a aVar2 = aVar.f28792c;
                int e10 = e(aVar.f28790a) % i10;
                aVar.f28792c = aVarArr2[e10];
                aVarArr2[e10] = aVar;
                aVar = aVar2;
            }
            length = i11;
        }
    }

    public void a() {
        for (int i10 = 0; i10 < this.f28786a; i10++) {
            this.f28787b[i10] = null;
        }
        this.f28788c = 0;
        this.f28789d = null;
    }

    public Object b(Object obj) {
        a l10 = l(obj, e(obj) % this.f28786a);
        if (l10 != null) {
            return l10.f28791b;
        }
        return null;
    }

    public int c() {
        return this.f28788c;
    }

    public int d(Object[] objArr, int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f28786a && i11 < this.f28788c; i12++) {
            for (a aVar = this.f28787b[i12]; aVar != null; aVar = aVar.f28792c) {
                objArr[i10 + i11] = aVar.f28791b;
                i11++;
            }
        }
        return this.f28788c;
    }

    protected int e(Object obj) {
        return (this.f28789d == null || !(obj instanceof String)) ? obj.hashCode() & Api.BaseClientBuilder.API_PRIORITY_OTHER : f((String) obj);
    }

    public p g() {
        p pVar = new p(this.f28786a);
        pVar.f28788c = this.f28788c;
        int[] iArr = this.f28789d;
        pVar.f28789d = iArr != null ? (int[]) iArr.clone() : null;
        for (int i10 = 0; i10 < this.f28786a; i10++) {
            a aVar = this.f28787b[i10];
            if (aVar != null) {
                pVar.f28787b[i10] = aVar.a();
            }
        }
        return pVar;
    }

    public void h(Object obj, Object obj2) {
        int e10 = e(obj);
        int i10 = e10 % this.f28786a;
        int i11 = 0;
        for (a aVar = this.f28787b[i10]; aVar != null; aVar = aVar.f28792c) {
            if (obj.equals(aVar.f28790a)) {
                aVar.f28791b = obj2;
                return;
            }
            i11++;
        }
        if (this.f28788c < this.f28786a) {
            if (i11 >= 40 && (obj instanceof String)) {
                i();
                e10 = e(obj);
            }
            this.f28787b[i10] = new a(obj, obj2, this.f28787b[i10]);
            this.f28788c++;
        }
        j();
        i10 = e10 % this.f28786a;
        this.f28787b[i10] = new a(obj, obj2, this.f28787b[i10]);
        this.f28788c++;
    }

    protected void i() {
        if (this.f28789d == null) {
            this.f28789d = new int[32];
        }
        m.a(this.f28789d);
        k(this.f28787b.length);
    }

    protected void j() {
        k((this.f28787b.length << 1) + 1);
    }

    protected a l(Object obj, int i10) {
        for (a aVar = this.f28787b[i10]; aVar != null; aVar = aVar.f28792c) {
            if (obj.equals(aVar.f28790a)) {
                return aVar;
            }
        }
        return null;
    }

    public p(int i10) {
        this.f28788c = 0;
        this.f28786a = i10;
        this.f28787b = new a[i10];
    }
}
