package a1;

import java.util.Arrays;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class l implements C {

    /* renamed from: a, reason: collision with root package name */
    public final int f8352a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f8353b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f8354c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f8355d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f8356e;

    /* renamed from: f, reason: collision with root package name */
    public final long f8357f;

    public l(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f8353b = iArr;
        this.f8354c = jArr;
        this.f8355d = jArr2;
        this.f8356e = jArr3;
        int length = iArr.length;
        this.f8352a = length;
        if (length > 0) {
            this.f8357f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f8357f = 0L;
        }
    }

    @Override // a1.C
    public final boolean g() {
        return true;
    }

    @Override // a1.C
    public final B h(long j9) {
        long[] jArr = this.f8356e;
        int e9 = AbstractC1527v.e(jArr, j9, true);
        long j10 = jArr[e9];
        long[] jArr2 = this.f8354c;
        D d4 = new D(j10, jArr2[e9]);
        if (j10 >= j9 || e9 == this.f8352a - 1) {
            return new B(d4, d4);
        }
        int i9 = e9 + 1;
        return new B(d4, new D(jArr[i9], jArr2[i9]));
    }

    @Override // a1.C
    public final long k() {
        return this.f8357f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.f8352a + ", sizes=" + Arrays.toString(this.f8353b) + ", offsets=" + Arrays.toString(this.f8354c) + ", timeUs=" + Arrays.toString(this.f8356e) + ", durationsUs=" + Arrays.toString(this.f8355d) + ")";
    }
}
