package com.google.common.collect;

import androidx.datastore.preferences.protobuf.C1443e;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableMap.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2396u<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient AbstractC2397v<Map.Entry<K, V>> f20882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient AbstractC2397v<K> f20883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient AbstractC2394s<V> f20884c;

    /* JADX INFO: renamed from: com.google.common.collect.u$a */
    /* JADX INFO: compiled from: ImmutableMap.java */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object[] f20885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C0236a f20887c;

        /* JADX INFO: renamed from: com.google.common.collect.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImmutableMap.java */
        public static final class C0236a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Object f20888a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Object f20889b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Object f20890c;

            public C0236a(Object obj, Object obj2, Object obj3) {
                this.f20888a = obj;
                this.f20889b = obj2;
                this.f20890c = obj3;
            }

            public final IllegalArgumentException a() {
                Object obj = this.f20888a;
                String strValueOf = String.valueOf(obj);
                String strValueOf2 = String.valueOf(this.f20889b);
                String strValueOf3 = String.valueOf(obj);
                String strValueOf4 = String.valueOf(this.f20890c);
                StringBuilder sb2 = new StringBuilder(strValueOf4.length() + strValueOf3.length() + strValueOf2.length() + strValueOf.length() + 39);
                sb2.append("Multiple entries with same key: ");
                sb2.append(strValueOf);
                sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb2.append(strValueOf2);
                return new IllegalArgumentException(C1443e.o(sb2, " and ", strValueOf3, ContainerUtils.KEY_VALUE_DELIMITER, strValueOf4));
            }
        }

        public a() {
            this(4);
        }

        public a(int i10) {
            this.f20885a = new Object[i10 * 2];
            this.f20886b = 0;
        }

        public final W a(boolean z10) {
            C0236a c0236a;
            C0236a c0236a2;
            if (z10 && (c0236a2 = this.f20887c) != null) {
                throw c0236a2.a();
            }
            W wD = W.d(this.f20886b, this.f20885a, this);
            if (!z10 || (c0236a = this.f20887c) == null) {
                return wD;
            }
            throw c0236a.a();
        }

        public final void b(Object obj, Object obj2) {
            int i10 = (this.f20886b + 1) * 2;
            Object[] objArr = this.f20885a;
            if (i10 > objArr.length) {
                this.f20885a = Arrays.copyOf(objArr, AbstractC2394s.b.a(objArr.length, i10));
            }
            C2385i.a(obj, obj2);
            Object[] objArr2 = this.f20885a;
            int i11 = this.f20886b;
            int i12 = i11 * 2;
            objArr2[i12] = obj;
            objArr2[i12 + 1] = obj2;
            this.f20886b = i11 + 1;
        }

        public final void c(Set set) {
            if (set != null) {
                int size = (set.size() + this.f20886b) * 2;
                Object[] objArr = this.f20885a;
                if (size > objArr.length) {
                    this.f20885a = Arrays.copyOf(objArr, AbstractC2394s.b.a(objArr.length, size));
                }
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                b(entry.getKey(), entry.getValue());
            }
        }
    }

    public abstract W.a a();

    public abstract W.b b();

    public abstract W.c c();

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        AbstractC2394s abstractC2394sC = this.f20884c;
        if (abstractC2394sC == null) {
            abstractC2394sC = c();
            this.f20884c = abstractC2394sC;
        }
        return abstractC2394sC.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        AbstractC2397v<Map.Entry<K, V>> abstractC2397v = this.f20882a;
        if (abstractC2397v != null) {
            return abstractC2397v;
        }
        W.a aVarA = a();
        this.f20882a = aVarA;
        return aVarA;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v10) {
        V v11 = get(obj);
        return v11 != null ? v11 : v10;
    }

    @Override // java.util.Map
    public final int hashCode() {
        W.a aVarA = this.f20882a;
        if (aVarA == null) {
            aVarA = a();
            this.f20882a = aVarA;
        }
        Iterator<Map.Entry<K, V>> it = aVarA.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            i10 = ~(~(i10 + (next != null ? next.hashCode() : 0)));
        }
        return i10;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        AbstractC2397v<K> abstractC2397v = this.f20883b;
        if (abstractC2397v != null) {
            return abstractC2397v;
        }
        W.b bVarB = b();
        this.f20883b = bVarB;
        return bVarB;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k10, V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        C2385i.b(size, "size");
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry<K, V> entry : entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        AbstractC2394s<V> abstractC2394s = this.f20884c;
        if (abstractC2394s != null) {
            return abstractC2394s;
        }
        W.c cVarC = c();
        this.f20884c = cVarC;
        return cVarC;
    }
}
