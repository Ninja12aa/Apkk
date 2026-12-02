package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import h0.b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    private static volatile a f4462d;

    /* renamed from: e, reason: collision with root package name */
    private static final Object f4463e = new Object();

    /* renamed from: c, reason: collision with root package name */
    final Context f4466c;

    /* renamed from: b, reason: collision with root package name */
    final Set f4465b = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    final Map f4464a = new HashMap();

    a(Context context) {
        this.f4466c = context.getApplicationContext();
    }

    private Object d(Class cls, Set set) {
        Object obj;
        if (i0.a.d()) {
            try {
                i0.a.a(cls.getSimpleName());
            } catch (Throwable th) {
                i0.a.b();
                throw th;
            }
        }
        if (!set.contains(cls)) {
            if (!this.f4464a.containsKey(cls)) {
                set.add(cls);
                try {
                    Initializer initializer = (Initializer) cls.getDeclaredConstructor(null).newInstance(null);
                    List<Class> dependencies = initializer.dependencies();
                    if (!dependencies.isEmpty()) {
                        for (Class cls2 : dependencies) {
                            if (!this.f4464a.containsKey(cls2)) {
                                d(cls2, set);
                            }
                        }
                    }
                    obj = initializer.create(this.f4466c);
                    set.remove(cls);
                    this.f4464a.put(cls, obj);
                } catch (Throwable th2) {
                    throw new b(th2);
                }
            } else {
                obj = this.f4464a.get(cls);
            }
            i0.a.b();
            return obj;
        }
        throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
    }

    public static a e(Context context) {
        if (f4462d == null) {
            synchronized (f4463e) {
                try {
                    if (f4462d == null) {
                        f4462d = new a(context);
                    }
                } finally {
                }
            }
        }
        return f4462d;
    }

    void a(Bundle bundle) {
        String string = this.f4466c.getString(h0.a.f11929a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (Initializer.class.isAssignableFrom(cls)) {
                            this.f4465b.add(cls);
                        }
                    }
                }
                Iterator it = this.f4465b.iterator();
                while (it.hasNext()) {
                    d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e6) {
                throw new b(e6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(Class cls) {
        try {
            try {
                i0.a.a("Startup");
                a(this.f4466c.getPackageManager().getProviderInfo(new ComponentName(this.f4466c, (Class<?>) cls), 128).metaData);
            } catch (PackageManager.NameNotFoundException e6) {
                throw new b(e6);
            }
        } finally {
            i0.a.b();
        }
    }

    Object c(Class cls) {
        Object obj;
        synchronized (f4463e) {
            try {
                obj = this.f4464a.get(cls);
                if (obj == null) {
                    obj = d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public Object f(Class cls) {
        return c(cls);
    }

    public boolean g(Class cls) {
        return this.f4465b.contains(cls);
    }
}
