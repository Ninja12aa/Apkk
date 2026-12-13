package T0;

import S0.i0;
import S0.j0;

/* loaded from: classes.dex */
public final class f implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final g f6385a;

    /* renamed from: b, reason: collision with root package name */
    public final i0 f6386b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6387c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f6389e;

    public f(g gVar, g gVar2, i0 i0Var, int i9) {
        this.f6389e = gVar;
        this.f6385a = gVar2;
        this.f6386b = i0Var;
        this.f6387c = i9;
    }

    public final void b() {
        if (this.f6388d) {
            return;
        }
        g gVar = this.f6389e;
        H0.f fVar = gVar.f6408t;
        int[] iArr = gVar.f6403b;
        int i9 = this.f6387c;
        fVar.b(iArr[i9], gVar.f6404c[i9], 0, null, gVar.f6396G);
        this.f6388d = true;
    }

    @Override // S0.j0
    public final boolean f() {
        g gVar = this.f6389e;
        return !gVar.z() && this.f6386b.u(gVar.f6401L);
    }

    @Override // S0.j0
    public final int g(A0.l lVar, B0.g gVar, int i9) {
        g gVar2 = this.f6389e;
        if (gVar2.z()) {
            return -3;
        }
        a aVar = gVar2.f6398I;
        i0 i0Var = this.f6386b;
        if (aVar != null && aVar.e(this.f6387c + 1) <= i0Var.q()) {
            return -3;
        }
        b();
        return i0Var.z(lVar, gVar, i9, gVar2.f6401L);
    }

    @Override // S0.j0
    public final int h(long j9) {
        g gVar = this.f6389e;
        if (gVar.z()) {
            return 0;
        }
        boolean z8 = gVar.f6401L;
        i0 i0Var = this.f6386b;
        int s5 = i0Var.s(j9, z8);
        a aVar = gVar.f6398I;
        if (aVar != null) {
            s5 = Math.min(s5, aVar.e(this.f6387c + 1) - i0Var.q());
        }
        i0Var.E(s5);
        if (s5 > 0) {
            b();
        }
        return s5;
    }

    @Override // S0.j0
    public final void a() {
    }
}
