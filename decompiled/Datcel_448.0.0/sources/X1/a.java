package X1;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class a extends l implements I7.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7337a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f7338b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(b bVar, int i9) {
        super(0);
        this.f7337a = i9;
        this.f7338b = bVar;
    }

    @Override // I7.a
    public final Object invoke() {
        switch (this.f7337a) {
            case 0:
                Class<?> loadClass = this.f7338b.f7339a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                k.e(loadClass, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
                return loadClass;
            default:
                b bVar = this.f7338b;
                Class<?> loadClass2 = bVar.f7339a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                k.e(loadClass2, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
                boolean z8 = false;
                Method getWindowExtensionsMethod = loadClass2.getDeclaredMethod("getWindowExtensions", new Class[0]);
                Class<?> loadClass3 = bVar.f7339a.loadClass("androidx.window.extensions.WindowExtensions");
                k.e(loadClass3, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                k.e(getWindowExtensionsMethod, "getWindowExtensionsMethod");
                if (getWindowExtensionsMethod.getReturnType().equals(loadClass3) && Modifier.isPublic(getWindowExtensionsMethod.getModifiers())) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
        }
    }
}
