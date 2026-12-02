package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.module.GlideModule;
import com.bumptech.glide.request.target.Target;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class Glide implements ComponentCallbacks2 {

    /* renamed from: n, reason: collision with root package name */
    private static volatile Glide f5830n;

    /* renamed from: o, reason: collision with root package name */
    private static volatile boolean f5831o;

    /* renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.g f5832b;

    /* renamed from: e, reason: collision with root package name */
    private final BitmapPool f5833e;

    /* renamed from: f, reason: collision with root package name */
    private final MemoryCache f5834f;

    /* renamed from: g, reason: collision with root package name */
    private final c f5835g;

    /* renamed from: h, reason: collision with root package name */
    private final ArrayPool f5836h;

    /* renamed from: i, reason: collision with root package name */
    private final RequestManagerRetriever f5837i;

    /* renamed from: j, reason: collision with root package name */
    private final ConnectivityMonitorFactory f5838j;

    /* renamed from: l, reason: collision with root package name */
    private final RequestOptionsFactory f5840l;

    /* renamed from: k, reason: collision with root package name */
    private final List f5839k = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    private d f5841m = d.NORMAL;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface RequestOptionsFactory {
        x0.b build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Glide(Context context, com.bumptech.glide.load.engine.g gVar, MemoryCache memoryCache, BitmapPool bitmapPool, ArrayPool arrayPool, RequestManagerRetriever requestManagerRetriever, ConnectivityMonitorFactory connectivityMonitorFactory, int i6, RequestOptionsFactory requestOptionsFactory, Map map, List list, List list2, com.bumptech.glide.module.a aVar, GlideExperiments glideExperiments) {
        this.f5832b = gVar;
        this.f5833e = bitmapPool;
        this.f5836h = arrayPool;
        this.f5834f = memoryCache;
        this.f5837i = requestManagerRetriever;
        this.f5838j = connectivityMonitorFactory;
        this.f5840l = requestOptionsFactory;
        this.f5835g = new c(context, arrayPool, h.d(this, list2, aVar), new y0.f(), requestOptionsFactory, map, list, gVar, glideExperiments, i6);
    }

    static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (!f5831o) {
            f5831o = true;
            try {
                m(context, generatedAppGlideModule);
                return;
            } finally {
                f5831o = false;
            }
        }
        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
    }

    public static Glide c(Context context) {
        if (f5830n == null) {
            GeneratedAppGlideModule d6 = d(context.getApplicationContext());
            synchronized (Glide.class) {
                try {
                    if (f5830n == null) {
                        a(context, d6);
                    }
                } finally {
                }
            }
        }
        return f5830n;
    }

    private static GeneratedAppGlideModule d(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                return null;
            }
            return null;
        } catch (IllegalAccessException e6) {
            q(e6);
            return null;
        } catch (InstantiationException e7) {
            q(e7);
            return null;
        } catch (NoSuchMethodException e8) {
            q(e8);
            return null;
        } catch (InvocationTargetException e9) {
            q(e9);
            return null;
        }
    }

    private static RequestManagerRetriever l(Context context) {
        a1.j.f(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return c(context).k();
    }

    private static void m(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        n(context, new b(), generatedAppGlideModule);
    }

    private static void n(Context context, b bVar, GeneratedAppGlideModule generatedAppGlideModule) {
        RequestManagerRetriever.RequestManagerFactory requestManagerFactory;
        Context applicationContext = context.getApplicationContext();
        List list = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            list = new com.bumptech.glide.module.c(applicationContext).b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set d6 = generatedAppGlideModule.d();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GlideModule glideModule = (GlideModule) it.next();
                if (d6.contains(glideModule.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        glideModule.toString();
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((GlideModule) it2.next()).getClass().toString();
            }
        }
        if (generatedAppGlideModule != null) {
            requestManagerFactory = generatedAppGlideModule.e();
        } else {
            requestManagerFactory = null;
        }
        bVar.b(requestManagerFactory);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            ((GlideModule) it3.next()).a(applicationContext, bVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.a(applicationContext, bVar);
        }
        Glide a7 = bVar.a(applicationContext, list, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(a7);
        f5830n = a7;
    }

    private static void q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public static j t(Context context) {
        return l(context).d(context);
    }

    public void b() {
        a1.k.a();
        this.f5834f.b();
        this.f5833e.b();
        this.f5836h.b();
    }

    public ArrayPool e() {
        return this.f5836h;
    }

    public BitmapPool f() {
        return this.f5833e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConnectivityMonitorFactory g() {
        return this.f5838j;
    }

    public Context h() {
        return this.f5835g.getBaseContext();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c i() {
        return this.f5835g;
    }

    public g j() {
        return this.f5835g.i();
    }

    public RequestManagerRetriever k() {
        return this.f5837i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(j jVar) {
        synchronized (this.f5839k) {
            try {
                if (!this.f5839k.contains(jVar)) {
                    this.f5839k.add(jVar);
                } else {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i6) {
        r(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p(Target target) {
        synchronized (this.f5839k) {
            try {
                Iterator it = this.f5839k.iterator();
                while (it.hasNext()) {
                    if (((j) it.next()).z(target)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(int i6) {
        a1.k.a();
        synchronized (this.f5839k) {
            try {
                Iterator it = this.f5839k.iterator();
                while (it.hasNext()) {
                    ((j) it.next()).onTrimMemory(i6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f5834f.a(i6);
        this.f5833e.a(i6);
        this.f5836h.a(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(j jVar) {
        synchronized (this.f5839k) {
            try {
                if (this.f5839k.contains(jVar)) {
                    this.f5839k.remove(jVar);
                } else {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
