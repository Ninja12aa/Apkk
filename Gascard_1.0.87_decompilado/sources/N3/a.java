package N3;

import G5.i;
import P5.M;
import java.util.concurrent.Executor;
import l3.q;
import v3.InterfaceC1849a;
import v3.InterfaceC1850b;
import v3.InterfaceC1851c;
import v3.InterfaceC1852d;
import w3.c;
import w3.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: L, reason: collision with root package name */
    public static final a f2246L = new a(0);

    /* renamed from: M, reason: collision with root package name */
    public static final a f2247M = new a(1);

    /* renamed from: Q, reason: collision with root package name */
    public static final a f2248Q = new a(2);

    /* renamed from: X, reason: collision with root package name */
    public static final a f2249X = new a(3);

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f2250H;

    public /* synthetic */ a(int i6) {
        this.f2250H = i6;
    }

    @Override // w3.c
    public final Object j(q qVar) {
        switch (this.f2250H) {
            case 0:
                Object f2 = qVar.f(new r(InterfaceC1849a.class, Executor.class));
                i.e("c.get(Qualified.qualifie…a, Executor::class.java))", f2);
                return new M((Executor) f2);
            case 1:
                Object f6 = qVar.f(new r(InterfaceC1851c.class, Executor.class));
                i.e("c.get(Qualified.qualifie…a, Executor::class.java))", f6);
                return new M((Executor) f6);
            case 2:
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
