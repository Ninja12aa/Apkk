package O0;

import O2.AbstractC0379w5;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import com.github.dart_lang.jni.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static volatile a f2279d;

    /* renamed from: e, reason: collision with root package name */
    public static final Object f2280e = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final Context f2283c;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f2282b = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f2281a = new HashMap();

    public a(Context context) {
        this.f2283c = context.getApplicationContext();
    }

    public static a c(Context context) {
        if (f2279d == null) {
            synchronized (f2280e) {
                try {
                    if (f2279d == null) {
                        f2279d = new a(context);
                    }
                } finally {
                }
            }
        }
        return f2279d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f2283c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    hashSet = this.f2282b;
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
            } catch (ClassNotFoundException e5) {
                throw new RuntimeException(e5);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = this.f2281a;
        if (AbstractC0379w5.b()) {
            try {
                Trace.beginSection(AbstractC0379w5.d(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                try {
                    b bVar = (b) cls.getDeclaredConstructor(null).newInstance(null);
                    List<Class> a6 = bVar.a();
                    if (!a6.isEmpty()) {
                        for (Class cls2 : a6) {
                            if (!hashMap.containsKey(cls2)) {
                                b(cls2, hashSet);
                            }
                        }
                    }
                    obj = bVar.b(this.f2283c);
                    hashSet.remove(cls);
                    hashMap.put(cls, obj);
                } catch (Throwable th2) {
                    throw new RuntimeException(th2);
                }
            } else {
                obj = hashMap.get(cls);
            }
            Trace.endSection();
            return obj;
        }
        throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
    }
}
