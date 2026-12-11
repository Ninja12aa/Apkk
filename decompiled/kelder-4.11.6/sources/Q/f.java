package Q;

import B.G0;
import B.J;
import D.C;
import D.D;
import D.F;
import D.J0;
import X2.AbstractC0294o;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f implements F {

    /* renamed from: S, reason: collision with root package name */
    public final J0 f2911S;

    /* renamed from: T, reason: collision with root package name */
    public final i f2912T;

    /* renamed from: U, reason: collision with root package name */
    public final g f2913U;

    public f(F f6, g gVar, J j) {
        this.f2913U = gVar;
        this.f2911S = new J0(f6.l(), j);
        this.f2912T = new i(f6.k());
    }

    @Override // B.F0
    public final void c(G0 g02) {
        AbstractC0294o.a();
        this.f2913U.c(g02);
    }

    @Override // B.F0
    public final void e(G0 g02) {
        AbstractC0294o.a();
        this.f2913U.e(g02);
    }

    @Override // D.F
    public final void f(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // D.F
    public final void g(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // B.F0
    public final void h(G0 g02) {
        AbstractC0294o.a();
        this.f2913U.h(g02);
    }

    @Override // D.F
    public final boolean i() {
        return false;
    }

    @Override // D.F
    public final D k() {
        return this.f2912T;
    }

    @Override // D.F
    public final C l() {
        return this.f2911S;
    }

    @Override // B.F0
    public final void o(G0 g02) {
        AbstractC0294o.a();
        this.f2913U.o(g02);
    }
}
