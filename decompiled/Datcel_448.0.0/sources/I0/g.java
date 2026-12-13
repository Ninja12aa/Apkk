package I0;

import java.util.List;

/* loaded from: classes.dex */
public final class g extends T0.b {

    /* renamed from: d, reason: collision with root package name */
    public final List f3033d;

    /* renamed from: e, reason: collision with root package name */
    public final long f3034e;

    public g(List list, long j9) {
        super(0L, list.size() - 1);
        this.f3034e = j9;
        this.f3033d = list;
    }

    @Override // T0.l
    public final long c() {
        a();
        J0.j jVar = (J0.j) this.f3033d.get((int) this.f6359c);
        return this.f3034e + jVar.f3343e + jVar.f3341c;
    }

    @Override // T0.l
    public final long h() {
        a();
        return this.f3034e + ((J0.j) this.f3033d.get((int) this.f6359c)).f3343e;
    }
}
