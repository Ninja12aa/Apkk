package Y;

import N2.u;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final int f5251a;

    /* renamed from: b, reason: collision with root package name */
    public final A.j f5252b;

    /* renamed from: c, reason: collision with root package name */
    public final u f5253c;

    /* renamed from: d, reason: collision with root package name */
    public int f5254d;

    /* renamed from: e, reason: collision with root package name */
    public int f5255e;

    /* renamed from: f, reason: collision with root package name */
    public int f5256f;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, N2.u] */
    public j(int i6) {
        this.f5251a = i6;
        if (i6 > 0) {
            this.f5252b = new A.j(22);
            this.f5253c = new Object();
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final Object a(Object obj) {
        G5.i.f("key", obj);
        synchronized (this.f5253c) {
            A.j jVar = this.f5252b;
            jVar.getClass();
            Object obj2 = ((LinkedHashMap) jVar.f24L).get(obj);
            if (obj2 != null) {
                this.f5255e++;
                return obj2;
            }
            this.f5256f++;
            return null;
        }
    }

    public final Object b(Object obj, Object obj2) {
        Object put;
        G5.i.f("key", obj);
        G5.i.f("value", obj2);
        synchronized (this.f5253c) {
            this.f5254d++;
            A.j jVar = this.f5252b;
            jVar.getClass();
            put = ((LinkedHashMap) jVar.f24L).put(obj, obj2);
            if (put != null) {
                this.f5254d--;
            }
        }
        c(this.f5251a);
        return put;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0094, code lost:
    
        throw new java.lang.IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i6) {
        while (true) {
            synchronized (this.f5253c) {
                try {
                    if (this.f5254d < 0 || (((LinkedHashMap) this.f5252b.f24L).isEmpty() && this.f5254d != 0)) {
                        break;
                    }
                    if (this.f5254d <= i6 || ((LinkedHashMap) this.f5252b.f24L).isEmpty()) {
                        break;
                    }
                    Set entrySet = ((LinkedHashMap) this.f5252b.f24L).entrySet();
                    G5.i.e("map.entries", entrySet);
                    Object obj = null;
                    if (entrySet instanceof List) {
                        List list = (List) entrySet;
                        if (!list.isEmpty()) {
                            obj = list.get(0);
                        }
                    } else {
                        Iterator it = entrySet.iterator();
                        if (it.hasNext()) {
                            obj = it.next();
                        }
                    }
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry == null) {
                        return;
                    }
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    A.j jVar = this.f5252b;
                    jVar.getClass();
                    G5.i.f("key", key);
                    ((LinkedHashMap) jVar.f24L).remove(key);
                    int i7 = this.f5254d;
                    G5.i.f("value", value);
                    this.f5254d = i7 - 1;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final String toString() {
        int i6;
        String str;
        synchronized (this.f5253c) {
            try {
                int i7 = this.f5255e;
                int i8 = this.f5256f + i7;
                if (i8 != 0) {
                    i6 = (i7 * 100) / i8;
                } else {
                    i6 = 0;
                }
                str = "LruCache[maxSize=" + this.f5251a + ",hits=" + this.f5255e + ",misses=" + this.f5256f + ",hitRate=" + i6 + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
