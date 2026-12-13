package S0;

import J5.C0138p;
import java.io.IOException;
import java.util.Objects;
import v0.C1372o;

/* renamed from: S0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0260j implements P, H0.g {

    /* renamed from: a, reason: collision with root package name */
    public final Object f6101a;

    /* renamed from: b, reason: collision with root package name */
    public H0.f f6102b;

    /* renamed from: c, reason: collision with root package name */
    public H0.f f6103c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC0262l f6104d;

    public C0260j(AbstractC0262l abstractC0262l, Object obj) {
        this.f6104d = abstractC0262l;
        this.f6102b = abstractC0262l.a(null);
        this.f6103c = new H0.f(abstractC0262l.f5964d.f2489c, 0, null);
        this.f6101a = obj;
    }

    @Override // S0.P
    public final void D(int i9, J j9, B b9, P0.g gVar) {
        if (a(i9, j9)) {
            H0.f fVar = this.f6102b;
            P0.g b10 = b(gVar, j9);
            fVar.getClass();
            fVar.a(new M(fVar, b9, b10, 1));
        }
    }

    public final boolean a(int i9, J j9) {
        J j10;
        AbstractC0262l abstractC0262l = this.f6104d;
        Object obj = this.f6101a;
        if (j9 != null) {
            j10 = abstractC0262l.x(obj, j9);
            if (j10 == null) {
                return false;
            }
        } else {
            j10 = null;
        }
        int z8 = abstractC0262l.z(i9, obj);
        H0.f fVar = this.f6102b;
        if (fVar.f2487a != z8 || !Objects.equals(fVar.f2488b, j10)) {
            this.f6102b = new H0.f(abstractC0262l.f5963c.f2489c, z8, j10);
        }
        H0.f fVar2 = this.f6103c;
        if (fVar2.f2487a == z8 && Objects.equals(fVar2.f2488b, j10)) {
            return true;
        }
        this.f6103c = new H0.f(abstractC0262l.f5964d.f2489c, z8, j10);
        return true;
    }

    public final P0.g b(P0.g gVar, J j9) {
        AbstractC0262l abstractC0262l = this.f6104d;
        Object obj = this.f6101a;
        long j10 = gVar.f5266d;
        long y8 = abstractC0262l.y(obj, j10);
        long j11 = gVar.f5267e;
        long y9 = abstractC0262l.y(obj, j11);
        if (y8 == j10 && y9 == j11) {
            return gVar;
        }
        return new P0.g(gVar.f5263a, gVar.f5264b, (C1372o) gVar.f5268f, gVar.f5265c, gVar.f5269g, y8, y9);
    }

    @Override // S0.P
    public final void d(int i9, J j9, B b9, P0.g gVar) {
        if (a(i9, j9)) {
            H0.f fVar = this.f6102b;
            P0.g b10 = b(gVar, j9);
            fVar.getClass();
            fVar.a(new M(fVar, b9, b10, 0));
        }
    }

    @Override // S0.P
    public final void f(int i9, J j9, B b9, P0.g gVar, IOException iOException, boolean z8) {
        if (a(i9, j9)) {
            H0.f fVar = this.f6102b;
            P0.g b10 = b(gVar, j9);
            fVar.getClass();
            fVar.a(new N(fVar, b9, b10, iOException, z8));
        }
    }

    @Override // S0.P
    public final void n(int i9, J j9, B b9, P0.g gVar, int i10) {
        if (a(i9, j9)) {
            H0.f fVar = this.f6102b;
            P0.g b10 = b(gVar, j9);
            fVar.getClass();
            fVar.a(new L(fVar, b9, b10, i10));
        }
    }

    @Override // S0.P
    public final void u(int i9, J j9, P0.g gVar) {
        if (a(i9, j9)) {
            H0.f fVar = this.f6102b;
            P0.g b9 = b(gVar, j9);
            fVar.getClass();
            fVar.a(new D0.b(7, fVar, b9));
        }
    }

    @Override // S0.P
    public final void v(int i9, J j9, P0.g gVar) {
        if (a(i9, j9)) {
            H0.f fVar = this.f6102b;
            P0.g b9 = b(gVar, j9);
            J j10 = fVar.f2488b;
            j10.getClass();
            fVar.a(new C0138p(fVar, j10, b9, 1));
        }
    }
}
