package T;

import B.L0;
import H.AbstractC0066b0;
import H.B;
import H.C;
import H.E;
import O2.M0;
import d3.InterfaceFutureC0908a;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g implements E {

    /* renamed from: H, reason: collision with root package name */
    public final j f4183H;

    /* renamed from: L, reason: collision with root package name */
    public final k f4184L;

    /* renamed from: M, reason: collision with root package name */
    public final h f4185M;

    /* JADX WARN: Type inference failed for: r2v1, types: [T.j, H.b0] */
    public g(E e5, h hVar, B1.a aVar) {
        this.f4185M = hVar;
        this.f4183H = new AbstractC0066b0(e5.n());
        this.f4184L = new k(e5.m());
    }

    @Override // B.K0
    public final void c(L0 l02) {
        M0.a();
        this.f4185M.c(l02);
    }

    @Override // B.K0
    public final void e(L0 l02) {
        M0.a();
        this.f4185M.e(l02);
    }

    @Override // H.E
    public final void f(Collection collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // H.E
    public final void h(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // B.K0
    public final void i(L0 l02) {
        M0.a();
        this.f4185M.i(l02);
    }

    @Override // H.E
    public final boolean k() {
        return false;
    }

    @Override // H.E
    public final C m() {
        return this.f4184L;
    }

    @Override // H.E
    public final B n() {
        return this.f4183H;
    }

    @Override // B.K0
    public final void o(L0 l02) {
        M0.a();
        this.f4185M.o(l02);
    }

    @Override // H.E
    public final InterfaceFutureC0908a release() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }
}
