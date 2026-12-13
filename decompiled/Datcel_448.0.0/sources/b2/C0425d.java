package b2;

import a.AbstractC0345a;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.extensions.core.util.function.Consumer;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.s;

/* renamed from: b2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0425d extends kotlin.jvm.internal.l implements I7.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9372a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0426e f9373b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0425d(C0426e c0426e, int i9) {
        super(0);
        this.f9372a = i9;
        this.f9373b = c0426e;
    }

    @Override // I7.a
    public final Object invoke() {
        Class cls;
        boolean z8;
        boolean z9;
        switch (this.f9372a) {
            case 0:
                Class<?> loadClass = this.f9373b.f9374a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                kotlin.jvm.internal.k.e(loadClass, "loader.loadClass(FOLDING_FEATURE_CLASS)");
                boolean z10 = false;
                Method getBoundsMethod = loadClass.getMethod("getBounds", new Class[0]);
                Method getTypeMethod = loadClass.getMethod("getType", new Class[0]);
                Method getStateMethod = loadClass.getMethod("getState", new Class[0]);
                kotlin.jvm.internal.k.e(getBoundsMethod, "getBoundsMethod");
                if (getBoundsMethod.getReturnType().equals(AbstractC0345a.h(s.a(Rect.class))) && Modifier.isPublic(getBoundsMethod.getModifiers())) {
                    kotlin.jvm.internal.k.e(getTypeMethod, "getTypeMethod");
                    Class cls2 = Integer.TYPE;
                    if (getTypeMethod.getReturnType().equals(AbstractC0345a.h(s.a(cls2))) && Modifier.isPublic(getTypeMethod.getModifiers())) {
                        kotlin.jvm.internal.k.e(getStateMethod, "getStateMethod");
                        if (getStateMethod.getReturnType().equals(AbstractC0345a.h(s.a(cls2))) && Modifier.isPublic(getStateMethod.getModifiers())) {
                            z10 = true;
                        }
                    }
                }
                return Boolean.valueOf(z10);
            case 1:
                C0426e c0426e = this.f9373b;
                try {
                    cls = c0426e.f9375b.b();
                } catch (ClassNotFoundException unused) {
                    cls = null;
                }
                if (cls == null) {
                    return Boolean.FALSE;
                }
                Class<?> loadClass2 = c0426e.f9374a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                kotlin.jvm.internal.k.e(loadClass2, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method addListenerMethod = loadClass2.getMethod("addWindowLayoutInfoListener", Activity.class, cls);
                Method removeListenerMethod = loadClass2.getMethod("removeWindowLayoutInfoListener", cls);
                kotlin.jvm.internal.k.e(addListenerMethod, "addListenerMethod");
                if (Modifier.isPublic(addListenerMethod.getModifiers())) {
                    kotlin.jvm.internal.k.e(removeListenerMethod, "removeListenerMethod");
                    if (Modifier.isPublic(removeListenerMethod.getModifiers())) {
                        z8 = true;
                        return Boolean.valueOf(z8);
                    }
                }
                z8 = false;
                return Boolean.valueOf(z8);
            case 2:
                Class<?> loadClass3 = this.f9373b.f9374a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                kotlin.jvm.internal.k.e(loadClass3, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method addListenerMethod2 = loadClass3.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
                Method removeListenerMethod2 = loadClass3.getMethod("removeWindowLayoutInfoListener", Consumer.class);
                kotlin.jvm.internal.k.e(addListenerMethod2, "addListenerMethod");
                if (Modifier.isPublic(addListenerMethod2.getModifiers())) {
                    kotlin.jvm.internal.k.e(removeListenerMethod2, "removeListenerMethod");
                    if (Modifier.isPublic(removeListenerMethod2.getModifiers())) {
                        z9 = true;
                        return Boolean.valueOf(z9);
                    }
                }
                z9 = false;
                return Boolean.valueOf(z9);
            default:
                C0426e c0426e2 = this.f9373b;
                Class<?> loadClass4 = c0426e2.f9376c.f7339a.loadClass("androidx.window.extensions.WindowExtensions");
                kotlin.jvm.internal.k.e(loadClass4, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                boolean z11 = false;
                Method getWindowLayoutComponentMethod = loadClass4.getMethod("getWindowLayoutComponent", new Class[0]);
                Class<?> loadClass5 = c0426e2.f9374a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                kotlin.jvm.internal.k.e(loadClass5, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                kotlin.jvm.internal.k.e(getWindowLayoutComponentMethod, "getWindowLayoutComponentMethod");
                if (Modifier.isPublic(getWindowLayoutComponentMethod.getModifiers()) && getWindowLayoutComponentMethod.getReturnType().equals(loadClass5)) {
                    z11 = true;
                }
                return Boolean.valueOf(z11);
        }
    }
}
