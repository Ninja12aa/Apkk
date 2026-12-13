package T0;

import R2.C;
import v0.C1372o;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public abstract class a extends k {

    /* renamed from: A, reason: collision with root package name */
    public int[] f6353A;

    /* renamed from: x, reason: collision with root package name */
    public final long f6354x;

    /* renamed from: y, reason: collision with root package name */
    public final long f6355y;

    /* renamed from: z, reason: collision with root package name */
    public C f6356z;

    public a(A0.h hVar, A0.k kVar, C1372o c1372o, int i9, Object obj, long j9, long j10, long j11, long j12, long j13) {
        super(hVar, kVar, c1372o, i9, obj, j9, j10, j13);
        this.f6354x = j11;
        this.f6355y = j12;
    }

    public final int e(int i9) {
        int[] iArr = this.f6353A;
        AbstractC1506a.j(iArr);
        return iArr[i9];
    }
}
