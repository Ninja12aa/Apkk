package S0;

import E1.m;
import G5.e;
import G5.i;
import T0.d;
import android.app.Activity;
import java.lang.reflect.Proxy;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ClassLoader f4051a;

    public d a(Object obj, e eVar, Activity activity, Y0.b bVar) {
        m mVar = new m(eVar, bVar);
        Object newProxyInstance = Proxy.newProxyInstance(this.f4051a, new Class[]{b()}, mVar);
        i.e("newProxyInstance(loader,…onsumerClass()), handler)", newProxyInstance);
        obj.getClass().getMethod("addWindowLayoutInfoListener", Activity.class, b()).invoke(obj, activity, newProxyInstance);
        return new d(obj.getClass().getMethod("removeWindowLayoutInfoListener", b()), obj, newProxyInstance);
    }

    public Class b() {
        Class<?> loadClass = this.f4051a.loadClass("java.util.function.Consumer");
        i.e("loader.loadClass(\"java.util.function.Consumer\")", loadClass);
        return loadClass;
    }
}
