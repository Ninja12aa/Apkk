package s;

import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes.dex */
public class i {

    /* renamed from: o, reason: collision with root package name */
    private static int f33567o = 1;

    /* renamed from: a, reason: collision with root package name */
    public boolean f33568a;

    /* renamed from: b, reason: collision with root package name */
    private String f33569b;

    /* renamed from: f, reason: collision with root package name */
    public float f33573f;

    /* renamed from: j, reason: collision with root package name */
    a f33577j;

    /* renamed from: c, reason: collision with root package name */
    public int f33570c = -1;

    /* renamed from: d, reason: collision with root package name */
    int f33571d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f33572e = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f33574g = false;

    /* renamed from: h, reason: collision with root package name */
    float[] f33575h = new float[9];

    /* renamed from: i, reason: collision with root package name */
    float[] f33576i = new float[9];

    /* renamed from: k, reason: collision with root package name */
    b[] f33578k = new b[16];

    /* renamed from: l, reason: collision with root package name */
    int f33579l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f33580m = 0;

    /* renamed from: n, reason: collision with root package name */
    HashSet f33581n = null;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f33577j = aVar;
    }

    static void b() {
        f33567o++;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f33579l;
            if (i10 >= i11) {
                b[] bVarArr = this.f33578k;
                if (i11 >= bVarArr.length) {
                    this.f33578k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f33578k;
                int i12 = this.f33579l;
                bVarArr2[i12] = bVar;
                this.f33579l = i12 + 1;
                return;
            }
            if (this.f33578k[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void c(b bVar) {
        int i10 = this.f33579l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f33578k[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f33578k;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f33579l--;
                return;
            }
            i11++;
        }
    }

    public void d() {
        this.f33569b = null;
        this.f33577j = a.UNKNOWN;
        this.f33572e = 0;
        this.f33570c = -1;
        this.f33571d = -1;
        this.f33573f = 0.0f;
        this.f33574g = false;
        int i10 = this.f33579l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f33578k[i11] = null;
        }
        this.f33579l = 0;
        this.f33580m = 0;
        this.f33568a = false;
        Arrays.fill(this.f33576i, 0.0f);
    }

    public void e(d dVar, float f10) {
        this.f33573f = f10;
        this.f33574g = true;
        int i10 = this.f33579l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f33578k[i11].B(dVar, this, false);
        }
        this.f33579l = 0;
    }

    public void f(a aVar, String str) {
        this.f33577j = aVar;
    }

    public final void g(b bVar) {
        int i10 = this.f33579l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f33578k[i11].C(bVar, false);
        }
        this.f33579l = 0;
    }

    public String toString() {
        StringBuilder sb2;
        if (this.f33569b != null) {
            sb2 = new StringBuilder();
            sb2.append("");
            sb2.append(this.f33569b);
        } else {
            sb2 = new StringBuilder();
            sb2.append("");
            sb2.append(this.f33570c);
        }
        return sb2.toString();
    }
}
