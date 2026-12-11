package com.google.android.gms.internal.measurement;

import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.measurement.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0782b {

    /* renamed from: d, reason: collision with root package name */
    public static final n3.m f7244d = n3.m.p(3, "_syn", "_err", "_el");

    /* renamed from: a, reason: collision with root package name */
    public String f7245a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7246b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f7247c;

    public C0782b(String str, long j, HashMap hashMap) {
        this.f7245a = str;
        this.f7246b = j;
        HashMap hashMap2 = new HashMap();
        this.f7247c = hashMap2;
        if (hashMap != null) {
            hashMap2.putAll(hashMap);
        }
    }

    public static Object b(Object obj, String str, Object obj2) {
        if (f7244d.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (obj instanceof String) {
                return obj2;
            }
            if (obj != null) {
                return obj;
            }
        } else if (!(obj instanceof Double)) {
            if (obj instanceof Long) {
                return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
            }
            if (obj instanceof String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0782b clone() {
        return new C0782b(this.f7245a, this.f7246b, new HashMap(this.f7247c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0782b)) {
            return false;
        }
        C0782b c0782b = (C0782b) obj;
        if (this.f7246b == c0782b.f7246b && this.f7245a.equals(c0782b.f7245a)) {
            return this.f7247c.equals(c0782b.f7247c);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f7245a.hashCode() * 31;
        HashMap hashMap = this.f7247c;
        long j = this.f7246b;
        return hashMap.hashCode() + ((hashCode + ((int) (j ^ (j >>> 32)))) * 31);
    }

    public final String toString() {
        String str = this.f7245a;
        String obj = this.f7247c.toString();
        int length = String.valueOf(str).length();
        long j = this.f7246b;
        StringBuilder sb = new StringBuilder(length + 25 + String.valueOf(j).length() + 9 + obj.length() + 1);
        sb.append("Event{name='");
        sb.append(str);
        sb.append("', timestamp=");
        sb.append(j);
        sb.append(", params=");
        sb.append(obj);
        sb.append("}");
        return sb.toString();
    }
}
