package j$.util.concurrent;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import okhttp3.internal.http2.Settings;

/* loaded from: classes2.dex */
public class ConcurrentHashMap<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable, u {

    /* renamed from: g, reason: collision with root package name */
    public static final int f12372g = Runtime.getRuntime().availableProcessors();

    /* renamed from: h, reason: collision with root package name */
    public static final j$.sun.misc.a f12373h;

    /* renamed from: i, reason: collision with root package name */
    public static final long f12374i;

    /* renamed from: j, reason: collision with root package name */
    public static final long f12375j;

    /* renamed from: k, reason: collision with root package name */
    public static final long f12376k;

    /* renamed from: l, reason: collision with root package name */
    public static final long f12377l;

    /* renamed from: m, reason: collision with root package name */
    public static final long f12378m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f12379n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f12380o;
    private static final ObjectStreamField[] serialPersistentFields;
    private static final long serialVersionUID = 7249069246763182397L;

    /* renamed from: a, reason: collision with root package name */
    public volatile transient l[] f12381a;

    /* renamed from: b, reason: collision with root package name */
    public volatile transient l[] f12382b;
    private volatile transient long baseCount;

    /* renamed from: c, reason: collision with root package name */
    public volatile transient c[] f12383c;
    private volatile transient int cellsBusy;

    /* renamed from: d, reason: collision with root package name */
    public transient i f12384d;

    /* renamed from: e, reason: collision with root package name */
    public transient s f12385e;

    /* renamed from: f, reason: collision with root package name */
    public transient e f12386f;
    private volatile transient int sizeCtl;
    private volatile transient int transferIndex;

    public static final int i(int i6) {
        return (i6 ^ (i6 >>> 16)) & Integer.MAX_VALUE;
    }

    static {
        Class cls = Integer.TYPE;
        serialPersistentFields = new ObjectStreamField[]{new ObjectStreamField("segments", n[].class), new ObjectStreamField("segmentMask", cls), new ObjectStreamField("segmentShift", cls)};
        j$.sun.misc.a aVar = j$.sun.misc.a.f12115b;
        f12373h = aVar;
        f12374i = aVar.h(ConcurrentHashMap.class, "sizeCtl");
        f12375j = aVar.h(ConcurrentHashMap.class, "transferIndex");
        f12376k = aVar.h(ConcurrentHashMap.class, "baseCount");
        f12377l = aVar.h(ConcurrentHashMap.class, "cellsBusy");
        f12378m = aVar.h(c.class, "value");
        f12379n = aVar.a(l[].class);
        int b7 = aVar.b(l[].class);
        if (((b7 - 1) & b7) != 0) {
            throw new ExceptionInInitializerError("array index scale not a power of two");
        }
        f12380o = 31 - Integer.numberOfLeadingZeros(b7);
    }

    public static final int l(int i6) {
        int numberOfLeadingZeros = (-1) >>> Integer.numberOfLeadingZeros(i6 - 1);
        if (numberOfLeadingZeros < 0) {
            return 1;
        }
        if (numberOfLeadingZeros >= 1073741824) {
            return 1073741824;
        }
        return numberOfLeadingZeros + 1;
    }

    public static Class c(Object obj) {
        Type[] actualTypeArguments;
        if (!(obj instanceof Comparable)) {
            return null;
        }
        Class<?> cls = obj.getClass();
        if (cls != String.class) {
            Type[] genericInterfaces = cls.getGenericInterfaces();
            if (genericInterfaces == null) {
                return null;
            }
            for (Type type : genericInterfaces) {
                if (type instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type;
                    if (parameterizedType.getRawType() == Comparable.class && (actualTypeArguments = parameterizedType.getActualTypeArguments()) != null && actualTypeArguments.length == 1 && actualTypeArguments[0] == cls) {
                    }
                }
            }
            return null;
        }
        return cls;
    }

    public static final l k(l[] lVarArr, int i6) {
        return (l) f12373h.f(lVarArr, (i6 << f12380o) + f12379n);
    }

    public static final boolean b(l[] lVarArr, int i6, l lVar) {
        return j$.com.android.tools.r8.a.C(f12373h.f12116a, lVarArr, (i6 << f12380o) + f12379n, lVar);
    }

    public static final void h(l[] lVarArr, int i6, l lVar) {
        f12373h.j(lVarArr, (i6 << f12380o) + f12379n, lVar);
    }

    public ConcurrentHashMap() {
    }

