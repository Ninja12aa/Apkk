package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import B.AbstractC0025m0;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M0 implements Map.Entry, Comparable {

    /* renamed from: H, reason: collision with root package name */
    public final Comparable f6752H;

    /* renamed from: L, reason: collision with root package name */
    public Object f6753L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ L0 f6754M;

    public M0(L0 l02, Comparable comparable, Object obj) {
        this.f6754M = l02;
        this.f6752H = comparable;
        this.f6753L = obj;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f6752H.compareTo(((M0) obj).f6752H);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean equals;
        boolean equals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f6752H;
                if (comparable == null) {
                    if (key != null) {
                        equals = false;
                    } else {
                        equals = true;
                    }
                } else {
                    equals = comparable.equals(key);
                }
                if (equals) {
                    Object obj2 = this.f6753L;
                    Object value = entry.getValue();
                    if (obj2 == null) {
                        if (value != null) {
                            equals2 = false;
                        } else {
                            equals2 = true;
                        }
                    } else {
                        equals2 = obj2.equals(value);
                    }
                    if (equals2) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f6752H;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f6753L;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int hashCode;
        int i6 = 0;
        Comparable comparable = this.f6752H;
        if (comparable == null) {
            hashCode = 0;
        } else {
            hashCode = comparable.hashCode();
        }
        Object obj = this.f6753L;
        if (obj != null) {
            i6 = obj.hashCode();
        }
        return i6 ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f6754M.g();
        Object obj2 = this.f6753L;
        this.f6753L = obj;
        return obj2;
    }

    public final String toString() {
        return AbstractC0025m0.m(String.valueOf(this.f6752H), "=", String.valueOf(this.f6753L));
    }
}
