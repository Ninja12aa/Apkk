package b2;

import androidx.window.extensions.layout.WindowLayoutComponent;
import d2.C0646a;
import d2.C0648c;
import d2.C0649d;

/* renamed from: b2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0427f extends kotlin.jvm.internal.l implements I7.a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0427f f9377a = new C0427f(0);

    @Override // I7.a
    public final Object invoke() {
        WindowLayoutComponent a2;
        try {
            ClassLoader loader = InterfaceC0429h.class.getClassLoader();
            C0426e c0426e = loader != null ? new C0426e(loader, new X1.b(loader)) : null;
            if (c0426e != null && (a2 = c0426e.a()) != null) {
                kotlin.jvm.internal.k.e(loader, "loader");
                X1.b bVar = new X1.b(loader);
                int a4 = Y1.d.a();
                return a4 >= 2 ? new C0649d(a2) : a4 == 1 ? new C0648c(a2, bVar) : new C0646a();
            }
        } catch (Throwable unused) {
            C0428g c0428g = C0428g.f9378a;
        }
        return null;
    }
}
