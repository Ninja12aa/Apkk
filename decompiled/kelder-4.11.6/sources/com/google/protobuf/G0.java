package com.google.protobuf;

import java.util.Map;

/* loaded from: classes.dex */
public final class G0 implements Map.Entry, Comparable {

    /* renamed from: S, reason: collision with root package name */
    public final Comparable f8265S;

    /* renamed from: T, reason: collision with root package name */
    public Object f8266T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C0 f8267U;

    public G0(C0 c02, Comparable comparable, Object obj) {
        this.f8267U = c02;
        this.f8265S = comparable;
        this.f8266T = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f8265S.compareTo(((G0) obj).f8265S);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f8265S;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.f8266T;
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
        return this.f8265S;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f8266T;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f8265S;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f8266T;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f8267U.b();
        Object obj2 = this.f8266T;
        this.f8266T = obj;
        return obj2;
    }

    public final String toString() {
        return this.f8265S + "=" + this.f8266T;
    }
}
