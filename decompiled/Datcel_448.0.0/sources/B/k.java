package B;

import java.util.Arrays;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public boolean f217a;

    /* renamed from: e, reason: collision with root package name */
    public float f221e;
    public int l;

    /* renamed from: b, reason: collision with root package name */
    public int f218b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f219c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f220d = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f222f = false;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f223g = new float[9];

    /* renamed from: h, reason: collision with root package name */
    public final float[] f224h = new float[9];

    /* renamed from: i, reason: collision with root package name */
    public c[] f225i = new c[16];

    /* renamed from: j, reason: collision with root package name */
    public int f226j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f227k = 0;

    public k(int i9) {
        this.l = i9;
    }

    public final void a(c cVar) {
        int i9 = 0;
        while (true) {
            int i10 = this.f226j;
            if (i9 >= i10) {
                c[] cVarArr = this.f225i;
                if (i10 >= cVarArr.length) {
                    this.f225i = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
                }
                c[] cVarArr2 = this.f225i;
                int i11 = this.f226j;
                cVarArr2[i11] = cVar;
                this.f226j = i11 + 1;
                return;
            }
            if (this.f225i[i9] == cVar) {
                return;
            } else {
                i9++;
            }
        }
    }

    public final void b(c cVar) {
        int i9 = this.f226j;
        int i10 = 0;
        while (i10 < i9) {
            if (this.f225i[i10] == cVar) {
                while (i10 < i9 - 1) {
                    c[] cVarArr = this.f225i;
                    int i11 = i10 + 1;
                    cVarArr[i10] = cVarArr[i11];
                    i10 = i11;
                }
                this.f226j--;
                return;
            }
            i10++;
        }
    }

    public final void c() {
        this.l = 5;
        this.f220d = 0;
        this.f218b = -1;
        this.f219c = -1;
        this.f221e = 0.0f;
        this.f222f = false;
        int i9 = this.f226j;
        for (int i10 = 0; i10 < i9; i10++) {
            this.f225i[i10] = null;
        }
        this.f226j = 0;
        this.f227k = 0;
        this.f217a = false;
        Arrays.fill(this.f224h, 0.0f);
    }

    public final void d(c cVar) {
        int i9 = this.f226j;
        for (int i10 = 0; i10 < i9; i10++) {
            this.f225i[i10].h(cVar, false);
        }
        this.f226j = 0;
    }

    public final String toString() {
        return StringUtils.EMPTY + this.f218b;
    }
}
