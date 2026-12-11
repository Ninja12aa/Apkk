package Q3;

import K3.n;
import U2.C0184d;
import Y2.B5;
import Y2.C0382b7;
import Y2.C0400d7;
import Y2.EnumC0595z5;
import Y2.M;
import Y2.P7;
import Y2.T7;
import java.util.concurrent.Executor;
import u.o0;

/* loaded from: classes.dex */
public final class g extends N3.b implements O3.g {

    /* renamed from: X, reason: collision with root package name */
    public final O3.h f2959X;

    public g(a aVar, Executor executor, T7 t7, O3.h hVar) {
        super(aVar, executor);
        this.f2959X = hVar;
        o0 o0Var = new o0();
        o0Var.f12063c = hVar.d() ? EnumC0595z5.TYPE_THICK : EnumC0595z5.TYPE_THIN;
        M m6 = new M();
        C0184d c0184d = new C0184d(9, false);
        c0184d.f3142T = e.a(1);
        m6.f4531U = new C0400d7(c0184d);
        o0Var.f12064d = new C0382b7(m6);
        n.f2301S.execute(new P7(t7, new B4.a(o0Var, 1), B5.ON_DEVICE_TEXT_CREATE, t7.c(), 0));
    }

    @Override // D2.k
    public final C2.d[] a() {
        return e.c(this.f2959X);
    }
}
