package S0;

import v0.C1371n;
import v0.C1372o;

/* renamed from: S0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0253c implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final j0 f6014a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6015b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0254d f6016c;

    public C0253c(C0254d c0254d, j0 j0Var) {
        this.f6016c = c0254d;
        this.f6014a = j0Var;
    }

    @Override // S0.j0
    public final void a() {
        this.f6014a.a();
    }

    @Override // S0.j0
    public final boolean f() {
        return !this.f6016c.a() && this.f6014a.f();
    }

    @Override // S0.j0
    public final int g(A0.l lVar, B0.g gVar, int i9) {
        C0254d c0254d = this.f6016c;
        if (c0254d.a()) {
            return -3;
        }
        if (this.f6015b) {
            gVar.f240b = 4;
            return -4;
        }
        long s5 = c0254d.s();
        int g2 = this.f6014a.g(lVar, gVar, i9);
        if (g2 != -5) {
            long j9 = c0254d.f6034f;
            if (j9 == Long.MIN_VALUE || ((g2 != -4 || gVar.f255t < j9) && !(g2 == -3 && s5 == Long.MIN_VALUE && !gVar.f254f))) {
                return g2;
            }
            gVar.A();
            gVar.f240b = 4;
            this.f6015b = true;
            return -4;
        }
        C1372o c1372o = (C1372o) lVar.f51c;
        c1372o.getClass();
        int i10 = c1372o.f16953J;
        int i11 = c1372o.f16952I;
        if (i11 == 0 && i10 == 0) {
            return -5;
        }
        if (c0254d.f6033e != 0) {
            i11 = 0;
        }
        if (c0254d.f6034f != Long.MIN_VALUE) {
            i10 = 0;
        }
        C1371n a2 = c1372o.a();
        a2.f16913H = i11;
        a2.f16914I = i10;
        lVar.f51c = new C1372o(a2);
        return -5;
    }

    @Override // S0.j0
    public final int h(long j9) {
        if (this.f6016c.a()) {
            return -3;
        }
        return this.f6014a.h(j9);
    }
}
