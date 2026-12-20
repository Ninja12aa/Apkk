package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import v0.c;
import x0.b;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    private static volatile a f4578d;

    /* renamed from: e, reason: collision with root package name */
    private static final Object f4579e = new Object();

    /* renamed from: c, reason: collision with root package name */
    final Context f4582c;

    /* renamed from: b, reason: collision with root package name */
    final Set f4581b = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    final Map f4580a = new HashMap();

    a(Context context) {
        this.f4582c = context.getApplicationContext();
    }

    private Object d(Class cls, Set set) {
        Object obj;
        if (b.d()) {
            try {
                b.a(cls.getSimpleName());
            } catch (Throwable th) {
                b.b();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f4580a.containsKey(cls)) {
            obj = this.f4580a.get(cls);
        } else {
            set.add(cls);
            try {
                v0.a aVar = (v0.a) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class> dependencies = aVar.dependencies();
                if (!dependencies.isEmpty()) {
                    for (Class cls2 : dependencies) {
                        if (!this.f4580a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                obj = aVar.a(this.f4582c);
                set.remove(cls);
                this.f4580a.put(cls, obj);
            } catch (Throwable th2) {
                throw new c(th2);
            }
        }
        b.b();
        return obj;
    }

    public static a e(Context context) {
        if (f4578d == null) {
            synchronized (f4579e) {
                try {
                    if (f4578d == null) {
                        f4578d = new a(context);
                    }
                } finally {
                }
            }
        }
        return f4578d;
    }

    void a() {
        try {
            try {
                b.a("Startup");
                b(this.f4582c.getPackageManager().getProviderInfo(new ComponentName(this.f4582c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
            } catch (PackageManager.NameNotFoundException e10) {
                throw new c(e10);
            }
        } finally {
            b.b();
        }
    }

    void b(Bundle bundle) {
        String string = this.f4582c.getString(v0.b.f34578a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (v0.a.class.isAssignableFrom(cls)) {
                            this.f4581b.add(cls);
                        }
                    }
                }
                Iterator it = this.f4581b.iterator();
                while (it.hasNext()) {
                    d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new c(e10);
            }
        }
    }

    Object c(Class cls) {
        Object obj;
        synchronized (f4579e) {
            try {
                obj = this.f4580a.get(cls);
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
        return this.f4581b.contains(cls);
    }
}
