package K3;

import F2.C;
import android.content.Context;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentDiscovery;
import com.google.firebase.components.ComponentRuntime;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f2284b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static h f2285c;

    /* renamed from: a, reason: collision with root package name */
    public ComponentRuntime f2286a;

    public static h c() {
        h hVar;
        synchronized (f2284b) {
            C.k(f2285c != null, "MlKitContext has not been initialized");
            hVar = f2285c;
            C.h(hVar);
        }
        return hVar;
    }

    public static h d(Context context, G.a aVar) {
        h hVar;
        synchronized (f2284b) {
            C.k(f2285c == null, "MlKitContext is already initialized");
            h hVar2 = new h();
            f2285c = hVar2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ComponentRuntime build = ComponentRuntime.builder(aVar).addLazyComponentRegistrars(ComponentDiscovery.forContext(context, MlKitComponentDiscoveryService.class).discoverLazy()).addComponent(Component.of(context, (Class<Context>) Context.class, (Class<? super Context>[]) new Class[0])).addComponent(Component.of(hVar2, (Class<h>) h.class, (Class<? super h>[]) new Class[0])).build();
            hVar2.f2286a = build;
            build.initializeEagerComponents(true);
            hVar = f2285c;
        }
        return hVar;
    }

    public final Object a(Class cls) {
        C.k(f2285c == this, "MlKitContext has been deleted");
        C.h(this.f2286a);
        return this.f2286a.get(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
