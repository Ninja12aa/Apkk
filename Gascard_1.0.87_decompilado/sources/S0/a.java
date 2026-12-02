package S0;

import G5.i;
import G5.j;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends j implements Function0 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4049H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ b f4050L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(b bVar, int i6) {
        super(0);
        this.f4049H = i6;
        this.f4050L = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z3;
        switch (this.f4049H) {
            case 0:
                Class<?> loadClass = this.f4050L.f4051a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                i.e("loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)", loadClass);
                return loadClass;
            default:
                b bVar = this.f4050L;
                Class<?> loadClass2 = bVar.f4051a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                i.e("loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)", loadClass2);
                Method declaredMethod = loadClass2.getDeclaredMethod("getWindowExtensions", null);
                Class<?> loadClass3 = bVar.f4051a.loadClass("androidx.window.extensions.WindowExtensions");
                i.e("loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)", loadClass3);
                i.e("getWindowExtensionsMethod", declaredMethod);
                if (declaredMethod.getReturnType().equals(loadClass3) && Modifier.isPublic(declaredMethod.getModifiers())) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
        }
    }
}
