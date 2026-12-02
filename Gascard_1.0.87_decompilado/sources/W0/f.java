package W0;

import androidx.window.extensions.layout.WindowLayoutComponent;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends G5.j implements Function0 {

    /* renamed from: H, reason: collision with root package name */
    public static final f f4802H = new G5.j(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        e eVar;
        WindowLayoutComponent a6;
        try {
            ClassLoader classLoader = h.class.getClassLoader();
            if (classLoader != null) {
                eVar = new e(classLoader, new S0.b(classLoader));
            } else {
                eVar = null;
            }
            if (eVar == null || (a6 = eVar.a()) == null) {
                return null;
            }
            G5.i.e("loader", classLoader);
            S0.b bVar = new S0.b(classLoader);
            int a7 = T0.e.a();
            if (a7 >= 2) {
                return new Y0.d(a6);
            }
            if (a7 == 1) {
                return new Y0.c(a6, bVar);
            }
            return new Object();
        } catch (Throwable unused) {
            g gVar = g.f4803a;
            return null;
        }
    }
}