    public ConcurrentHashMap(int i6, float f6, int i7) {
        if (f6 <= 0.0f || i6 < 0 || i7 <= 0) {
            throw new IllegalArgumentException();
        }
        long j6 = (long) (((i6 < i7 ? i7 : i6) / f6) + 1.0d);
        this.sizeCtl = j6 >= 1073741824 ? 1073741824 : l((int) j6);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long j6 = j();
        if (j6 < 0) {
            return 0;
        }
        if (j6 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return j() <= 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004c, code lost:
    
        return (V) r1.f12408c;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public V get(Object obj) {
        int length;
        l k6;
        Object obj2;
        int i6 = i(obj.hashCode());
        l[] lVarArr = this.f12381a;
        if (lVarArr == null || (length = lVarArr.length) <= 0 || (k6 = k(lVarArr, (length - 1) & i6)) == null) {
            return null;
        }
        int i7 = k6.f12406a;
        if (i7 == i6) {
            Object obj3 = k6.f12407b;
            if (obj3 == obj || (obj3 != null && obj.equals(obj3))) {
                return (V) k6.f12408c;
            }
        } else if (i7 < 0) {
            l a7 = k6.a(i6, obj);
            if (a7 != null) {
                return (V) a7.f12408c;
            }
            return null;
        }
        while (true) {
            k6 = k6.f12409d;
            if (k6 == null) {
                return null;
            }
            if (k6.f12406a != i6 || ((obj2 = k6.f12407b) != obj && (obj2 == null || !obj.equals(obj2)))) {
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        obj.getClass();
        l[] lVarArr = this.f12381a;
        if (lVarArr != null) {
            p pVar = new p(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                l a7 = pVar.a();
                if (a7 == null) {
                    break;
                }
                Object obj2 = a7.f12408c;
                if (obj2 == obj) {
                    return true;
                }
                if (obj2 != null && obj.equals(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k6, V v6) {
        return (V) f(k6, v6, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b4, code lost:
    
        a(1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b9, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00a5, code lost:
    
        throw new java.lang.IllegalStateException("Recursive update");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Object obj, Object obj2, boolean z6) {
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        if (obj == null) {
            throw null;
        }
        if (obj2 == null) {
            throw null;
        }
        int i6 = i(obj.hashCode());
        l[] lVarArr = this.f12381a;
        int i7 = 0;
        while (true) {
            if (lVarArr != null) {
                int length = lVarArr.length;
                if (length != 0) {
                    int i8 = (length - 1) & i6;
                    l k6 = k(lVarArr, i8);
                    if (k6 == null) {
                        if (b(lVarArr, i8, new l(i6, obj, obj2))) {
                            break;
                        }
                    } else {
                        int i9 = k6.f12406a;
                        if (i9 == -1) {
                            lVarArr = d(lVarArr, k6);
                        } else {
                            if (z6 && i9 == i6 && (((obj5 = k6.f12407b) == obj || (obj5 != null && obj.equals(obj5))) && (obj6 = k6.f12408c) != null)) {
                                return obj6;
                            }
                            synchronized (k6) {
                                try {
                                    if (k(lVarArr, i8) == k6) {
                                        if (i9 >= 0) {
                                            i7 = 1;
                                            l lVar = k6;
                                            while (true) {
                                                if (lVar.f12406a == i6 && ((obj4 = lVar.f12407b) == obj || (obj4 != null && obj.equals(obj4)))) {
                                                    break;
                                                }
                                                l lVar2 = lVar.f12409d;
                                                if (lVar2 == null) {
                                                    lVar.f12409d = new l(i6, obj, obj2);
                                                    break;
                                                }
                                                i7++;
                                                lVar = lVar2;
                                            }
                                            obj3 = lVar.f12408c;
                                            if (!z6) {
                                                lVar.f12408c = obj2;
                                            }
                                        } else if (k6 instanceof q) {
                                            r e6 = ((q) k6).e(i6, obj, obj2);
                                            if (e6 != null) {
                                                Object obj7 = e6.f12408c;
                                                if (!z6) {
                                                    e6.f12408c = obj2;
                                                }
                                                obj3 = obj7;
                                            } else {
                                                obj3 = null;
                                            }
                                            i7 = 2;
                                        } else if (k6 instanceof m) {
                                            break;
                                        }
                                    }
                                    obj3 = null;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (i7 != 0) {
                                if (i7 >= 8) {
                                    n(lVarArr, i8);
                                }
                                if (obj3 != null) {
                                    return obj3;
                                }
                            }
                        }
                    }
                }
            }
            lVarArr = e();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        o(map.size());
        for (Map.Entry<K, V> entry : map.entrySet()) {
            f(entry.getKey(), entry.getValue(), false);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        return (V) g(obj, null, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x00ae, code lost:
    
        throw new java.lang.IllegalStateException("Recursive update");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Object obj, Object obj2, Object obj3) {
        int length;
        int i6;
        l k6;
        boolean z6;
        Object obj4;
        r b7;
        Object obj5;
        int i7 = i(obj.hashCode());
        l[] lVarArr = this.f12381a;
        while (true) {
            if (lVarArr == null || (length = lVarArr.length) == 0 || (k6 = k(lVarArr, (i6 = (length - 1) & i7))) == null) {
                break;
            }
            int i8 = k6.f12406a;
            if (i8 == -1) {
                lVarArr = d(lVarArr, k6);
            } else {
                synchronized (k6) {
                    try {
                        if (k(lVarArr, i6) == k6) {
                            z6 = true;
                            if (i8 >= 0) {
                                l lVar = null;
                                l lVar2 = k6;
                                while (true) {
                                    if (lVar2.f12406a == i7 && ((obj5 = lVar2.f12407b) == obj || (obj5 != null && obj.equals(obj5)))) {
                                        break;
                                    }
                                    l lVar3 = lVar2.f12409d;
                                    if (lVar3 == null) {
                                        break;
                                    }
                                    lVar = lVar2;
                                    lVar2 = lVar3;
                                }
                                obj4 = lVar2.f12408c;
                                if (obj3 == null || obj3 == obj4 || (obj4 != null && obj3.equals(obj4))) {
                                    if (obj2 != null) {
                                        lVar2.f12408c = obj2;
                                    } else if (lVar != null) {
                                        lVar.f12409d = lVar2.f12409d;
                                    } else {
                                        h(lVarArr, i6, lVar2.f12409d);
                                    }
                                }
                                obj4 = null;
                            } else if (k6 instanceof q) {
                                q qVar = (q) k6;
                                r rVar = qVar.f12424e;
                                if (rVar != null && (b7 = rVar.b(i7, obj, null)) != null) {
                                    obj4 = b7.f12408c;
                                    if (obj3 == null || obj3 == obj4 || (obj4 != null && obj3.equals(obj4))) {
                                        if (obj2 != null) {
                                            b7.f12408c = obj2;
                                        } else if (qVar.f(b7)) {
                                            h(lVarArr, i6, p(qVar.f12425f));
                                        }
                                    }
                                }
                                obj4 = null;
                            } else if (k6 instanceof m) {
                                break;
                            }
                        }
                        z6 = false;
                        obj4 = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z6) {
                    if (obj4 != null) {
                        if (obj2 == null) {
                            a(-1L, -1);
                        }
                        return obj4;
                    }
                }
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        l k6;
        l lVar;
        l[] lVarArr = this.f12381a;
        long j6 = 0;
        loop0: while (true) {
            int i6 = 0;
            while (lVarArr != null && i6 < lVarArr.length) {
                k6 = k(lVarArr, i6);
                if (k6 == null) {
                    i6++;
                } else {
                    int i7 = k6.f12406a;
                    if (i7 == -1) {
                        break;
                    }
                    synchronized (k6) {
                        try {
                            if (k(lVarArr, i6) == k6) {
                                if (i7 >= 0) {
                                    lVar = k6;
                                } else {
                                    lVar = k6 instanceof q ? ((q) k6).f12425f : null;
                                }
                                while (lVar != null) {
                                    j6--;
                                    lVar = lVar.f12409d;
                                }
                                h(lVarArr, i6, null);
                                i6++;
                            }
                        } finally {
                        }
                    }
                }
            }
            lVarArr = d(lVarArr, k6);
        }
        if (j6 != 0) {
            a(j6, -1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [j$.util.concurrent.b, j$.util.concurrent.i, java.util.Set] */
    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        i iVar = this.f12384d;
        if (iVar != null) {
            return iVar;
        }
        ?? bVar = new b(this);
        this.f12384d = bVar;
        return bVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        s sVar = this.f12385e;
        if (sVar != null) {
            return sVar;
        }
        b bVar = new b(this);
        this.f12385e = bVar;
        return bVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [j$.util.concurrent.b, j$.util.concurrent.e, java.util.Set] */
    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        e eVar = this.f12386f;
        if (eVar != null) {
            return eVar;
        }
        ?? bVar = new b(this);
        this.f12386f = bVar;
        return bVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        l[] lVarArr = this.f12381a;
        int i6 = 0;
        if (lVarArr != null) {
            p pVar = new p(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                l a7 = pVar.a();
                if (a7 == null) {
                    break;
                }
                i6 += a7.f12408c.hashCode() ^ a7.f12407b.hashCode();
            }
        }
        return i6;
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        l[] lVarArr = this.f12381a;
        int length = lVarArr == null ? 0 : lVarArr.length;
        p pVar = new p(lVarArr, length, 0, length);
        StringBuilder sb = new StringBuilder("{");
        l a7 = pVar.a();
        if (a7 != null) {
            while (true) {
                Object obj = a7.f12407b;
                Object obj2 = a7.f12408c;
                if (obj == this) {
                    obj = "(this Map)";
                }
                sb.append(obj);
                sb.append('=');
                if (obj2 == this) {
                    obj2 = "(this Map)";
                }
                sb.append(obj2);
                a7 = pVar.a();
                if (a7 == null) {
                    break;
                }
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        V value;
        V v6;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        l[] lVarArr = this.f12381a;
        int length = lVarArr == null ? 0 : lVarArr.length;
        p pVar = new p(lVarArr, length, 0, length);
        while (true) {
            l a7 = pVar.a();
            if (a7 != null) {
                Object obj2 = a7.f12408c;
                Object obj3 = map.get(a7.f12407b);
                if (obj3 == null || (obj3 != obj2 && !obj3.equals(obj2))) {
                    break;
                }
            } else {
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    K key = entry.getKey();
                    if (key == null || (value = entry.getValue()) == null || (v6 = get(key)) == null || (value != v6 && !value.equals(v6))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void writeObject(ObjectOutputStream objectOutputStream) {
        int i6 = 0;
        int i7 = 1;
        while (i7 < 16) {
            i6++;
            i7 <<= 1;
        }
        int i8 = 32 - i6;
        int i9 = i7 - 1;
        n[] nVarArr = new n[16];
        for (int i10 = 0; i10 < 16; i10++) {
            nVarArr[i10] = new ReentrantLock();
        }
        ObjectOutputStream.PutField putFields = objectOutputStream.putFields();
        putFields.put("segments", nVarArr);
        putFields.put("segmentShift", i8);
        putFields.put("segmentMask", i9);
        objectOutputStream.writeFields();
        l[] lVarArr = this.f12381a;
        if (lVarArr != null) {
            p pVar = new p(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                l a7 = pVar.a();
                if (a7 == null) {
                    break;
                }
                objectOutputStream.writeObject(a7.f12407b);
                objectOutputStream.writeObject(a7.f12408c);
            }
        }
        objectOutputStream.writeObject(null);
        objectOutputStream.writeObject(null);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        long j6;
        long j7;
        Object obj;
        this.sizeCtl = -1;
        objectInputStream.defaultReadObject();
        long j8 = 0;
        long j9 = 0;
        l lVar = null;
        while (true) {
            Object readObject = objectInputStream.readObject();
            Object readObject2 = objectInputStream.readObject();
            j6 = 1;
            if (readObject == null || readObject2 == null) {
                break;
            }
            j9++;
            lVar = new l(i(readObject.hashCode()), readObject, readObject2, lVar);
        }
        if (j9 == 0) {
            this.sizeCtl = 0;
            return;
        }
        long j10 = (long) ((((float) j9) / 0.75f) + 1.0d);
        int l6 = j10 >= 1073741824 ? 1073741824 : l((int) j10);
        l[] lVarArr = new l[l6];
        int i6 = l6 - 1;
        while (lVar != null) {
            l lVar2 = lVar.f12409d;
            int i7 = lVar.f12406a;
            int i8 = i7 & i6;
            l k6 = k(lVarArr, i8);
            boolean z6 = true;
            if (k6 == null) {
                j7 = j6;
            } else {
                Object obj2 = lVar.f12407b;
                if (k6.f12406a < 0) {
                    if (((q) k6).e(i7, obj2, lVar.f12408c) == null) {
                        j8 += j6;
                    }
                    j7 = j6;
                } else {
                    j7 = j6;
                    int i9 = 0;
                    for (l lVar3 = k6; lVar3 != null; lVar3 = lVar3.f12409d) {
                        if (lVar3.f12406a == i7 && ((obj = lVar3.f12407b) == obj2 || (obj != null && obj2.equals(obj)))) {
                            z6 = false;
                            break;
                        }
                        i9++;
                    }
                    if (z6 && i9 >= 8) {
                        j8 += j7;
                        lVar.f12409d = k6;
                        l lVar4 = lVar;
                        r rVar = null;
                        r rVar2 = null;
                        while (lVar4 != null) {
                            r rVar3 = new r(lVar4.f12406a, lVar4.f12407b, lVar4.f12408c, null, null);
                            rVar3.f12430h = rVar2;
                            if (rVar2 == null) {
                                rVar = rVar3;
                            } else {
                                rVar2.f12409d = rVar3;
                            }
                            lVar4 = lVar4.f12409d;
                            rVar2 = rVar3;
                        }
                        h(lVarArr, i8, new q(rVar));
                    }
                }
                z6 = false;
            }
            if (z6) {
                j8 += j7;
                lVar.f12409d = k6;
                h(lVarArr, i8, lVar);
            }
            lVar = lVar2;
            j6 = j7;
        }
        this.f12381a = lVarArr;
        this.sizeCtl = l6 - (l6 >>> 2);
        this.baseCount = j8;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public V putIfAbsent(K k6, V v6) {
        return (V) f(k6, v6, true);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public boolean remove(Object obj, Object obj2) {
        obj.getClass();
        return (obj2 == null || g(obj, null, obj2) == null) ? false : true;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        if (obj == null || obj2 == null || obj3 == null) {
            throw null;
        }
        return g(obj, obj3, obj2) != null;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object replace(Object obj, Object obj2) {
        if (obj == null) {
            throw null;
        }
        if (obj2 == null) {
            throw null;
        }
        return g(obj, obj2, null);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        V v6 = get(obj);
        return v6 == null ? obj2 : v6;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final void forEach(BiConsumer biConsumer) {
        biConsumer.getClass();
        l[] lVarArr = this.f12381a;
        if (lVarArr == null) {
            return;
        }
        p pVar = new p(lVarArr, lVarArr.length, 0, lVarArr.length);
        while (true) {
            l a7 = pVar.a();
            if (a7 == null) {
                return;
            } else {
                biConsumer.accept(a7.f12407b, a7.f12408c);
            }
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final void replaceAll(BiFunction biFunction) {
        biFunction.getClass();
        l[] lVarArr = this.f12381a;
        if (lVarArr == null) {
            return;
        }
        p pVar = new p(lVarArr, lVarArr.length, 0, lVarArr.length);
        while (true) {
            l a7 = pVar.a();
            if (a7 == null) {
                return;
            }
            Object obj = a7.f12408c;
            Object obj2 = a7.f12407b;
            do {
                Object apply = biFunction.apply(obj2, obj);
                apply.getClass();
                if (g(obj2, apply, obj) == null) {
                    obj = get(obj2);
                }
            } while (obj != null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f2, code lost:
    
        if (r5 == null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f4, code lost:
    
        a(1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f9, code lost:
    
        return r5;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object computeIfAbsent(Object obj, Function function) {
        r b7;
        Object obj2;
        Object obj3;
        Object obj4;
        if (obj == null) {
            throw null;
        }
        if (function == null) {
            throw null;
        }
        int i6 = i(obj.hashCode());
        l[] lVarArr = this.f12381a;
        Object obj5 = null;
        int i7 = 0;
        while (true) {
            if (lVarArr != null) {
                int length = lVarArr.length;
                if (length != 0) {
                    int i8 = (length - 1) & i6;
                    l k6 = k(lVarArr, i8);
                    boolean z6 = true;
                    if (k6 == null) {
                        m mVar = new m();
                        synchronized (mVar) {
                            try {
                                if (b(lVarArr, i8, mVar)) {
                                    try {
                                        obj5 = function.apply(obj);
                                        h(lVarArr, i8, obj5 != null ? new l(i6, obj, obj5) : null);
                                        i7 = 1;
                                    } catch (Throwable th) {
                                        h(lVarArr, i8, null);
                                        throw th;
                                    }
                                }
                            } finally {
                            }
                        }
                        if (i7 != 0) {
                        }
                    } else {
                        int i9 = k6.f12406a;
                        if (i9 == -1) {
                            lVarArr = d(lVarArr, k6);
                        } else {
                            if (i9 == i6 && (((obj3 = k6.f12407b) == obj || (obj3 != null && obj.equals(obj3))) && (obj4 = k6.f12408c) != null)) {
                                return obj4;
                            }
                            synchronized (k6) {
                                try {
                                    if (k(lVarArr, i8) == k6) {
                                        if (i9 >= 0) {
                                            l lVar = k6;
                                            i7 = 1;
                                            while (true) {
                                                if (lVar.f12406a == i6 && ((obj2 = lVar.f12407b) == obj || (obj2 != null && obj.equals(obj2)))) {
                                                    break;
                                                }
                                                l lVar2 = lVar.f12409d;
                                                if (lVar2 == null) {
                                                    Object apply = function.apply(obj);
                                                    if (apply == null) {
                                                        z6 = false;
                                                    } else {
                                                        if (lVar.f12409d != null) {
                                                            throw new IllegalStateException("Recursive update");
                                                        }
                                                        lVar.f12409d = new l(i6, obj, apply);
                                                    }
                                                    obj5 = apply;
                                                } else {
                                                    i7++;
                                                    lVar = lVar2;
                                                }
                                            }
                                            obj5 = lVar.f12408c;
                                        } else if (k6 instanceof q) {
                                            q qVar = (q) k6;
                                            r rVar = qVar.f12424e;
                                            if (rVar != null && (b7 = rVar.b(i6, obj, null)) != null) {
                                                z6 = false;
                                                obj5 = b7.f12408c;
                                            } else {
                                                obj5 = function.apply(obj);
                                                if (obj5 != null) {
                                                    qVar.e(i6, obj, obj5);
                                                } else {
                                                    z6 = false;
                                                }
                                            }
                                            i7 = 2;
                                        } else if (k6 instanceof m) {
                                            throw new IllegalStateException("Recursive update");
                                        }
                                    }
                                    z6 = false;
                                } finally {
                                }
                            }
                            if (i7 != 0) {
                                if (i7 >= 8) {
                                    n(lVarArr, i8);
                                }
                                if (!z6) {
                                    return obj5;
                                }
                            }
                        }
                    }
                }
            }
            lVarArr = e();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00aa, code lost:
    
        throw new java.lang.IllegalStateException("Recursive update");
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        r b7;
        Object obj2;
        if (obj == null) {
            throw null;
        }
        if (biFunction == null) {
            throw null;
        }
        int i6 = i(obj.hashCode());
        l[] lVarArr = this.f12381a;
        int i7 = 0;
        Object obj3 = null;
        int i8 = 0;
        while (true) {
            if (lVarArr != null) {
                int length = lVarArr.length;
                if (length != 0) {
                    int i9 = (length - 1) & i6;
                    l k6 = k(lVarArr, i9);
                    if (k6 == null) {
                        break;
                    }
                    int i10 = k6.f12406a;
                    if (i10 == -1) {
                        lVarArr = d(lVarArr, k6);
                    } else {
                        synchronized (k6) {
                            try {
                                if (k(lVarArr, i9) == k6) {
                                    if (i10 >= 0) {
                                        i8 = 1;
                                        l lVar = null;
                                        l lVar2 = k6;
                                        while (true) {
                                            if (lVar2.f12406a == i6 && ((obj2 = lVar2.f12407b) == obj || (obj2 != null && obj.equals(obj2)))) {
                                                break;
                                            }
                                            l lVar3 = lVar2.f12409d;
                                            if (lVar3 == null) {
                                                break;
                                            }
                                            i8++;
                                            lVar = lVar2;
                                            lVar2 = lVar3;
                                        }
                                        obj3 = biFunction.apply(obj, lVar2.f12408c);
                                        if (obj3 != null) {
                                            lVar2.f12408c = obj3;
                                        } else {
                                            l lVar4 = lVar2.f12409d;
                                            if (lVar != null) {
                                                lVar.f12409d = lVar4;
                                            } else {
                                                h(lVarArr, i9, lVar4);
                                            }
                                            i7 = -1;
                                        }
                                    } else if (k6 instanceof q) {
                                        q qVar = (q) k6;
                                        r rVar = qVar.f12424e;
                                        if (rVar != null && (b7 = rVar.b(i6, obj, null)) != null) {
                                            obj3 = biFunction.apply(obj, b7.f12408c);
                                            if (obj3 != null) {
                                                b7.f12408c = obj3;
                                            } else {
                                                if (qVar.f(b7)) {
                                                    h(lVarArr, i9, p(qVar.f12425f));
                                                }
                                                i7 = -1;
                                            }
                                        }
                                        i8 = 2;
                                    } else if (k6 instanceof m) {
                                        break;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (i8 != 0) {
                            break;
                        }
                    }
                }
            }
            lVarArr = e();
        }
        if (i7 != 0) {
            a(i7, i8);
        }
        return obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x010e, code lost:
    
        if (r4 == 0) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0110, code lost:
    
        a(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0114, code lost:
    
        return r5;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object compute(Object obj, BiFunction biFunction) {
        l lVar;
        Object apply;
        Object obj2;
        if (obj == null) {
            throw null;
        }
        if (biFunction == null) {
            throw null;
        }
        int i6 = i(obj.hashCode());
        l[] lVarArr = this.f12381a;
        int i7 = 0;
        Object obj3 = null;
        int i8 = 0;
        while (true) {
            if (lVarArr != null) {
                int length = lVarArr.length;
                if (length != 0) {
                    int i9 = (length - 1) & i6;
                    l k6 = k(lVarArr, i9);
                    if (k6 == null) {
                        m mVar = new m();
                        synchronized (mVar) {
                            try {
                                if (b(lVarArr, i9, mVar)) {
                                    try {
                                        obj3 = biFunction.apply(obj, null);
                                        if (obj3 != null) {
                                            lVar = new l(i6, obj, obj3);
                                            i8 = 1;
                                        } else {
                                            lVar = null;
                                        }
                                        h(lVarArr, i9, lVar);
                                        i7 = 1;
                                    } catch (Throwable th) {
                                        h(lVarArr, i9, null);
                                        throw th;
                                    }
                                }
                            } finally {
                            }
                        }
                        if (i7 != 0) {
                        }
                    } else {
                        int i10 = k6.f12406a;
                        if (i10 == -1) {
                            lVarArr = d(lVarArr, k6);
                        } else {
                            synchronized (k6) {
                                try {
                                    if (k(lVarArr, i9) == k6) {
                                        if (i10 >= 0) {
                                            l lVar2 = null;
                                            l lVar3 = k6;
                                            i7 = 1;
                                            while (true) {
                                                if (lVar3.f12406a == i6 && ((obj2 = lVar3.f12407b) == obj || (obj2 != null && obj.equals(obj2)))) {
                                                    break;
                                                }
                                                l lVar4 = lVar3.f12409d;
                                                if (lVar4 == null) {
                                                    apply = biFunction.apply(obj, null);
                                                    if (apply != null) {
                                                        if (lVar3.f12409d != null) {
                                                            throw new IllegalStateException("Recursive update");
                                                        }
                                                        lVar3.f12409d = new l(i6, obj, apply);
                                                        i8 = 1;
                                                    }
                                                } else {
                                                    i7++;
                                                    lVar2 = lVar3;
                                                    lVar3 = lVar4;
                                                }
                                            }
                                            Object apply2 = biFunction.apply(obj, lVar3.f12408c);
                                            if (apply2 != null) {
                                                lVar3.f12408c = apply2;
                                                obj3 = apply2;
                                            } else {
                                                l lVar5 = lVar3.f12409d;
                                                if (lVar2 != null) {
                                                    lVar2.f12409d = lVar5;
                                                } else {
                                                    h(lVarArr, i9, lVar5);
                                                }
                                                obj3 = apply2;
                                                i8 = -1;
                                            }
                                        } else if (k6 instanceof q) {
                                            q qVar = (q) k6;
                                            r rVar = qVar.f12424e;
                                            r b7 = rVar != null ? rVar.b(i6, obj, null) : null;
                                            apply = biFunction.apply(obj, b7 == null ? null : b7.f12408c);
                                            if (apply != null) {
                                                if (b7 != null) {
                                                    b7.f12408c = apply;
                                                } else {
                                                    qVar.e(i6, obj, apply);
                                                    i8 = 1;
                                                }
                                            } else if (b7 != null) {
                                                if (qVar.f(b7)) {
                                                    h(lVarArr, i9, p(qVar.f12425f));
                                                }
                                                i8 = -1;
                                            }
                                            i7 = 1;
                                            obj3 = apply;
                                        } else if (k6 instanceof m) {
                                            throw new IllegalStateException("Recursive update");
                                        }
                                    }
                                } finally {
                                }
                            }
                            if (i7 != 0) {
                                if (i7 >= 8) {
                                    n(lVarArr, i9);
                                }
                            }
                        }
                    }
                }
            }
            lVarArr = e();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x00dd, code lost:
    
        throw new java.lang.IllegalStateException("Recursive update");
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        int i6;
        Object obj3;
        Object obj4 = obj2;
        if (obj == null) {
            throw null;
        }
        if (obj4 == null) {
            throw null;
        }
        if (biFunction == null) {
            throw null;
        }
        int i7 = i(obj.hashCode());
        l[] lVarArr = this.f12381a;
        int i8 = 0;
        Object obj5 = null;
        int i9 = 0;
        while (true) {
            if (lVarArr != null) {
                int length = lVarArr.length;
                if (length != 0) {
                    int i10 = (length - 1) & i7;
                    l k6 = k(lVarArr, i10);
                    i6 = 1;
                    if (k6 == null) {
                        if (b(lVarArr, i10, new l(i7, obj, obj4))) {
                            break;
                        }
                    } else {
                        int i11 = k6.f12406a;
                        if (i11 == -1) {
                            lVarArr = d(lVarArr, k6);
                        } else {
                            synchronized (k6) {
                                try {
                                    if (k(lVarArr, i10) == k6) {
                                        if (i11 >= 0) {
                                            l lVar = null;
                                            l lVar2 = k6;
                                            i8 = 1;
                                            while (true) {
                                                if (lVar2.f12406a == i7 && ((obj3 = lVar2.f12407b) == obj || (obj3 != null && obj.equals(obj3)))) {
                                                    break;
                                                }
                                                l lVar3 = lVar2.f12409d;
                                                if (lVar3 == null) {
                                                    lVar2.f12409d = new l(i7, obj, obj4);
                                                    obj5 = obj4;
                                                    i9 = 1;
                                                    break;
                                                }
                                                i8++;
                                                lVar = lVar2;
                                                lVar2 = lVar3;
                                            }
                                            Object apply = biFunction.apply(lVar2.f12408c, obj4);
                                            if (apply != null) {
                                                lVar2.f12408c = apply;
                                                obj5 = apply;
                                            } else {
                                                l lVar4 = lVar2.f12409d;
                                                if (lVar != null) {
                                                    lVar.f12409d = lVar4;
                                                } else {
                                                    h(lVarArr, i10, lVar4);
                                                }
                                                obj5 = apply;
                                                i9 = -1;
                                            }
                                        } else if (k6 instanceof q) {
                                            q qVar = (q) k6;
                                            r rVar = qVar.f12424e;
                                            r b7 = rVar == null ? null : rVar.b(i7, obj, null);
                                            Object apply2 = b7 == null ? obj4 : biFunction.apply(b7.f12408c, obj4);
                                            if (apply2 != null) {
                                                if (b7 != null) {
                                                    b7.f12408c = apply2;
                                                } else {
                                                    qVar.e(i7, obj, apply2);
                                                    i9 = 1;
                                                }
                                            } else if (b7 != null) {
                                                if (qVar.f(b7)) {
                                                    h(lVarArr, i10, p(qVar.f12425f));
                                                }
                                                i9 = -1;
                                            }
                                            i8 = 2;
                                            obj5 = apply2;
                                        } else if (k6 instanceof m) {
                                            break;
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (i8 != 0) {
                                if (i8 >= 8) {
                                    n(lVarArr, i10);
                                }
                                i6 = i9;
                                obj4 = obj5;
                            }
                        }
                    }
                }
            }
            lVarArr = e();
        }
        if (i6 != 0) {
            a(i6, i8);
        }
        return obj4;
    }

    public final l[] e() {
        while (true) {
            l[] lVarArr = this.f12381a;
            if (lVarArr != null && lVarArr.length != 0) {
                return lVarArr;
            }
            int i6 = this.sizeCtl;
            if (i6 < 0) {
                Thread.yield();
            } else if (f12373h.c(this, f12374i, i6, -1)) {
                try {
                    l[] lVarArr2 = this.f12381a;
                    if (lVarArr2 != null) {
                        if (lVarArr2.length == 0) {
                        }
                        this.sizeCtl = i6;
                        return lVarArr2;
                    }
                    int i7 = i6 > 0 ? i6 : 16;
                    l[] lVarArr3 = new l[i7];
                    this.f12381a = lVarArr3;
                    i6 = i7 - (i7 >>> 2);
                    lVarArr2 = lVarArr3;
                    this.sizeCtl = i6;
                    return lVarArr2;
                } catch (Throwable th) {
                    this.sizeCtl = i6;
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0140, code lost:
    
        if (r1.f12383c != r6) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0142, code lost:
    
        r1.f12383c = (j$.util.concurrent.c[]) java.util.Arrays.copyOf(r6, r7 << 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r0.d(r1, r2, r4, r6) == false) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j6, int i6) {
        boolean z6;
        boolean z7;
        int length;
        boolean z8;
        int length2;
        int length3;
        c cVar;
        long j7;
        l[] lVarArr;
        int length4;
        l[] lVarArr2;
        ConcurrentHashMap<K, V> concurrentHashMap = this;
        c[] cVarArr = concurrentHashMap.f12383c;
        if (cVarArr == null) {
            j$.sun.misc.a aVar = f12373h;
            long j8 = f12376k;
            long j9 = concurrentHashMap.baseCount;
            j7 = j9 + j6;
        }
        if (cVarArr == null || (length3 = cVarArr.length - 1) < 0 || (cVar = cVarArr[length3 & ((ThreadLocalRandom) ThreadLocalRandom.f12389f.get()).f12392b]) == null) {
            z6 = true;
        } else {
            j$.sun.misc.a aVar2 = f12373h;
            long j10 = f12378m;
            long j11 = cVar.value;
            z6 = aVar2.d(cVar, j10, j11, j11 + j6);
            if (z6) {
                if (i6 <= 1) {
                    return;
                }
                j7 = concurrentHashMap.j();
                if (i6 < 0) {
                    return;
                }
                while (true) {
                    int i7 = concurrentHashMap.sizeCtl;
                    if (j7 < i7 || (lVarArr = concurrentHashMap.f12381a) == null || (length4 = lVarArr.length) >= 1073741824) {
                        return;
                    }
                    int numberOfLeadingZeros = Integer.numberOfLeadingZeros(length4) | 32768;
                    if (i7 < 0) {
                        if ((i7 >>> 16) != numberOfLeadingZeros || i7 == numberOfLeadingZeros + 1 || i7 == numberOfLeadingZeros + Settings.DEFAULT_INITIAL_WINDOW_SIZE || (lVarArr2 = concurrentHashMap.f12382b) == null || concurrentHashMap.transferIndex <= 0) {
                            return;
                        }
                        if (f12373h.c(concurrentHashMap, f12374i, i7, i7 + 1)) {
                            concurrentHashMap.m(lVarArr, lVarArr2);
                        }
                    } else if (f12373h.c(concurrentHashMap, f12374i, i7, (numberOfLeadingZeros << 16) + 2)) {
                        concurrentHashMap.m(lVarArr, null);
                    }
                    j7 = concurrentHashMap.j();
                }
            }
        }
        v vVar = ThreadLocalRandom.f12389f;
        int i8 = ((ThreadLocalRandom) vVar.get()).f12392b;
        if (i8 == 0) {
            ThreadLocalRandom.d();
            i8 = ((ThreadLocalRandom) vVar.get()).f12392b;
            z6 = true;
        }
        boolean z9 = z6;
        int i9 = i8;
        while (true) {
            boolean z10 = false;
            while (true) {
                c[] cVarArr2 = concurrentHashMap.f12383c;
                if (cVarArr2 != null && (length = cVarArr2.length) > 0) {
                    c cVar2 = cVarArr2[(length - 1) & i9];
                    if (cVar2 != null) {
                        if (z9) {
                            j$.sun.misc.a aVar3 = f12373h;
                            long j12 = f12378m;
                            long j13 = cVar2.value;
                            if (aVar3.d(cVar2, j12, j13, j13 + j6)) {
                                return;
                            }
                            if (concurrentHashMap.f12383c == cVarArr2 && length < f12372g) {
                                if (!z10) {
                                    z10 = true;
                                } else if (concurrentHashMap.cellsBusy == 0 && aVar3.c(concurrentHashMap, f12377l, 0, 1)) {
                                    try {
                                        break;
                                    } finally {
                                    }
                                }
                            }
                        } else {
                            z9 = true;
                        }
                        int i10 = (i9 << 13) ^ i9;
                        int i11 = i10 ^ (i10 >>> 17);
                        int i12 = i11 ^ (i11 << 5);
                        ((ThreadLocalRandom) ThreadLocalRandom.f12389f.get()).f12392b = i12;
                        i9 = i12;
                    } else if (concurrentHashMap.cellsBusy == 0) {
                        c cVar3 = new c(j6);
                        if (concurrentHashMap.cellsBusy == 0 && f12373h.c(concurrentHashMap, f12377l, 0, 1)) {
                            try {
                                c[] cVarArr3 = concurrentHashMap.f12383c;
                                if (cVarArr3 != null && (length2 = cVarArr3.length) > 0) {
                                    int i13 = (length2 - 1) & i9;
                                    if (cVarArr3[i13] == null) {
                                        cVarArr3[i13] = cVar3;
                                        z8 = true;
                                        if (!z8) {
                                            return;
                                        }
                                    }
                                }
                                z8 = false;
                                if (!z8) {
                                }
                            } finally {
                            }
                        }
                    }
                    z10 = false;
                    int i102 = (i9 << 13) ^ i9;
                    int i112 = i102 ^ (i102 >>> 17);
                    int i122 = i112 ^ (i112 << 5);
                    ((ThreadLocalRandom) ThreadLocalRandom.f12389f.get()).f12392b = i122;
                    i9 = i122;
                } else if (concurrentHashMap.cellsBusy == 0 && concurrentHashMap.f12383c == cVarArr2 && f12373h.c(concurrentHashMap, f12377l, 0, 1)) {
                    try {
                        if (concurrentHashMap.f12383c == cVarArr2) {
                            c[] cVarArr4 = new c[2];
                            cVarArr4[i9 & 1] = new c(j6);
                            concurrentHashMap.f12383c = cVarArr4;
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            return;
                        }
                    } finally {
                    }
                } else {
                    j$.sun.misc.a aVar4 = f12373h;
                    long j14 = f12376k;
                    long j15 = concurrentHashMap.baseCount;
                    if (aVar4.d(concurrentHashMap, j14, j15, j15 + j6)) {
                        return;
                    }
                }
                concurrentHashMap = this;
            }
        }
    }

    public final l[] d(l[] lVarArr, l lVar) {
        int i6;
        if (lVar instanceof g) {
            l[] lVarArr2 = ((g) lVar).f12399e;
            int numberOfLeadingZeros = Integer.numberOfLeadingZeros(lVarArr.length) | 32768;
            while (lVarArr2 == this.f12382b && this.f12381a == lVarArr && (i6 = this.sizeCtl) < 0 && (i6 >>> 16) == numberOfLeadingZeros && i6 != numberOfLeadingZeros + 1 && i6 != Settings.DEFAULT_INITIAL_WINDOW_SIZE + numberOfLeadingZeros && this.transferIndex > 0) {
                if (f12373h.c(this, f12374i, i6, i6 + 1)) {
                    m(lVarArr, lVarArr2);
                    break;
                }
            }
            return lVarArr2;
        }
        return this.f12381a;
    }

    public final void o(int i6) {
        int length;
        int l6 = i6 >= 536870912 ? 1073741824 : l(i6 + (i6 >>> 1) + 1);
        while (true) {
            int i7 = this.sizeCtl;
            if (i7 >= 0) {
                l[] lVarArr = this.f12381a;
                if (lVarArr != null && (length = lVarArr.length) != 0) {
                    if (l6 <= i7 || length >= 1073741824) {
                        break;
                    } else if (lVarArr == this.f12381a) {
                        if (f12373h.c(this, f12374i, i7, ((Integer.numberOfLeadingZeros(length) | 32768) << 16) + 2)) {
                            m(lVarArr, null);
                        }
                    }
                } else {
                    int i8 = i7 > l6 ? i7 : l6;
                    if (f12373h.c(this, f12374i, i7, -1)) {
                        try {
                            if (this.f12381a == lVarArr) {
                                this.f12381a = new l[i8];
                                i7 = i8 - (i8 >>> 2);
                            }
                        } finally {
                            this.sizeCtl = i7;
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r10v9, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r5v5, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r8v10, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r8v15, types: [j$.util.concurrent.l] */
    public final void m(l[] lVarArr, l[] lVarArr2) {
        l[] lVarArr3;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z6;
        char c7;
        int i10;
        int i11;
        l qVar;
        l qVar2;
        r rVar;
        int i12;
        ConcurrentHashMap<K, V> concurrentHashMap = this;
        int length = lVarArr.length;
        int i13 = f12372g;
        boolean z7 = true;
        int i14 = i13 > 1 ? (length >>> 3) / i13 : length;
        char c8 = 16;
        int i15 = i14 < 16 ? 16 : i14;
        if (lVarArr2 == null) {
            try {
                l[] lVarArr4 = new l[length << 1];
                concurrentHashMap.f12382b = lVarArr4;
                concurrentHashMap.transferIndex = length;
                lVarArr3 = lVarArr4;
            } catch (Throwable unused) {
                concurrentHashMap.sizeCtl = Integer.MAX_VALUE;
                return;
            }
        } else {
            lVarArr3 = lVarArr2;
        }
        int length2 = lVarArr3.length;
        g gVar = new g(lVarArr3);
        boolean z8 = true;
        int i16 = 0;
        int i17 = 0;
        boolean z9 = false;
        while (true) {
            if (z8) {
                int i18 = i16 - 1;
                if (i18 >= i17 || z9) {
                    i17 = i17;
                    i16 = i18;
                } else {
                    int i19 = concurrentHashMap.transferIndex;
                    if (i19 <= 0) {
                        i16 = -1;
                    } else {
                        j$.sun.misc.a aVar = f12373h;
                        int i20 = i17;
                        long j6 = f12375j;
                        if (i19 > i15) {
                            i7 = i20;
                            i8 = i19 - i15;
                            i6 = i18;
                        } else {
                            i6 = i18;
                            i7 = i20;
                            i8 = 0;
                        }
                        boolean c9 = aVar.c(concurrentHashMap, j6, i19, i8);
                        i17 = i8;
                        if (c9) {
                            i16 = i19 - 1;
                        } else {
                            i17 = i7;
                            i16 = i6;
                        }
                    }
                }
                z8 = false;
            } else {
                int i21 = i17;
                r rVar2 = null;
                if (i16 < 0 || i16 >= length || (i11 = i16 + length) >= length2) {
                    i9 = length;
                    z6 = z7;
                    c7 = c8;
                    i10 = i15;
                    if (z9) {
                        concurrentHashMap.f12382b = null;
                        concurrentHashMap.f12381a = lVarArr3;
                        concurrentHashMap.sizeCtl = (i9 << 1) - (i9 >>> 1);
                        return;
                    }
                    int i22 = i16;
                    j$.sun.misc.a aVar2 = f12373h;
                    long j7 = f12374i;
                    int i23 = concurrentHashMap.sizeCtl;
                    if (!aVar2.c(concurrentHashMap, j7, i23, i23 - 1)) {
                        i16 = i22;
                    } else {
                        if (i23 - 2 != ((Integer.numberOfLeadingZeros(i9) | 32768) << 16)) {
                            return;
                        }
                        z8 = z6;
                        z9 = z8;
                        i16 = i9;
                    }
                } else {
                    ?? k6 = k(lVarArr, i16);
                    if (k6 == 0) {
                        z8 = b(lVarArr, i16, gVar);
                        i9 = length;
                        z6 = z7;
                        c7 = c8;
                        i10 = i15;
                    } else {
                        z6 = z7;
                        int i24 = k6.f12406a;
                        if (i24 == -1) {
                            i9 = length;
                            c7 = c8;
                            i10 = i15;
                            z8 = z6;
                        } else {
                            synchronized (k6) {
                                try {
                                    if (k(lVarArr, i16) == k6) {
                                        if (i24 >= 0) {
                                            int i25 = i24 & length;
                                            r rVar3 = k6;
                                            for (r rVar4 = k6.f12409d; rVar4 != null; rVar4 = rVar4.f12409d) {
                                                char c10 = c8;
                                                int i26 = rVar4.f12406a & length;
                                                if (i26 != i25) {
                                                    rVar3 = rVar4;
                                                    i25 = i26;
                                                }
                                                c8 = c10;
                                            }
                                            c7 = c8;
                                            if (i25 == 0) {
                                                rVar = null;
                                                rVar2 = rVar3;
                                            } else {
                                                rVar = rVar3;
                                            }
                                            l lVar = k6;
                                            while (lVar != rVar3) {
                                                int i27 = lVar.f12406a;
                                                Object obj = lVar.f12407b;
                                                int i28 = length;
                                                Object obj2 = lVar.f12408c;
                                                if ((i27 & i28) == 0) {
                                                    i12 = i15;
                                                    rVar2 = new l(i27, obj, obj2, rVar2);
                                                } else {
                                                    i12 = i15;
                                                    rVar = new l(i27, obj, obj2, rVar);
                                                }
                                                lVar = lVar.f12409d;
                                                length = i28;
                                                i15 = i12;
                                            }
                                            i9 = length;
                                            i10 = i15;
                                            h(lVarArr3, i16, rVar2);
                                            h(lVarArr3, i11, rVar);
                                            h(lVarArr, i16, gVar);
                                        } else {
                                            i9 = length;
                                            c7 = c8;
                                            i10 = i15;
                                            if (k6 instanceof q) {
                                                q qVar3 = (q) k6;
                                                r rVar5 = null;
                                                r rVar6 = null;
                                                l lVar2 = qVar3.f12425f;
                                                int i29 = 0;
                                                int i30 = 0;
                                                r rVar7 = null;
                                                while (lVar2 != null) {
                                                    q qVar4 = qVar3;
                                                    int i31 = lVar2.f12406a;
                                                    r rVar8 = new r(i31, lVar2.f12407b, lVar2.f12408c, null, null);
                                                    if ((i31 & i9) == 0) {
                                                        rVar8.f12430h = rVar6;
                                                        if (rVar6 == null) {
                                                            rVar2 = rVar8;
                                                        } else {
                                                            rVar6.f12409d = rVar8;
                                                        }
                                                        i29++;
                                                        rVar6 = rVar8;
                                                    } else {
                                                        rVar8.f12430h = rVar5;
                                                        if (rVar5 == null) {
                                                            rVar7 = rVar8;
                                                        } else {
                                                            rVar5.f12409d = rVar8;
                                                        }
                                                        i30++;
                                                        rVar5 = rVar8;
                                                    }
                                                    lVar2 = lVar2.f12409d;
                                                    qVar3 = qVar4;
                                                }
                                                q qVar5 = qVar3;
                                                if (i29 <= 6) {
                                                    qVar = p(rVar2);
                                                } else {
                                                    qVar = i30 != 0 ? new q(rVar2) : qVar5;
                                                }
                                                if (i30 <= 6) {
                                                    qVar2 = p(rVar7);
                                                } else {
                                                    qVar2 = i29 != 0 ? new q(rVar7) : qVar5;
                                                }
                                                h(lVarArr3, i16, qVar);
                                                h(lVarArr3, i11, qVar2);
                                                h(lVarArr, i16, gVar);
                                            }
                                        }
                                        z8 = z6;
                                    } else {
                                        i9 = length;
                                        c7 = c8;
                                        i10 = i15;
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                }
                concurrentHashMap = this;
                i17 = i21;
                z7 = z6;
                c8 = c7;
                length = i9;
                i15 = i10;
            }
        }
    }

    public final long j() {
        c[] cVarArr = this.f12383c;
        long j6 = this.baseCount;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                if (cVar != null) {
                    j6 += cVar.value;
                }
            }
        }
        return j6;
    }

    public final void n(l[] lVarArr, int i6) {
        int length = lVarArr.length;
        if (length < 64) {
            o(length << 1);
            return;
        }
        l k6 = k(lVarArr, i6);
        if (k6 == null || k6.f12406a < 0) {
            return;
        }
        synchronized (k6) {
            try {
                if (k(lVarArr, i6) == k6) {
                    r rVar = null;
                    r rVar2 = null;
                    l lVar = k6;
                    while (lVar != null) {
                        r rVar3 = new r(lVar.f12406a, lVar.f12407b, lVar.f12408c, null, null);
                        rVar3.f12430h = rVar2;
                        if (rVar2 == null) {
                            rVar = rVar3;
                        } else {
                            rVar2.f12409d = rVar3;
                        }
                        lVar = lVar.f12409d;
                        rVar2 = rVar3;
                    }
                    h(lVarArr, i6, new q(rVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [j$.util.concurrent.l] */
    public static l p(r rVar) {
        l lVar = null;
        l lVar2 = null;
        for (r rVar2 = rVar; rVar2 != null; rVar2 = rVar2.f12409d) {
            l lVar3 = new l(rVar2.f12406a, rVar2.f12407b, rVar2.f12408c);
            if (lVar2 == null) {
                lVar = lVar3;
            } else {
                lVar2.f12409d = lVar3;
            }
            lVar2 = lVar3;
        }
        return lVar;
    }
}
