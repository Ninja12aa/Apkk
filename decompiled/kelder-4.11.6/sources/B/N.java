package B;

import D.C0073c;
import D.C0078e0;
import D.C0100p0;
import D.C0111v0;
import D.InterfaceC0082g0;
import D.InterfaceC0084h0;
import D.a1;
import android.util.Size;

/* loaded from: classes.dex */
public final class N {

    /* renamed from: a, reason: collision with root package name */
    public static final C0078e0 f123a;

    static {
        Object size = new Size(640, 480);
        E e6 = E.f71d;
        P.a aVar = P.a.f2830b;
        Size size2 = L.b.f2324c;
        P.c cVar = new P.c();
        cVar.f2836a = size2;
        cVar.f2837b = 1;
        Object bVar = new P.b(aVar, cVar);
        M m6 = new M(0);
        C0073c c0073c = InterfaceC0084h0.f1118n;
        C0100p0 c0100p0 = m6.f122b;
        c0100p0.x(c0073c, size);
        c0100p0.x(a1.f1053w, 1);
        c0100p0.x(InterfaceC0084h0.f1114i, 0);
        c0100p0.x(InterfaceC0084h0.f1121q, bVar);
        if (!e6.equals(e6)) {
            throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
        }
        c0100p0.x(InterfaceC0082g0.f1113h, e6);
        f123a = new C0078e0(C0111v0.q(c0100p0));
    }
}
