package hc;

import com.google.android.gms.common.api.Api;

/* loaded from: classes3.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    protected a[] f28793a;

    /* renamed from: b, reason: collision with root package name */
    protected int f28794b;

    /* renamed from: c, reason: collision with root package name */
    protected transient int f28795c;

    /* renamed from: d, reason: collision with root package name */
    protected int f28796d;

    /* renamed from: e, reason: collision with root package name */
    protected float f28797e;

    /* renamed from: f, reason: collision with root package name */
    protected final int f28798f;

    /* renamed from: g, reason: collision with root package name */
    protected int[] f28799g;

    protected static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f28800a;

        /* renamed from: b, reason: collision with root package name */
        public final char[] f28801b;

        /* renamed from: c, reason: collision with root package name */
        public a f28802c;

        public a(String str, a aVar) {
            this.f28800a = str.intern();
            char[] cArr = new char[str.length()];
            this.f28801b = cArr;
            str.getChars(0, cArr.length, cArr, 0);
            this.f28802c = aVar;
        }

        public a(char[] cArr, int i10, int i11, a aVar) {
            char[] cArr2 = new char[i11];
            this.f28801b = cArr2;
            System.arraycopy(cArr, i10, cArr2, 0, i11);
            this.f28800a = new String(cArr2).intern();
            this.f28802c = aVar;
        }
    }

    public q() {
        this(101, 0.75f);
    }

    private String c(String str, int i10, int i11) {
        if (this.f28795c < this.f28796d) {
            if (i11 >= this.f28798f) {
                i();
            }
            a aVar = new a(str, this.f28793a[i10]);
            this.f28793a[i10] = aVar;
            this.f28795c++;
            return aVar.f28800a;
        }
        j();
        i10 = e(str) % this.f28794b;
        a aVar2 = new a(str, this.f28793a[i10]);
        this.f28793a[i10] = aVar2;
        this.f28795c++;
        return aVar2.f28800a;
    }

    private String d(char[] cArr, int i10, int i11, int i12, int i13) {
        if (this.f28795c < this.f28796d) {
            if (i13 >= this.f28798f) {
                i();
            }
            a aVar = new a(cArr, i10, i11, this.f28793a[i12]);
            this.f28793a[i12] = aVar;
            this.f28795c++;
            return aVar.f28800a;
        }
        j();
        i12 = f(cArr, i10, i11) % this.f28794b;
        a aVar2 = new a(cArr, i10, i11, this.f28793a[i12]);
        this.f28793a[i12] = aVar2;
        this.f28795c++;
        return aVar2.f28800a;
    }

    private int g(String str) {
        int length = str.length();
        int[] iArr = this.f28799g;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i10 = (i10 * iArr[i11 & 31]) + str.charAt(i11);
        }
        return Integer.MAX_VALUE & i10;
    }

    private int h(char[] cArr, int i10, int i11) {
        int[] iArr = this.f28799g;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 = (i12 * iArr[i13 & 31]) + cArr[i10 + i13];
        }
        return Integer.MAX_VALUE & i12;
    }

    private void k(int i10) {
        a[] aVarArr = this.f28793a;
        int length = aVarArr.length;
        a[] aVarArr2 = new a[i10];
        this.f28796d = (int) (i10 * this.f28797e);
        this.f28793a = aVarArr2;
        this.f28794b = aVarArr2.length;
        while (true) {
            int i11 = length - 1;
            if (length <= 0) {
                return;
            }
            a aVar = aVarArr[i11];
            while (aVar != null) {
                a aVar2 = aVar.f28802c;
                int e10 = e(aVar.f28800a) % i10;
                aVar.f28802c = aVarArr2[e10];
                aVarArr2[e10] = aVar;
                aVar = aVar2;
            }
            length = i11;
        }
    }

    public String a(String str) {
        int e10 = e(str) % this.f28794b;
        int i10 = 0;
        for (a aVar = this.f28793a[e10]; aVar != null; aVar = aVar.f28802c) {
            if (aVar.f28800a.equals(str)) {
                return aVar.f28800a;
            }
            i10++;
        }
        return c(str, e10, i10);
    }

    public String b(char[] cArr, int i10, int i11) {
        int f10 = f(cArr, i10, i11) % this.f28794b;
        int i12 = 0;
        for (a aVar = this.f28793a[f10]; aVar != null; aVar = aVar.f28802c) {
            if (i11 == aVar.f28801b.length) {
                for (int i13 = 0; i13 < i11; i13++) {
                    if (cArr[i10 + i13] == aVar.f28801b[i13]) {
                    }
                }
                return aVar.f28800a;
            }
            i12++;
        }
        return d(cArr, i10, i11, f10, i12);
    }

    public int e(String str) {
        return this.f28799g == null ? str.hashCode() & Api.BaseClientBuilder.API_PRIORITY_OTHER : g(str);
    }

    public int f(char[] cArr, int i10, int i11) {
        if (this.f28799g != null) {
            return h(cArr, i10, i11);
        }
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 = (i12 * 31) + cArr[i10 + i13];
        }
        return Integer.MAX_VALUE & i12;
    }

    protected void i() {
        if (this.f28799g == null) {
            this.f28799g = new int[32];
        }
        m.a(this.f28799g);
        k(this.f28793a.length);
    }

    protected void j() {
        k((this.f28793a.length * 2) + 1);
    }

    public q(int i10, float f10) {
        this.f28793a = null;
        if (i10 < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + i10);
        }
        if (f10 <= 0.0f || Float.isNaN(f10)) {
            throw new IllegalArgumentException("Illegal Load: " + f10);
        }
        i10 = i10 == 0 ? 1 : i10;
        this.f28797e = f10;
        this.f28794b = i10;
        this.f28793a = new a[i10];
        this.f28796d = (int) (i10 * f10);
        this.f28798f = (int) (f10 * 40.0f);
        this.f28795c = 0;
    }
}
