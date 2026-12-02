package kotlinx.coroutines.internal;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import x5.o0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f13438a;

    /* renamed from: b, reason: collision with root package name */
    public static final o0 f13439b;

    static {
        i iVar = new i();
        f13438a = iVar;
        o.e("kotlinx.coroutines.fast.service.loader", true);
        f13439b = iVar.a();
    }

    private i() {
    }

    private final o0 a() {
        Object next;
        o0 e6;
        try {
            List n6 = w5.g.n(w5.g.d(ServiceLoader.load(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader()).iterator()));
            Iterator it = n6.iterator();
            if (!it.hasNext()) {
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    int c7 = ((MainDispatcherFactory) next).c();
                    do {
                        Object next2 = it.next();
                        int c8 = ((MainDispatcherFactory) next2).c();
                        if (c7 < c8) {
                            next = next2;
                            c7 = c8;
                        }
                    } while (it.hasNext());
                }
            }
            MainDispatcherFactory mainDispatcherFactory = (MainDispatcherFactory) next;
            if (mainDispatcherFactory != null && (e6 = j.e(mainDispatcherFactory, n6)) != null) {
                return e6;
            }
            j.b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            j.b(th, null, 2, null);
            return null;
        }
    }
}
