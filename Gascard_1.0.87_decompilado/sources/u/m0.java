package u;

import d3.InterfaceFutureC0908a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import u1.RunnableC1789x;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m0 implements K.a {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ Object f13327H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Serializable f13328L;

    public /* synthetic */ m0(Object obj, Serializable serializable) {
        this.f13327H = obj;
        this.f13328L = serializable;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a() {
        boolean z3;
        M1.A a6 = (M1.A) this.f13327H;
        String str = (String) this.f13328L;
        if (!R1.a.b(x1.d.class)) {
            int i6 = 1;
            boolean z4 = false;
            if (a6 != null) {
                try {
                    if (a6.f1971g) {
                        z3 = true;
                        t1.s sVar = t1.s.f12996a;
                        t1.J j = t1.J.f12909a;
                        if (!R1.a.b(t1.J.class)) {
                            try {
                                t1.J.f12909a.e();
                                z4 = t1.J.f12915g.a();
                            } catch (Throwable th) {
                                R1.a.a(th, t1.J.class);
                            }
                        }
                        if (!z3 && z4) {
                            x1.d dVar = x1.d.f14010a;
                            if (!R1.a.b(dVar)) {
                                try {
                                    if (!x1.d.f14017h) {
                                        x1.d.f14017h = true;
                                        t1.s.c().execute(new RunnableC1789x(str, i6));
                                        return;
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    R1.a.a(th2, dVar);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                } catch (Throwable th3) {
                    R1.a.a(th3, x1.d.class);
                    return;
                }
            }
            z3 = false;
            t1.s sVar2 = t1.s.f12996a;
            t1.J j6 = t1.J.f12909a;
            if (!R1.a.b(t1.J.class)) {
            }
            if (!z3) {
            }
        }
    }

    @Override // K.a
    public InterfaceFutureC0908a apply(Object obj) {
        o0 o0Var = (o0) this.f13327H;
        ArrayList arrayList = (ArrayList) this.f13328L;
        List list = (List) obj;
        E1.x.a("SyncCaptureSessionBase", "[" + o0Var + "] getSurface done with results: " + list);
        if (list.isEmpty()) {
            return new K.k(1, new IllegalArgumentException("Unable to open capture session without surfaces"));
        }
        if (list.contains(null)) {
            return new K.k(1, new H.W("Surface closed", (H.Y) arrayList.get(list.indexOf(null))));
        }
        return K.i.c(list);
    }
}
