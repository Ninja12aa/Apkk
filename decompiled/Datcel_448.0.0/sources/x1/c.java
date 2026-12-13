package x1;

import java.util.List;
import u7.C1300H;
import y1.AbstractC1535h;

/* loaded from: classes.dex */
public final class c extends B0.h implements d {

    /* renamed from: e, reason: collision with root package name */
    public d f17445e;

    /* renamed from: f, reason: collision with root package name */
    public long f17446f;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f17447t = 1;

    /* renamed from: u, reason: collision with root package name */
    public Object f17448u;

    public /* synthetic */ c() {
    }

    @Override // B0.h
    public final void A() {
        this.f240b = 0;
        this.f258c = 0L;
        this.f259d = false;
        this.f17445e = null;
    }

    @Override // B0.h
    public final void B() {
        switch (this.f17447t) {
            case 0:
                ((U0.b) this.f17448u).m(this);
                break;
            default:
                C1300H c1300h = (C1300H) this.f17448u;
                c1300h.getClass();
                AbstractC1535h abstractC1535h = (AbstractC1535h) c1300h.f16588b;
                abstractC1535h.getClass();
                A();
                abstractC1535h.f17819b.add(this);
                break;
        }
    }

    @Override // x1.d
    public final int a(long j9) {
        d dVar = this.f17445e;
        dVar.getClass();
        return dVar.a(j9 - this.f17446f);
    }

    @Override // x1.d
    public final long b(int i9) {
        d dVar = this.f17445e;
        dVar.getClass();
        return dVar.b(i9) + this.f17446f;
    }

    @Override // x1.d
    public final List c(long j9) {
        d dVar = this.f17445e;
        dVar.getClass();
        return dVar.c(j9 - this.f17446f);
    }

    @Override // x1.d
    public final int d() {
        d dVar = this.f17445e;
        dVar.getClass();
        return dVar.d();
    }

    public c(U0.b bVar) {
        this.f17448u = bVar;
    }
}
