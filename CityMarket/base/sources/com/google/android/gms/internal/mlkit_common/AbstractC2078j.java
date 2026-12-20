package com.google.android.gms.internal.mlkit_common;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2078j implements Map, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient AbstractC2087k f18832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient AbstractC2087k f18833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient AbstractC2009c f18834c;

    public abstract C2141q a();

    public abstract C2123o b();

    public abstract C2132p c();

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
        AbstractC2009c abstractC2009cA = this.f18834c;
        if (abstractC2009cA == null) {
            abstractC2009cA = a();
            this.f18834c = abstractC2009cA;
        }
        return abstractC2009cA.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        AbstractC2087k abstractC2087k = this.f18832a;
        if (abstractC2087k != null) {
            return abstractC2087k;
        }
        C2123o c2123oB = b();
        this.f18832a = c2123oB;
        return c2123oB;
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
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        AbstractC2087k abstractC2087kB = this.f18832a;
        if (abstractC2087kB == null) {
            abstractC2087kB = b();
            this.f18832a = abstractC2087kB;
        }
        Iterator it = abstractC2087kB.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        AbstractC2087k abstractC2087k = this.f18833b;
        if (abstractC2087k != null) {
            return abstractC2087k;
        }
        C2132p c2132pC = c();
        this.f18833b = c2132pC;
        return c2132pC;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        if (size < 0) {
            throw new IllegalArgumentException(Dc.a.k(size, "size cannot be negative but was: "));
        }
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : entrySet()) {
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
        AbstractC2009c abstractC2009c = this.f18834c;
        if (abstractC2009c != null) {
            return abstractC2009c;
        }
        C2141q c2141qA = a();
        this.f18834c = c2141qA;
        return c2141qA;
    }
}
