package com.google.protobuf;

import java.util.Map;

/* loaded from: classes.dex */
public final class k0 implements Map.Entry, Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final Comparable f11370a;

    /* renamed from: b, reason: collision with root package name */
    public Object f11371b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g0 f11372c;

    public k0(g0 g0Var, Comparable comparable, Object obj) {
        this.f11372c = g0Var;
        this.f11370a = comparable;
        this.f11371b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f11370a.compareTo(((k0) obj).f11370a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f11370a;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.f11371b;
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
    public final Object getKey() {
        return this.f11370a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f11371b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f11370a;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f11371b;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f11372c.b();
        Object obj2 = this.f11371b;
        this.f11371b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f11370a + "=" + this.f11371b;
    }
}
