package T0;

import v0.C1372o;

/* loaded from: classes.dex */
public abstract class k extends e {

    /* renamed from: w, reason: collision with root package name */
    public final long f6425w;

    public k(A0.h hVar, A0.k kVar, C1372o c1372o, int i9, Object obj, long j9, long j10, long j11) {
        super(hVar, kVar, 1, c1372o, i9, obj, j9, j10);
        c1372o.getClass();
        this.f6425w = j11;
    }

    public long c() {
        long j9 = this.f6425w;
        if (j9 != -1) {
            return j9 + 1;
        }
        return -1L;
    }

    public abstract boolean d();
}
