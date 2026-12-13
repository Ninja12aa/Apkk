package S6;

import a1.AbstractC0350b;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public int f6295a;

    /* renamed from: b, reason: collision with root package name */
    public String f6296b;

    /* renamed from: c, reason: collision with root package name */
    public int f6297c;

    /* renamed from: d, reason: collision with root package name */
    public int f6298d;

    /* renamed from: e, reason: collision with root package name */
    public int f6299e;

    /* renamed from: f, reason: collision with root package name */
    public int f6300f;

    /* renamed from: g, reason: collision with root package name */
    public int f6301g;

    public boolean a(int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        if (!((i9 & (-2097152)) == -2097152) || (i10 = (i9 >>> 19) & 3) == 1 || (i11 = (i9 >>> 17) & 3) == 0 || (i12 = (i9 >>> 12) & 15) == 0 || i12 == 15 || (i13 = (i9 >>> 10) & 3) == 3) {
            return false;
        }
        this.f6295a = i10;
        this.f6296b = AbstractC0350b.f8302s[3 - i11];
        int i14 = AbstractC0350b.f8303t[i13];
        this.f6298d = i14;
        if (i10 == 2) {
            this.f6298d = i14 / 2;
        } else if (i10 == 0) {
            this.f6298d = i14 / 4;
        }
        int i15 = (i9 >>> 9) & 1;
        int i16 = 1152;
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalArgumentException();
                }
                i16 = 384;
            }
        } else if (i10 != 3) {
            i16 = 576;
        }
        this.f6301g = i16;
        if (i11 == 3) {
            int i17 = i10 == 3 ? AbstractC0350b.f8304u[i12 - 1] : AbstractC0350b.f8305v[i12 - 1];
            this.f6300f = i17;
            this.f6297c = (((i17 * 12) / this.f6298d) + i15) * 4;
        } else {
            if (i10 == 3) {
                int i18 = i11 == 2 ? AbstractC0350b.f8306w[i12 - 1] : AbstractC0350b.f8307x[i12 - 1];
                this.f6300f = i18;
                this.f6297c = ((i18 * 144) / this.f6298d) + i15;
            } else {
                int i19 = AbstractC0350b.f8308y[i12 - 1];
                this.f6300f = i19;
                this.f6297c = (((i11 == 1 ? 72 : 144) * i19) / this.f6298d) + i15;
            }
        }
        this.f6299e = ((i9 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }
}
