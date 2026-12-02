package androidx.constraintlayout.core;

import java.util.Arrays;
import java.util.HashSet;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f implements Comparable {

    /* renamed from: u, reason: collision with root package name */
    private static int f1950u = 1;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1951b;

    /* renamed from: e, reason: collision with root package name */
    private String f1952e;

    /* renamed from: i, reason: collision with root package name */
    public float f1956i;

    /* renamed from: m, reason: collision with root package name */
    a f1960m;

    /* renamed from: f, reason: collision with root package name */
    public int f1953f = -1;

    /* renamed from: g, reason: collision with root package name */
    int f1954g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f1955h = 0;

    /* renamed from: j, reason: collision with root package name */
    public boolean f1957j = false;

    /* renamed from: k, reason: collision with root package name */
    float[] f1958k = new float[9];

    /* renamed from: l, reason: collision with root package name */
    float[] f1959l = new float[9];

    /* renamed from: n, reason: collision with root package name */
    ArrayRow[] f1961n = new ArrayRow[16];

    /* renamed from: o, reason: collision with root package name */
    int f1962o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f1963p = 0;

    /* renamed from: q, reason: collision with root package name */
    boolean f1964q = false;

    /* renamed from: r, reason: collision with root package name */
    int f1965r = -1;

    /* renamed from: s, reason: collision with root package name */
    float f1966s = 0.0f;

    /* renamed from: t, reason: collision with root package name */
    HashSet f1967t = null;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public f(a aVar, String str) {
        this.f1960m = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c() {
        f1950u++;
    }

    public final void a(ArrayRow arrayRow) {
        int i6 = 0;
        while (true) {
            int i7 = this.f1962o;
            if (i6 < i7) {
                if (this.f1961n[i6] == arrayRow) {
                    return;
                } else {
                    i6++;
                }
            } else {
                ArrayRow[] arrayRowArr = this.f1961n;
                if (i7 >= arrayRowArr.length) {
                    this.f1961n = (ArrayRow[]) Arrays.copyOf(arrayRowArr, arrayRowArr.length * 2);
                }
                ArrayRow[] arrayRowArr2 = this.f1961n;
                int i8 = this.f1962o;
                arrayRowArr2[i8] = arrayRow;
                this.f1962o = i8 + 1;
                return;
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        return this.f1953f - fVar.f1953f;
    }

    public final void d(ArrayRow arrayRow) {
        int i6 = this.f1962o;
        int i7 = 0;
        while (i7 < i6) {
            if (this.f1961n[i7] == arrayRow) {
                while (i7 < i6 - 1) {
                    ArrayRow[] arrayRowArr = this.f1961n;
                    int i8 = i7 + 1;
                    arrayRowArr[i7] = arrayRowArr[i8];
                    i7 = i8;
                }
                this.f1962o--;
                return;
            }
            i7++;
        }
    }

    public void e() {
        this.f1952e = null;
        this.f1960m = a.UNKNOWN;
        this.f1955h = 0;
        this.f1953f = -1;
        this.f1954g = -1;
        this.f1956i = 0.0f;
        this.f1957j = false;
        this.f1964q = false;
        this.f1965r = -1;
        this.f1966s = 0.0f;
        int i6 = this.f1962o;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f1961n[i7] = null;
        }
        this.f1962o = 0;
        this.f1963p = 0;
        this.f1951b = false;
        Arrays.fill(this.f1959l, 0.0f);
    }

    public void f(LinearSystem linearSystem, float f6) {
        this.f1956i = f6;
        this.f1957j = true;
        this.f1964q = false;
        this.f1965r = -1;
        this.f1966s = 0.0f;
        int i6 = this.f1962o;
        this.f1954g = -1;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f1961n[i7].A(linearSystem, this, false);
        }
        this.f1962o = 0;
    }

    public void g(a aVar, String str) {
        this.f1960m = aVar;
    }

    public final void h(LinearSystem linearSystem, ArrayRow arrayRow) {
        int i6 = this.f1962o;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f1961n[i7].B(linearSystem, arrayRow, false);
        }
        this.f1962o = 0;
    }

    public String toString() {
        if (this.f1952e != null) {
            return "" + this.f1952e;
        }
        return "" + this.f1953f;
    }
}
