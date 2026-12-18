package k;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f13082a;

    /* renamed from: b, reason: collision with root package name */
    private int f13083b;

    /* renamed from: c, reason: collision with root package name */
    private int f13084c;

    /* renamed from: d, reason: collision with root package name */
    private int f13085d;

    /* renamed from: e, reason: collision with root package name */
    private int f13086e;

    /* renamed from: f, reason: collision with root package name */
    private int f13087f;

    /* renamed from: g, reason: collision with root package name */
    private int f13088g;

    /* renamed from: h, reason: collision with root package name */
    private int f13089h;

    public e(int i6) {
        if (i6 > 0) {
            this.f13084c = i6;
            this.f13082a = new LinkedHashMap(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private int f(Object obj, Object obj2) {
        int g6 = g(obj, obj2);
        if (g6 >= 0) {
            return g6;
        }
        throw new IllegalStateException("Negative size: " + obj + "=" + obj2);
    }

    protected Object a(Object obj) {
        return null;
    }

    public final Object c(Object obj) {
        Object put;
        if (obj != null) {
            synchronized (this) {
                try {
                    Object obj2 = this.f13082a.get(obj);
                    if (obj2 != null) {
                        this.f13088g++;
                        return obj2;
                    }
                    this.f13089h++;
                    Object a7 = a(obj);
                    if (a7 == null) {
                        return null;
                    }
                    synchronized (this) {
                        try {
                            this.f13086e++;
                            put = this.f13082a.put(obj, a7);
                            if (put != null) {
                                this.f13082a.put(obj, put);
                            } else {
                                this.f13083b += f(obj, a7);
                            }
                        } finally {
                        }
                    }
                    if (put != null) {
                        b(false, obj, a7, put);
                        return put;
                    }
                    i(this.f13084c);
                    return a7;
                } finally {
                }
            }
        }
        throw new NullPointerException("key == null");
    }

    public final Object d(Object obj, Object obj2) {
        Object put;
        if (obj != null && obj2 != null) {
            synchronized (this) {
                try {
                    this.f13085d++;
                    this.f13083b += f(obj, obj2);
                    put = this.f13082a.put(obj, obj2);
                    if (put != null) {
                        this.f13083b -= f(obj, put);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (put != null) {
                b(false, obj, put, obj2);
            }
            i(this.f13084c);
            return put;
        }
        throw new NullPointerException("key == null || value == null");
    }

    public final Object e(Object obj) {
        Object remove;
        if (obj != null) {
            synchronized (this) {
                try {
                    remove = this.f13082a.remove(obj);
                    if (remove != null) {
                        this.f13083b -= f(obj, remove);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (remove != null) {
                b(false, obj, remove, null);
            }
            return remove;
        }
        throw new NullPointerException("key == null");
    }

    protected int g(Object obj, Object obj2) {
        return 1;
    }

    public final synchronized Map h() {
        return new LinkedHashMap(this.f13082a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0073, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i(int i6) {
        Object key;
        Object value;
        while (true) {
            synchronized (this) {
                try {
                    if (this.f13083b < 0 || (this.f13082a.isEmpty() && this.f13083b != 0)) {
                        break;
                    }
                    if (this.f13083b <= i6 || this.f13082a.isEmpty()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) this.f13082a.entrySet().iterator().next();
                    key = entry.getKey();
                    value = entry.getValue();
                    this.f13082a.remove(key);
                    this.f13083b -= f(key, value);
                    this.f13087f++;
                } finally {
                }
            }
            b(true, key, value, null);
        }
    }

    public final synchronized String toString() {
        int i6;
        try {
            int i7 = this.f13088g;
            int i8 = this.f13089h + i7;
            if (i8 != 0) {
                i6 = (i7 * 100) / i8;
            } else {
                i6 = 0;
            }
        } catch (Throwable th) {
            throw th;
        }
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f13084c), Integer.valueOf(this.f13088g), Integer.valueOf(this.f13089h), Integer.valueOf(i6));
    }

    protected void b(boolean z6, Object obj, Object obj2, Object obj3) {
    }
}
