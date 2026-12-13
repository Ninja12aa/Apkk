package V0;

import C0.u0;
import v0.C1353P;
import v0.C1372o;

/* loaded from: classes.dex */
public final class g extends n implements Comparable {

    /* renamed from: e, reason: collision with root package name */
    public final int f6951e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6952f;

    public g(int i9, C1353P c1353p, int i10, j jVar, int i11) {
        super(i9, c1353p, i10);
        int i12;
        this.f6951e = u0.p(i11, jVar.f6972y) ? 1 : 0;
        C1372o c1372o = this.f6987d;
        int i13 = c1372o.f16977u;
        int i14 = -1;
        if (i13 != -1 && (i12 = c1372o.f16978v) != -1) {
            i14 = i13 * i12;
        }
        this.f6952f = i14;
    }

    @Override // V0.n
    public final int a() {
        return this.f6951e;
    }

    @Override // V0.n
    public final /* bridge */ /* synthetic */ boolean b(n nVar) {
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f6952f, ((g) obj).f6952f);
    }
}
