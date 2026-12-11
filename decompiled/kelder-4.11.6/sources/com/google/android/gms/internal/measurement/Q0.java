package com.google.android.gms.internal.measurement;

import java.util.Map;
import java.util.Objects;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class Q0 implements Map.Entry, Comparable {

    /* renamed from: S, reason: collision with root package name */
    public final Comparable f7085S;

    /* renamed from: T, reason: collision with root package name */
    public Object f7086T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ P0 f7087U;

    public Q0(P0 p0, Comparable comparable, Object obj) {
        Objects.requireNonNull(p0);
        this.f7087U = p0;
        this.f7085S = comparable;
        this.f7086T = obj;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f7085S.compareTo(((Q0) obj).f7085S);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f7085S;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.f7086T;
                    Object value = entry.getValue();
                    if (obj2 == null ? value == null : obj2.equals(value)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f7085S;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f7086T;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f7085S;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f7086T;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f7087U.f();
        Object obj2 = this.f7086T;
        this.f7086T = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f7085S);
        String valueOf2 = String.valueOf(this.f7086T);
        return AbstractC1781v.f(new StringBuilder(valueOf.length() + 1 + valueOf2.length()), valueOf, "=", valueOf2);
    }
}
