package com.google.android.gms.internal.measurement;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class E2 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E1 f17372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f17373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H2 f17374c;

    public E2(H2 h10, E1 e10, Object obj) {
        Objects.requireNonNull(h10);
        this.f17374c = h10;
        this.f17372a = e10;
        this.f17373b = obj;
    }

    public final E1 a() {
        return this.f17372a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f17372a.compareTo(((E2) obj).f17372a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        E1 e10 = this.f17372a;
        if (e10 == null) {
            zEquals = key == null;
        } else {
            zEquals = e10.equals(key);
        }
        if (zEquals) {
            Object obj2 = this.f17373b;
            Object value = entry.getValue();
            if (obj2 == null) {
                zEquals2 = value == null;
            } else {
                zEquals2 = obj2.equals(value);
            }
            if (zEquals2) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f17372a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f17373b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        E1 e10 = this.f17372a;
        int iHashCode = e10 == null ? 0 : e10.hashCode();
        Object obj = this.f17373b;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f17374c.g();
        Object obj2 = this.f17373b;
        this.f17373b = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f17372a);
        String strValueOf2 = String.valueOf(this.f17373b);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append('=');
        sb2.append(strValueOf2);
        return sb2.toString();
    }
}
