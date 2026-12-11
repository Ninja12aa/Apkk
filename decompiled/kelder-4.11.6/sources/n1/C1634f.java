package n1;

import androidx.window.extensions.layout.WindowLayoutComponent;
import p1.C1672a;
import p1.C1674c;

/* renamed from: n1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1634f extends kotlin.jvm.internal.m implements R4.a {

    /* renamed from: S, reason: collision with root package name */
    public static final C1634f f11295S = new C1634f(0);

    @Override // R4.a
    public final Object invoke() {
        WindowLayoutComponent a3;
        try {
            ClassLoader loader = InterfaceC1636h.class.getClassLoader();
            C1633e c1633e = loader != null ? new C1633e(loader, new j1.b(loader)) : null;
            if (c1633e != null && (a3 = c1633e.a()) != null) {
                kotlin.jvm.internal.l.e(loader, "loader");
                j1.b bVar = new j1.b(loader);
                int a6 = k1.e.a();
                return a6 >= 2 ? new p1.d(a3) : a6 == 1 ? new C1674c(a3, bVar) : new C1672a();
            }
        } catch (Throwable unused) {
            C1635g c1635g = C1635g.f11296a;
        }
        return null;
    }
}
