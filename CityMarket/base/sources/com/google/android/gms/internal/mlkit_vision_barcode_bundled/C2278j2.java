package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2278j2 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparable f19255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f19256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2308p2 f19257c;

    public C2278j2(C2308p2 c2308p2, Comparable comparable, Object obj) {
        this.f19257c = c2308p2;
        this.f19255a = comparable;
        this.f19256b = obj;
    }

    public final Comparable a() {
        return this.f19255a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f19255a.compareTo(((C2278j2) obj).f19255a);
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
        Comparable comparable = this.f19255a;
        if (comparable == null) {
            zEquals = key == null;
        } else {
            zEquals = comparable.equals(key);
        }
        if (zEquals) {
            Object obj2 = this.f19256b;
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
        return this.f19255a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f19256b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f19255a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f19256b;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        int i10 = C2308p2.f19284g;
        this.f19257c.j();
        Object obj2 = this.f19256b;
        this.f19256b = obj;
        return obj2;
    }

    public final String toString() {
        return Dc.a.l(String.valueOf(this.f19255a), ContainerUtils.KEY_VALUE_DELIMITER, String.valueOf(this.f19256b));
    }
}
