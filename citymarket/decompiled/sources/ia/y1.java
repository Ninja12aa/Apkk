package ia;

import n9.n;

/* loaded from: classes3.dex */
final class y1 extends p1 {

    /* renamed from: e, reason: collision with root package name */
    private final m f29460e;

    public y1(m mVar) {
        this.f29460e = mVar;
    }

    @Override // z9.l
    public /* bridge */ /* synthetic */ Object j(Object obj) {
        v((Throwable) obj);
        return n9.u.f31761a;
    }

    @Override // ia.z
    public void v(Throwable th) {
        m mVar;
        Object h10;
        Object Y = w().Y();
        if (Y instanceof x) {
            mVar = this.f29460e;
            n.a aVar = n9.n.f31755a;
            h10 = n9.o.a(((x) Y).f29452a);
        } else {
            mVar = this.f29460e;
            n.a aVar2 = n9.n.f31755a;
            h10 = r1.h(Y);
        }
        mVar.i(n9.n.a(h10));
    }
}
