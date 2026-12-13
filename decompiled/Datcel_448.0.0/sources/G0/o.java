package G0;

import java.util.List;

/* loaded from: classes.dex */
public final class o extends n {

    /* renamed from: j, reason: collision with root package name */
    public final List f2362j;

    public o(j jVar, long j9, long j10, long j11, long j12, List list, long j13, List list2, long j14, long j15) {
        super(jVar, j9, j10, j11, j12, list, j13, j14, j15);
        this.f2362j = list2;
    }

    @Override // G0.n
    public final long d(long j9) {
        return this.f2362j.size();
    }

    @Override // G0.n
    public final j h(k kVar, long j9) {
        return (j) this.f2362j.get((int) (j9 - this.f2356d));
    }

    @Override // G0.n
    public final boolean i() {
        return true;
    }
}
