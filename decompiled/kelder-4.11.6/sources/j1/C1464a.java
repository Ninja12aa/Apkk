package j1;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* renamed from: j1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1464a extends m implements R4.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10258S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ b f10259T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1464a(b bVar, int i5) {
        super(0);
        this.f10258S = i5;
        this.f10259T = bVar;
    }

    @Override // R4.a
    public final Object invoke() {
        switch (this.f10258S) {
            case 0:
                Class<?> loadClass = this.f10259T.f10260a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                l.e(loadClass, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
                return loadClass;
            default:
                b bVar = this.f10259T;
                Class<?> loadClass2 = bVar.f10260a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                l.e(loadClass2, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
                boolean z2 = false;
                Method getWindowExtensionsMethod = loadClass2.getDeclaredMethod("getWindowExtensions", new Class[0]);
                Class<?> loadClass3 = bVar.f10260a.loadClass("androidx.window.extensions.WindowExtensions");
                l.e(loadClass3, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                l.e(getWindowExtensionsMethod, "getWindowExtensionsMethod");
                if (getWindowExtensionsMethod.getReturnType().equals(loadClass3) && Modifier.isPublic(getWindowExtensionsMethod.getModifiers())) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
        }
    }
}
