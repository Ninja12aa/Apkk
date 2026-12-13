package Q1;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import com.linn.datcel.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static volatile a f5417d;

    /* renamed from: e, reason: collision with root package name */
    public static final Object f5418e = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final Context f5421c;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f5420b = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f5419a = new HashMap();

    public a(Context context) {
        this.f5421c = context.getApplicationContext();
    }

    public static a c(Context context) {
        if (f5417d == null) {
            synchronized (f5418e) {
                try {
                    if (f5417d == null) {
                        f5417d = new a(context);
                    }
                } finally {
                }
            }
        }
        return f5417d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f5421c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    hashSet = this.f5420b;
                    if (!hasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e9) {
                throw new B6.b(e9);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        Object obj;
        if (android.support.v4.media.session.b.w()) {
            try {
                Trace.beginSection(android.support.v4.media.session.b.B(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        HashMap hashMap = this.f5419a;
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                b bVar = (b) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class> a2 = bVar.a();
                if (!a2.isEmpty()) {
                    for (Class cls2 : a2) {
                        if (!hashMap.containsKey(cls2)) {
                            b(cls2, hashSet);
                        }
                    }
                }
                obj = bVar.b(this.f5421c);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th2) {
                throw new B6.b(th2);
            }
        }
        Trace.endSection();
        return obj;
    }
}
