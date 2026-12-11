package c1;

import F4.f;
import X2.AbstractC0239e4;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import mx.kelder.R;

/* renamed from: c1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0738a {

    /* renamed from: d, reason: collision with root package name */
    public static volatile C0738a f6528d;

    /* renamed from: e, reason: collision with root package name */
    public static final Object f6529e = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final Context f6532c;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f6531b = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f6530a = new HashMap();

    public C0738a(Context context) {
        this.f6532c = context.getApplicationContext();
    }

    public static C0738a c(Context context) {
        if (f6528d == null) {
            synchronized (f6529e) {
                try {
                    if (f6528d == null) {
                        f6528d = new C0738a(context);
                    }
                } finally {
                }
            }
        }
        return f6528d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f6532c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    hashSet = this.f6531b;
                    if (!hasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (InterfaceC0739b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e6) {
                throw new f(e6);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        Object obj;
        if (AbstractC0239e4.b()) {
            try {
                Trace.beginSection(AbstractC0239e4.d(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        HashMap hashMap = this.f6530a;
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                InterfaceC0739b interfaceC0739b = (InterfaceC0739b) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class> dependencies = interfaceC0739b.dependencies();
                if (!dependencies.isEmpty()) {
                    for (Class cls2 : dependencies) {
                        if (!hashMap.containsKey(cls2)) {
                            b(cls2, hashSet);
                        }
                    }
                }
                obj = interfaceC0739b.a(this.f6532c);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th2) {
                throw new f(th2);
            }
        }
        Trace.endSection();
        return obj;
    }
}
