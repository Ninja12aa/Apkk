package n1;

import Y2.AbstractC0536t0;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.extensions.core.util.function.Consumer;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.v;

/* renamed from: n1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1632d extends kotlin.jvm.internal.m implements R4.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11290S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C1633e f11291T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1632d(C1633e c1633e, int i5) {
        super(0);
        this.f11290S = i5;
        this.f11291T = c1633e;
    }

    @Override // R4.a
    public final Object invoke() {
        Class cls;
        boolean z2;
        boolean z6;
        switch (this.f11290S) {
            case 0:
                Class<?> loadClass = this.f11291T.f11292a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                kotlin.jvm.internal.l.e(loadClass, "loader.loadClass(FOLDING_FEATURE_CLASS)");
                boolean z7 = false;
                Method getBoundsMethod = loadClass.getMethod("getBounds", new Class[0]);
                Method getTypeMethod = loadClass.getMethod("getType", new Class[0]);
                Method getStateMethod = loadClass.getMethod("getState", new Class[0]);
                kotlin.jvm.internal.l.e(getBoundsMethod, "getBoundsMethod");
                if (AbstractC0536t0.a(getBoundsMethod, v.a(Rect.class)) && Modifier.isPublic(getBoundsMethod.getModifiers())) {
                    kotlin.jvm.internal.l.e(getTypeMethod, "getTypeMethod");
                    Class cls2 = Integer.TYPE;
                    if (AbstractC0536t0.a(getTypeMethod, v.a(cls2)) && Modifier.isPublic(getTypeMethod.getModifiers())) {
                        kotlin.jvm.internal.l.e(getStateMethod, "getStateMethod");
                        if (AbstractC0536t0.a(getStateMethod, v.a(cls2)) && Modifier.isPublic(getStateMethod.getModifiers())) {
                            z7 = true;
                        }
                    }
                }
                return Boolean.valueOf(z7);
            case 1:
                C1633e c1633e = this.f11291T;
                try {
                    cls = c1633e.f11293b.b();
                } catch (ClassNotFoundException unused) {
                    cls = null;
                }
                if (cls == null) {
                    return Boolean.FALSE;
                }
                Class<?> loadClass2 = c1633e.f11292a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                kotlin.jvm.internal.l.e(loadClass2, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method addListenerMethod = loadClass2.getMethod("addWindowLayoutInfoListener", Activity.class, cls);
                Method removeListenerMethod = loadClass2.getMethod("removeWindowLayoutInfoListener", cls);
                kotlin.jvm.internal.l.e(addListenerMethod, "addListenerMethod");
                if (Modifier.isPublic(addListenerMethod.getModifiers())) {
                    kotlin.jvm.internal.l.e(removeListenerMethod, "removeListenerMethod");
                    if (Modifier.isPublic(removeListenerMethod.getModifiers())) {
                        z2 = true;
                        return Boolean.valueOf(z2);
                    }
                }
                z2 = false;
                return Boolean.valueOf(z2);
            case 2:
                Class<?> loadClass3 = this.f11291T.f11292a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                kotlin.jvm.internal.l.e(loadClass3, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method addListenerMethod2 = loadClass3.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
                Method removeListenerMethod2 = loadClass3.getMethod("removeWindowLayoutInfoListener", Consumer.class);
                kotlin.jvm.internal.l.e(addListenerMethod2, "addListenerMethod");
                if (Modifier.isPublic(addListenerMethod2.getModifiers())) {
                    kotlin.jvm.internal.l.e(removeListenerMethod2, "removeListenerMethod");
                    if (Modifier.isPublic(removeListenerMethod2.getModifiers())) {
                        z6 = true;
                        return Boolean.valueOf(z6);
                    }
                }
                z6 = false;
                return Boolean.valueOf(z6);
            default:
                C1633e c1633e2 = this.f11291T;
                Class<?> loadClass4 = c1633e2.f11294c.f10260a.loadClass("androidx.window.extensions.WindowExtensions");
                kotlin.jvm.internal.l.e(loadClass4, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                boolean z8 = false;
                Method getWindowLayoutComponentMethod = loadClass4.getMethod("getWindowLayoutComponent", new Class[0]);
                Class<?> loadClass5 = c1633e2.f11292a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                kotlin.jvm.internal.l.e(loadClass5, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                kotlin.jvm.internal.l.e(getWindowLayoutComponentMethod, "getWindowLayoutComponentMethod");
                if (Modifier.isPublic(getWindowLayoutComponentMethod.getModifiers()) && getWindowLayoutComponentMethod.getReturnType().equals(loadClass5)) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
        }
    }
}
