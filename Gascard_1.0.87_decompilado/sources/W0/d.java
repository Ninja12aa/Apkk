package W0;

import G5.q;
import O2.AbstractC0281m6;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.extensions.core.util.function.Consumer;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d extends G5.j implements Function0 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4797H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ e f4798L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(e eVar, int i6) {
        super(0);
        this.f4797H = i6;
        this.f4798L = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z3;
        Class cls;
        boolean z4;
        boolean z6;
        boolean z7;
        switch (this.f4797H) {
            case 0:
                Class<?> loadClass = this.f4798L.f4799a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                G5.i.e("loader.loadClass(FOLDING_FEATURE_CLASS)", loadClass);
                Method method = loadClass.getMethod("getBounds", null);
                Method method2 = loadClass.getMethod("getType", null);
                Method method3 = loadClass.getMethod("getState", null);
                G5.i.e("getBoundsMethod", method);
                if (AbstractC0281m6.a(method, q.a(Rect.class)) && Modifier.isPublic(method.getModifiers())) {
                    G5.i.e("getTypeMethod", method2);
                    Class cls2 = Integer.TYPE;
                    if (AbstractC0281m6.a(method2, q.a(cls2)) && Modifier.isPublic(method2.getModifiers())) {
                        G5.i.e("getStateMethod", method3);
                        if (AbstractC0281m6.a(method3, q.a(cls2)) && Modifier.isPublic(method3.getModifiers())) {
                            z3 = true;
                            return Boolean.valueOf(z3);
                        }
                    }
                }
                z3 = false;
                return Boolean.valueOf(z3);
            case 1:
                e eVar = this.f4798L;
                try {
                    cls = eVar.f4800b.b();
                } catch (ClassNotFoundException unused) {
                    cls = null;
                }
                if (cls == null) {
                    return Boolean.FALSE;
                }
                Class<?> loadClass2 = eVar.f4799a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                G5.i.e("loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)", loadClass2);
                Method method4 = loadClass2.getMethod("addWindowLayoutInfoListener", Activity.class, cls);
                Method method5 = loadClass2.getMethod("removeWindowLayoutInfoListener", cls);
                G5.i.e("addListenerMethod", method4);
                if (Modifier.isPublic(method4.getModifiers())) {
                    G5.i.e("removeListenerMethod", method5);
                    if (Modifier.isPublic(method5.getModifiers())) {
                        z4 = true;
                        return Boolean.valueOf(z4);
                    }
                }
                z4 = false;
                return Boolean.valueOf(z4);
            case 2:
                Class<?> loadClass3 = this.f4798L.f4799a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                G5.i.e("loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)", loadClass3);
                Method method6 = loadClass3.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
                Method method7 = loadClass3.getMethod("removeWindowLayoutInfoListener", Consumer.class);
                G5.i.e("addListenerMethod", method6);
                if (Modifier.isPublic(method6.getModifiers())) {
                    G5.i.e("removeListenerMethod", method7);
                    if (Modifier.isPublic(method7.getModifiers())) {
                        z6 = true;
                        return Boolean.valueOf(z6);
                    }
                }
                z6 = false;
                return Boolean.valueOf(z6);
            default:
                e eVar2 = this.f4798L;
                Class<?> loadClass4 = eVar2.f4801c.f4051a.loadClass("androidx.window.extensions.WindowExtensions");
                G5.i.e("loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)", loadClass4);
                Method method8 = loadClass4.getMethod("getWindowLayoutComponent", null);
                Class<?> loadClass5 = eVar2.f4799a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                G5.i.e("loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)", loadClass5);
                G5.i.e("getWindowLayoutComponentMethod", method8);
                if (Modifier.isPublic(method8.getModifiers()) && method8.getReturnType().equals(loadClass5)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                return Boolean.valueOf(z7);
        }
    }
}
