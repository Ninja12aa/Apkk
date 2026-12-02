package t3;

import G5.i;
import P5.M;
import java.util.concurrent.Executor;
import l3.q;
import v3.InterfaceC1849a;
import v3.InterfaceC1850b;
import v3.InterfaceC1851c;
import v3.InterfaceC1852d;
import w3.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1720b implements w3.c {

    /* renamed from: L, reason: collision with root package name */
    public static final C1720b f13040L = new C1720b(1);

    /* renamed from: M, reason: collision with root package name */
    public static final C1720b f13041M = new C1720b(2);

    /* renamed from: Q, reason: collision with root package name */
    public static final C1720b f13042Q = new C1720b(3);

    /* renamed from: X, reason: collision with root package name */
    public static final C1720b f13043X = new C1720b(4);

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13044H;

    public /* synthetic */ C1720b(int i6) {
        this.f13044H = i6;
    }

    @Override // w3.c
    public Object j(q qVar) {
        switch (this.f13044H) {
            case 1:
                Object f2 = qVar.f(new r(InterfaceC1849a.class, Executor.class));
                i.e("c.get(Qualified.qualifie…a, Executor::class.java))", f2);
                return new M((Executor) f2);
            case 2:
                Object f6 = qVar.f(new r(InterfaceC1851c.class, Executor.class));
                i.e("c.get(Qualified.qualifie…a, Executor::class.java))", f6);
                return new M((Executor) f6);
            case 3:
                Object f7 = qVar.f(new r(InterfaceC1850b.class, Executor.class));
                i.e("c.get(Qualified.qualifie…a, Executor::class.java))", f7);
                return new M((Executor) f7);
            default:
                Object f8 = qVar.f(new r(InterfaceC1852d.class, Executor.class));
                i.e("c.get(Qualified.qualifie…a, Executor::class.java))", f8);
                return new M((Executor) f8);
        }
    }
}
