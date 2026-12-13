package u1;

import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final p f16475a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16476b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f16477c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f16478d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16479e;

    /* renamed from: f, reason: collision with root package name */
    public final long[] f16480f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f16481g;

    /* renamed from: h, reason: collision with root package name */
    public final long f16482h;

    public s(p pVar, long[] jArr, int[] iArr, int i9, long[] jArr2, int[] iArr2, long j9) {
        AbstractC1506a.c(iArr.length == jArr2.length);
        AbstractC1506a.c(jArr.length == jArr2.length);
        AbstractC1506a.c(iArr2.length == jArr2.length);
        this.f16475a = pVar;
        this.f16477c = jArr;
        this.f16478d = iArr;
        this.f16479e = i9;
        this.f16480f = jArr2;
        this.f16481g = iArr2;
        this.f16482h = j9;
        this.f16476b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int a(long j9) {
        long[] jArr = this.f16480f;
        for (int a2 = AbstractC1527v.a(jArr, j9, true); a2 < jArr.length; a2++) {
            if ((this.f16481g[a2] & 1) != 0) {
                return a2;
            }
        }
        return -1;
    }
}
