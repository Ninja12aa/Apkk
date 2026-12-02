package O2;

import H.AbstractC0112z;
import H.C0067c;
import H.C0069d;
import H.InterfaceC0106w;
import android.util.Range;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import z.C1931a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class H0 {

    /* renamed from: a, reason: collision with root package name */
    public static O3.y f2399a;

    public static final void a(H.C c6, B.n0 n0Var, D.c cVar) {
        boolean z3;
        L.b q6;
        O3.y yVar = f2399a;
        if (yVar != null) {
            String d6 = c6.d();
            G5.i.e("getCameraId(...)", d6);
            H.E b6 = ((H.K) yVar.f3284H).b(d6);
            C0067c c0067c = new C0067c(b6.m(), AbstractC0112z.f1382a);
            B.D d7 = B.D.f99Q;
            L.g gVar = new L.g(b6, null, c0067c, null, d7, d7, (C1931a) yVar.f3285L, (io.sentry.internal.debugmeta.b) yVar.f3287Q, (H.Z0) yVar.f3286M);
            synchronized (gVar.f1723d0) {
            }
            List list = (List) n0Var.f273b;
            synchronized (gVar.f1723d0) {
                gVar.f1720a0 = list;
            }
            synchronized (gVar.f1723d0) {
            }
            Range range = (Range) n0Var.f276e;
            synchronized (gVar.f1723d0) {
                gVar.f1721b0 = range;
            }
            List list2 = (List) n0Var.f275d;
            E1.x.a("CameraUseCaseAdapter", "simulateAddUseCases: appUseCasesToAdd = " + list2 + ", featureGroup = " + cVar);
            synchronized (gVar.f1723d0) {
                C0069d c0069d = gVar.f1713H;
                InterfaceC0106w interfaceC0106w = gVar.f1722c0;
                c0069d.b(interfaceC0106w);
                C0069d c0069d2 = gVar.f1714L;
                if (c0069d2 != null) {
                    c0069d2.b(interfaceC0106w);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(gVar.f1717X);
                linkedHashSet.addAll(list2);
                HashMap i6 = L.g.i(linkedHashSet, cVar);
                try {
                    try {
                        if (gVar.f1714L != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        q6 = gVar.q(linkedHashSet, z3);
                        L.g.B(i6);
                    } catch (IllegalArgumentException e5) {
                        throw new Exception(e5);
                    }
                } catch (Throwable th) {
                    L.g.B(i6);
                    throw th;
                }
            }
            G5.i.e("simulateAddUseCases(...)", q6);
            return;
        }
        throw new IllegalStateException("mCameraUseCaseAdapterProvider must be initialized first!");
    }
}
