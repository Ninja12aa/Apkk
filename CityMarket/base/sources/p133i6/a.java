package p133i6;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: Arrangement.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f28728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f28731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f28732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28733g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f28734h;

    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    public a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
        float fAbs;
        this.f28727a = i10;
        float fA = p397z0.a.a(f10, f11, f12);
        this.f28728b = fA;
        this.f28729c = i11;
        this.f28731e = f13;
        this.f28730d = i12;
        this.f28732f = f14;
        this.f28733g = i13;
        float f16 = i13;
        float f17 = (f13 * i12) + (f14 * f16);
        float f18 = i11;
        float f19 = f15 - ((fA * f18) + f17);
        if (i11 > 0 && f19 > 0.0f) {
            this.f28728b = Math.min(f19 / f18, f12 - fA) + fA;
        } else if (i11 > 0 && f19 < 0.0f) {
            this.f28728b = Math.max(f19 / f18, f11 - fA) + fA;
        }
        int i14 = this.f28729c;
        float f20 = i14 > 0 ? this.f28728b : 0.0f;
        this.f28728b = f20;
        int i15 = this.f28730d;
        float f21 = i15;
        float f22 = f21 / 2.0f;
        float f23 = (f15 - ((i14 + f22) * (i14 > 0 ? f20 : 0.0f))) / (f22 + f16);
        this.f28732f = f23;
        float f24 = (f20 + f23) / 2.0f;
        this.f28731e = f24;
        if (i15 > 0 && f23 != f14) {
            float f25 = (f14 - f23) * f16;
            float fMin = Math.min(Math.abs(f25), f24 * 0.1f * f21);
            if (f25 > 0.0f) {
                this.f28731e -= fMin / this.f28730d;
                this.f28732f = (fMin / f16) + this.f28732f;
            } else {
                this.f28731e = (fMin / this.f28730d) + this.f28731e;
                this.f28732f -= fMin / f16;
            }
        }
        if (i13 > 0 && this.f28729c > 0 && this.f28730d > 0) {
            float f26 = this.f28732f;
            float f27 = this.f28731e;
            if (f26 <= f27 || f27 <= this.f28728b) {
                fAbs = Float.MAX_VALUE;
            } else {
                fAbs = i10 * Math.abs(f14 - this.f28732f);
            }
        } else if (i13 <= 0 || this.f28729c <= 0 || this.f28732f > this.f28728b) {
            fAbs = i10 * Math.abs(f14 - this.f28732f);
        } else {
            fAbs = Float.MAX_VALUE;
        }
        this.f28734h = fAbs;
    }

    public static a a(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        a aVar = null;
        int i10 = 1;
        for (int i11 : iArr3) {
            int length = iArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr2[i12];
                int length2 = iArr.length;
                int i14 = 0;
                while (i14 < length2) {
                    int i15 = i14;
                    int i16 = length2;
                    int i17 = i12;
                    int i18 = length;
                    a aVar2 = new a(i10, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    float f16 = aVar2.f28734h;
                    if (aVar == null || f16 < aVar.f28734h) {
                        if (f16 == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    i10++;
                    i14 = i15 + 1;
                    length2 = i16;
                    i12 = i17;
                    length = i18;
                }
                i12++;
            }
        }
        return aVar;
    }

    @NonNull
    public final String toString() {
        return "Arrangement [priority=" + this.f28727a + ", smallCount=" + this.f28729c + ", smallSize=" + this.f28728b + ", mediumCount=" + this.f28730d + ", mediumSize=" + this.f28731e + ", largeCount=" + this.f28733g + ", largeSize=" + this.f28732f + ", cost=" + this.f28734h + "]";
    }
}
