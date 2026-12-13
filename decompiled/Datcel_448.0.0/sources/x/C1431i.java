package x;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import y.C1504b;
import y.C1505c;

/* renamed from: x.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1431i {
    private int createCount;
    private int evictionCount;
    private int hitCount;
    private final C1504b lock;
    private final C1505c map;
    private int maxSize;
    private int missCount;
    private int putCount;
    private int size;

    public C1431i(int i9) {
        this.maxSize = i9;
        if (i9 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.map = new C1505c();
        this.lock = new C1504b();
    }

    public final int a(Object obj, Object obj2) {
        int sizeOf = sizeOf(obj, obj2);
        if (sizeOf >= 0) {
            return sizeOf;
        }
        throw new IllegalStateException(("Negative size: " + obj + '=' + obj2).toString());
    }

    public Object create(Object key) {
        kotlin.jvm.internal.k.f(key, "key");
        return null;
    }

    public final int createCount() {
        int i9;
        synchronized (this.lock) {
            i9 = this.createCount;
        }
        return i9;
    }

    public void entryRemoved(boolean z8, Object key, Object oldValue, Object obj) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(oldValue, "oldValue");
    }

    public final void evictAll() {
        trimToSize(-1);
    }

    public final int evictionCount() {
        int i9;
        synchronized (this.lock) {
            i9 = this.evictionCount;
        }
        return i9;
    }

    public final Object get(Object key) {
        Object put;
        kotlin.jvm.internal.k.f(key, "key");
        synchronized (this.lock) {
            C1505c c1505c = this.map;
            c1505c.getClass();
            Object obj = c1505c.f17669a.get(key);
            if (obj != null) {
                this.hitCount++;
                return obj;
            }
            this.missCount++;
            Object create = create(key);
            if (create == null) {
                return null;
            }
            synchronized (this.lock) {
                try {
                    this.createCount++;
                    put = this.map.f17669a.put(key, create);
                    if (put != null) {
                        this.map.f17669a.put(key, put);
                    } else {
                        this.size += a(key, create);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (put != null) {
                entryRemoved(false, key, create, put);
                return put;
            }
            trimToSize(this.maxSize);
            return create;
        }
    }

    public final int hitCount() {
        int i9;
        synchronized (this.lock) {
            i9 = this.hitCount;
        }
        return i9;
    }

    public final int maxSize() {
        int i9;
        synchronized (this.lock) {
            i9 = this.maxSize;
        }
        return i9;
    }

    public final int missCount() {
        int i9;
        synchronized (this.lock) {
            i9 = this.missCount;
        }
        return i9;
    }

    public final Object put(Object key, Object value) {
        Object put;
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(value, "value");
        synchronized (this.lock) {
            this.putCount++;
            this.size += a(key, value);
            put = this.map.f17669a.put(key, value);
            if (put != null) {
                this.size -= a(key, put);
            }
        }
        if (put != null) {
            entryRemoved(false, key, put, value);
        }
        trimToSize(this.maxSize);
        return put;
    }

    public final int putCount() {
        int i9;
        synchronized (this.lock) {
            i9 = this.putCount;
        }
        return i9;
    }

    public final Object remove(Object key) {
        Object remove;
        kotlin.jvm.internal.k.f(key, "key");
        synchronized (this.lock) {
            C1505c c1505c = this.map;
            c1505c.getClass();
            remove = c1505c.f17669a.remove(key);
            if (remove != null) {
                this.size -= a(key, remove);
            }
        }
        if (remove != null) {
            entryRemoved(false, key, remove, null);
        }
        return remove;
    }

    public void resize(int i9) {
        if (i9 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        synchronized (this.lock) {
            this.maxSize = i9;
        }
        trimToSize(i9);
    }

    public final int size() {
        int i9;
        synchronized (this.lock) {
            i9 = this.size;
        }
        return i9;
    }

    public int sizeOf(Object key, Object value) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(value, "value");
        return 1;
    }

    public final Map<Object, Object> snapshot() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (this.lock) {
            Set<Map.Entry> entrySet = this.map.f17669a.entrySet();
            kotlin.jvm.internal.k.e(entrySet, "map.entries");
            for (Map.Entry entry : entrySet) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public String toString() {
        String str;
        synchronized (this.lock) {
            try {
                int i9 = this.hitCount;
                int i10 = this.missCount + i9;
                str = "LruCache[maxSize=" + this.maxSize + ",hits=" + this.hitCount + ",misses=" + this.missCount + ",hitRate=" + (i10 != 0 ? (i9 * 100) / i10 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0073, code lost:
    
        throw new java.lang.IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void trimToSize(int i9) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.lock) {
                try {
                    if (this.size < 0 || (this.map.f17669a.isEmpty() && this.size != 0)) {
                        break;
                    }
                    if (this.size <= i9 || this.map.f17669a.isEmpty()) {
                        break;
                    }
                    Set entrySet = this.map.f17669a.entrySet();
                    kotlin.jvm.internal.k.e(entrySet, "map.entries");
                    Map.Entry entry = (Map.Entry) y7.g.R(entrySet);
                    if (entry == null) {
                        return;
                    }
                    key = entry.getKey();
                    value = entry.getValue();
                    C1505c c1505c = this.map;
                    c1505c.getClass();
                    kotlin.jvm.internal.k.f(key, "key");
                    c1505c.f17669a.remove(key);
                    this.size -= a(key, value);
                    this.evictionCount++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            entryRemoved(true, key, value, null);
        }
    }
}
