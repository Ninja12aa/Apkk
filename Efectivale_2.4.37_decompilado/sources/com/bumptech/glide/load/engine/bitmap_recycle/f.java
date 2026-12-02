package com.bumptech.glide.load.engine.bitmap_recycle;

import a1.j;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f implements ArrayPool {

    /* renamed from: a, reason: collision with root package name */
    private final d f6149a = new d();

    /* renamed from: b, reason: collision with root package name */
    private final b f6150b = new b();

    /* renamed from: c, reason: collision with root package name */
    private final Map f6151c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final Map f6152d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private final int f6153e;

    /* renamed from: f, reason: collision with root package name */
    private int f6154f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Poolable {

        /* renamed from: a, reason: collision with root package name */
        private final b f6155a;

        /* renamed from: b, reason: collision with root package name */
        int f6156b;

        /* renamed from: c, reason: collision with root package name */
        private Class f6157c;

        a(b bVar) {
            this.f6155a = bVar;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        public void a() {
            this.f6155a.c(this);
        }

        void b(int i6, Class cls) {
            this.f6156b = i6;
            this.f6157c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f6156b == aVar.f6156b && this.f6157c == aVar.f6157c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i6;
            int i7 = this.f6156b * 31;
            Class cls = this.f6157c;
            if (cls != null) {
                i6 = cls.hashCode();
            } else {
                i6 = 0;
            }
            return i7 + i6;
        }

        public String toString() {
            return "Key{size=" + this.f6156b + "array=" + this.f6157c + '}';
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class b extends com.bumptech.glide.load.engine.bitmap_recycle.a {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i6, Class cls) {
            a aVar = (a) b();
            aVar.b(i6, cls);
            return aVar;
        }
    }

    public f(int i6) {
        this.f6153e = i6;
    }

    private void e(int i6, Class cls) {
        NavigableMap l6 = l(cls);
        Integer num = (Integer) l6.get(Integer.valueOf(i6));
        if (num != null) {
            if (num.intValue() == 1) {
                l6.remove(Integer.valueOf(i6));
                return;
            } else {
                l6.put(Integer.valueOf(i6), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i6 + ", this: " + this);
    }

    private void f() {
        g(this.f6153e);
    }

    private void g(int i6) {
        while (this.f6154f > i6) {
            Object f6 = this.f6149a.f();
            j.e(f6);
            ArrayAdapterInterface h6 = h(f6);
            this.f6154f -= h6.c(f6) * h6.a();
            e(h6.c(f6), f6.getClass());
            if (Log.isLoggable(h6.b(), 2)) {
                h6.b();
                h6.c(f6);
            }
        }
    }

    private ArrayAdapterInterface h(Object obj) {
        return i(obj.getClass());
    }

    private ArrayAdapterInterface i(Class cls) {
        ArrayAdapterInterface cVar;
        ArrayAdapterInterface arrayAdapterInterface = (ArrayAdapterInterface) this.f6152d.get(cls);
        if (arrayAdapterInterface == null) {
            if (cls.equals(int[].class)) {
                cVar = new e();
            } else if (cls.equals(byte[].class)) {
                cVar = new c();
            } else {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            this.f6152d.put(cls, cVar);
            return cVar;
        }
        return arrayAdapterInterface;
    }

    private Object j(a aVar) {
        return this.f6149a.a(aVar);
    }

    private Object k(a aVar, Class cls) {
        ArrayAdapterInterface i6 = i(cls);
        Object j6 = j(aVar);
        if (j6 != null) {
            this.f6154f -= i6.c(j6) * i6.a();
            e(i6.c(j6), cls);
        }
        if (j6 == null) {
            if (Log.isLoggable(i6.b(), 2)) {
                i6.b();
                int i7 = aVar.f6156b;
            }
            return i6.newArray(aVar.f6156b);
        }
        return j6;
    }

    private NavigableMap l(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.f6151c.get(cls);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            this.f6151c.put(cls, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    private boolean m() {
        int i6 = this.f6154f;
        if (i6 != 0 && this.f6153e / i6 < 2) {
            return false;
        }
        return true;
    }

    private boolean n(int i6) {
        if (i6 <= this.f6153e / 2) {
            return true;
        }
        return false;
    }

    private boolean o(int i6, Integer num) {
        if (num != null) {
            if (m() || num.intValue() <= i6 * 8) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized void a(int i6) {
        try {
            if (i6 >= 40) {
                b();
            } else if (i6 >= 20 || i6 == 15) {
                g(this.f6153e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized void b() {
        g(0);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized Object c(int i6, Class cls) {
        return k(this.f6150b.e(i6, cls), cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized Object d(int i6, Class cls) {
        a e6;
        try {
            Integer num = (Integer) l(cls).ceilingKey(Integer.valueOf(i6));
            if (o(i6, num)) {
                e6 = this.f6150b.e(num.intValue(), cls);
            } else {
                e6 = this.f6150b.e(i6, cls);
            }
        } catch (Throwable th) {
            throw th;
        }
        return k(e6, cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized void put(Object obj) {
        Class<?> cls = obj.getClass();
        ArrayAdapterInterface i6 = i(cls);
        int c7 = i6.c(obj);
        int a7 = i6.a() * c7;
        if (!n(a7)) {
            return;
        }
        a e6 = this.f6150b.e(c7, cls);
        this.f6149a.d(e6, obj);
        NavigableMap l6 = l(cls);
        Integer num = (Integer) l6.get(Integer.valueOf(e6.f6156b));
        Integer valueOf = Integer.valueOf(e6.f6156b);
        int i7 = 1;
        if (num != null) {
            i7 = 1 + num.intValue();
        }
        l6.put(valueOf, Integer.valueOf(i7));
        this.f6154f += a7;
        f();
    }
}
