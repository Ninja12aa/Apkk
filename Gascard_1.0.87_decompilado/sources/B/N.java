package B;

import H.C0070d0;
import H.C0075g;
import H.C0090n0;
import H.C0099s0;
import H.InterfaceC0074f0;
import H.InterfaceC0076g0;
import H.W0;
import android.util.Size;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class N {

    /* renamed from: a, reason: collision with root package name */
    public static final C0070d0 f160a;

    static {
        Object size = new Size(640, 480);
        Object bVar = new S.b(S.a.f4043a, new S.c(O.a.f2274b));
        M m6 = new M(0);
        C0075g c0075g = InterfaceC0076g0.f1320o;
        C0090n0 c0090n0 = m6.f159b;
        c0090n0.r(c0075g, size);
        c0090n0.r(W0.f1249x, 1);
        c0090n0.r(InterfaceC0076g0.j, 0);
        c0090n0.r(InterfaceC0076g0.f1323r, bVar);
        E e5 = E.f107d;
        if (e5.equals(e5)) {
            c0090n0.r(InterfaceC0074f0.f1312i, e5);
            f160a = new C0070d0(C0099s0.c(c0090n0));
            return;
        }
        throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
    }
}
