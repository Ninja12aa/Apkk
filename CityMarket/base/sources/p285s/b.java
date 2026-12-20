package p285s;

import androidx.annotation.NonNull;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: SafeIterableMap.java */
/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c<K, V> f35721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c<K, V> f35722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakHashMap<f<K, V>, Boolean> f35723c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35724d = 0;

    /* JADX INFO: compiled from: SafeIterableMap.java */
    public static class a<K, V> extends e<K, V> {
        public a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // s.b.e
        public final c<K, V> b(c<K, V> cVar) {
            return cVar.f35728d;
        }

        @Override // s.b.e
        public final c<K, V> d(c<K, V> cVar) {
            return cVar.f35727c;
        }
    }

    /* JADX INFO: renamed from: s.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SafeIterableMap.java */
    public static class C0455b<K, V> extends e<K, V> {
        public C0455b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // s.b.e
        public final c<K, V> b(c<K, V> cVar) {
            return cVar.f35727c;
        }

        @Override // s.b.e
        public final c<K, V> d(c<K, V> cVar) {
            return cVar.f35728d;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    public static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final K f35725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final V f35726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c<K, V> f35727c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c<K, V> f35728d;

        public c(@NonNull K k10, @NonNull V v10) {
            this.f35725a = k10;
            this.f35726b = v10;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f35725a.equals(cVar.f35725a) && this.f35726b.equals(cVar.f35726b);
        }

        @Override // java.util.Map.Entry
        @NonNull
        public final K getKey() {
            return this.f35725a;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public final V getValue() {
            return this.f35726b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.f35725a.hashCode() ^ this.f35726b.hashCode();
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v10) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public final String toString() {
            return this.f35725a + ContainerUtils.KEY_VALUE_DELIMITER + this.f35726b;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c<K, V> f35729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f35730b = true;

        public d() {
        }

        @Override // s.b.f
        public final void a(@NonNull c<K, V> cVar) {
            c<K, V> cVar2 = this.f35729a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f35728d;
                this.f35729a = cVar3;
                this.f35730b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f35730b) {
                return b.this.f35721a != null;
            }
            c<K, V> cVar = this.f35729a;
            return (cVar == null || cVar.f35727c == null) ? false : true;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.f35730b) {
                this.f35730b = false;
                this.f35729a = b.this.f35721a;
            } else {
                c<K, V> cVar = this.f35729a;
                this.f35729a = cVar != null ? cVar.f35727c : null;
            }
            return this.f35729a;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    public static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c<K, V> f35732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c<K, V> f35733b;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f35732a = cVar2;
            this.f35733b = cVar;
        }

        @Override // s.b.f
        public final void a(@NonNull c<K, V> cVar) {
            c<K, V> cVarD = null;
            if (this.f35732a == cVar && cVar == this.f35733b) {
                this.f35733b = null;
                this.f35732a = null;
            }
            c<K, V> cVar2 = this.f35732a;
            if (cVar2 == cVar) {
                this.f35732a = b(cVar2);
            }
            c<K, V> cVar3 = this.f35733b;
            if (cVar3 == cVar) {
                c<K, V> cVar4 = this.f35732a;
                if (cVar3 != cVar4 && cVar4 != null) {
                    cVarD = d(cVar3);
                }
                this.f35733b = cVarD;
            }
        }

        public abstract c<K, V> b(c<K, V> cVar);

        public abstract c<K, V> d(c<K, V> cVar);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f35733b != null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            c<K, V> cVar = this.f35733b;
            c<K, V> cVar2 = this.f35732a;
            this.f35733b = (cVar == cVar2 || cVar2 == null) ? null : d(cVar);
            return cVar;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    public static abstract class f<K, V> {
        public abstract void a(@NonNull c<K, V> cVar);
    }

    public c<K, V> b(K k10) {
        c<K, V> cVar = this.f35721a;
        while (cVar != null && !cVar.f35725a.equals(k10)) {
            cVar = cVar.f35727c;
        }
        return cVar;
    }

    public V c(@NonNull K k10) {
        c<K, V> cVarB = b(k10);
        if (cVarB == null) {
            return null;
        }
        this.f35724d--;
        WeakHashMap<f<K, V>, Boolean> weakHashMap = this.f35723c;
        if (!weakHashMap.isEmpty()) {
            Iterator<f<K, V>> it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarB);
            }
        }
        c<K, V> cVar = cVarB.f35728d;
        if (cVar != null) {
            cVar.f35727c = cVarB.f35727c;
        } else {
            this.f35721a = cVarB.f35727c;
        }
        c<K, V> cVar2 = cVarB.f35727c;
        if (cVar2 != null) {
            cVar2.f35728d = cVar;
        } else {
            this.f35722b = cVar;
        }
        cVarB.f35727c = null;
        cVarB.f35728d = null;
        return cVarB.f35726b;
    }

    public final boolean equals(Object obj) {
        e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f35724d != bVar.f35724d) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (true) {
            eVar = (e) it;
            if (!eVar.hasNext()) {
                break;
            }
            e eVar2 = (e) it2;
            if (!eVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            Object next = eVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (eVar.hasNext() || ((e) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    @NonNull
    public final Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f35721a, this.f35722b);
        this.f35723c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                sb2.append("]");
                return sb2.toString();
            }
            sb2.append(((Map.Entry) eVar.next()).toString());
            if (eVar.hasNext()) {
                sb2.append(", ");
            }
        }
    }
}
