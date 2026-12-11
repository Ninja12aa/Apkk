package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Map;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.b6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1033b6 implements Map.Entry, Comparable {

    /* renamed from: S, reason: collision with root package name */
    public final Comparable f7838S;

    /* renamed from: T, reason: collision with root package name */
    public Object f7839T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1025a6 f7840U;

    public C1033b6(C1025a6 c1025a6, Comparable comparable, Object obj) {
        this.f7840U = c1025a6;
        this.f7838S = comparable;
        this.f7839T = obj;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f7838S.compareTo(((C1033b6) obj).f7838S);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f7838S;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.f7839T;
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
        return this.f7838S;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f7839T;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f7838S;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f7839T;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f7840U.g();
        Object obj2 = this.f7839T;
        this.f7839T = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.f7838S) + "=" + String.valueOf(this.f7839T);
    }
}
