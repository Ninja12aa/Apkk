package j1;

import android.app.Activity;
import java.lang.reflect.Proxy;
import k1.c;
import k1.d;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.l;
import p1.C1673b;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ClassLoader f10260a;

    public d a(Object obj, e eVar, Activity activity, C1673b c1673b) {
        c cVar = new c(eVar, c1673b);
        Object newProxyInstance = Proxy.newProxyInstance(this.f10260a, new Class[]{b()}, cVar);
        l.e(newProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        obj.getClass().getMethod("addWindowLayoutInfoListener", Activity.class, b()).invoke(obj, activity, newProxyInstance);
        return new d(obj.getClass().getMethod("removeWindowLayoutInfoListener", b()), obj, newProxyInstance);
    }

    public Class b() {
        Class<?> loadClass = this.f10260a.loadClass("java.util.function.Consumer");
        l.e(loadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return loadClass;
    }
}
