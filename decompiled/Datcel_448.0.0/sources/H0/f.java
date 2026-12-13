package H0;

import J5.C0138p;
import S0.B;
import S0.J;
import S0.L;
import S0.M;
import S0.N;
import S0.O;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import v0.C1372o;
import y0.AbstractC1527v;
import y0.InterfaceC1511f;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f2487a;

    /* renamed from: b, reason: collision with root package name */
    public final J f2488b;

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f2489c;

    public /* synthetic */ f(CopyOnWriteArrayList copyOnWriteArrayList, int i9, J j9) {
        this.f2489c = copyOnWriteArrayList;
        this.f2487a = i9;
        this.f2488b = j9;
    }

    public void a(InterfaceC1511f interfaceC1511f) {
        Iterator it = this.f2489c.iterator();
        while (it.hasNext()) {
            O o8 = (O) it.next();
            AbstractC1527v.Q(o8.f5916a, new A6.l(22, interfaceC1511f, o8.f5917b));
        }
    }

    public void b(int i9, C1372o c1372o, int i10, Object obj, long j9) {
        a(new D0.b(7, this, new P0.g(1, i9, c1372o, i10, obj, AbstractC1527v.Y(j9), -9223372036854775807L)));
    }

    public void c(B b9, int i9, int i10, C1372o c1372o, int i11, Object obj, long j9, long j10) {
        a(new M(this, b9, new P0.g(i9, i10, c1372o, i11, obj, AbstractC1527v.Y(j9), AbstractC1527v.Y(j10)), 1));
    }

    public void d(B b9, int i9) {
        e(b9, i9, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public void e(B b9, int i9, int i10, C1372o c1372o, int i11, Object obj, long j9, long j10) {
        a(new M(this, b9, new P0.g(i9, i10, c1372o, i11, obj, AbstractC1527v.Y(j9), AbstractC1527v.Y(j10)), 0));
    }

    public void f(B b9, int i9, int i10, C1372o c1372o, int i11, Object obj, long j9, long j10, IOException iOException, boolean z8) {
        a(new N(this, b9, new P0.g(i9, i10, c1372o, i11, obj, AbstractC1527v.Y(j9), AbstractC1527v.Y(j10)), iOException, z8));
    }

    public void g(B b9, int i9, IOException iOException, boolean z8) {
        f(b9, i9, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z8);
    }

    public void h(B b9, int i9, int i10, C1372o c1372o, int i11, Object obj, long j9, long j10, int i12) {
        a(new L(this, b9, new P0.g(i9, i10, c1372o, i11, obj, AbstractC1527v.Y(j9), AbstractC1527v.Y(j10)), i12));
    }

    public void i(int i9, long j9, long j10) {
        P0.g gVar = new P0.g(1, i9, null, 3, null, AbstractC1527v.Y(j9), AbstractC1527v.Y(j10));
        J j11 = this.f2488b;
        j11.getClass();
        a(new C0138p(this, j11, gVar, 1));
    }
}
