package a1;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private final Map f40a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b, reason: collision with root package name */
    private final long f41b;

    /* renamed from: c, reason: collision with root package name */
    private long f42c;

    /* renamed from: d, reason: collision with root package name */
    private long f43d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        final Object f44a;

        /* renamed from: b, reason: collision with root package name */
        final int f45b;

        a(Object obj, int i6) {
            this.f44a = obj;
            this.f45b = i6;
        }
    }

    public g(long j6) {
        this.f41b = j6;
        this.f42c = j6;
    }

    private void f() {
        m(this.f42c);
    }

    public void b() {
        m(0L);
    }

    public synchronized Object g(Object obj) {
        Object obj2;
        a aVar = (a) this.f40a.get(obj);
        if (aVar != null) {
            obj2 = aVar.f44a;
        } else {
            obj2 = null;
        }
        return obj2;
    }

    public synchronized long h() {
        return this.f42c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int i(Object obj) {
        return 1;
    }

    public synchronized Object k(Object obj, Object obj2) {
        a aVar;
        int i6 = i(obj2);
        long j6 = i6;
        Object obj3 = null;
        if (j6 >= this.f42c) {
            j(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f43d += j6;
        }
        Map map = this.f40a;
        if (obj2 == null) {
            aVar = null;
        } else {
            aVar = new a(obj2, i6);
        }
        a aVar2 = (a) map.put(obj, aVar);
        if (aVar2 != null) {
            this.f43d -= aVar2.f45b;
            if (!aVar2.f44a.equals(obj2)) {
                j(obj, aVar2.f44a);
            }
        }
        f();
        if (aVar2 != null) {
            obj3 = aVar2.f44a;
        }
        return obj3;
    }

    public synchronized Object l(Object obj) {
        a aVar = (a) this.f40a.remove(obj);
        if (aVar == null) {
            return null;
        }
        this.f43d -= aVar.f45b;
        return aVar.f44a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void m(long j6) {
        while (this.f43d > j6) {
            Iterator it = this.f40a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            a aVar = (a) entry.getValue();
            this.f43d -= aVar.f45b;
            Object key = entry.getKey();
            it.remove();
            j(key, aVar.f44a);
        }
    }

    protected void j(Object obj, Object obj2) {
    }
}
