package com.google.android.gms.internal.measurement;

import com.google.common.collect.AbstractC2397v;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1566b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AbstractC2397v f17887d = AbstractC2397v.p(3, "_syn", "_err", "_el");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f17888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f17890c;

    public C1566b(String str, long j10, Map map) {
        this.f17888a = str;
        this.f17889b = j10;
        HashMap map2 = new HashMap();
        this.f17890c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    public static Object b(Object obj, Object obj2, String str) {
        if (f17887d.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith(BundleUtil.UNDERLINE_TAG)) {
            if (!(obj instanceof String) && obj != null) {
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

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C1566b clone() {
        return new C1566b(this.f17888a, this.f17889b, new HashMap(this.f17890c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1566b)) {
            return false;
        }
        C1566b c1566b = (C1566b) obj;
        if (this.f17889b == c1566b.f17889b && this.f17888a.equals(c1566b.f17888a)) {
            return this.f17890c.equals(c1566b.f17890c);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f17888a.hashCode() * 31;
        HashMap map = this.f17890c;
        long j10 = this.f17889b;
        return map.hashCode() + ((iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31);
    }

    public final String toString() {
        String str = this.f17888a;
        String string = this.f17890c.toString();
        int length = String.valueOf(str).length();
        long j10 = this.f17889b;
        StringBuilder sb2 = new StringBuilder(length + 25 + String.valueOf(j10).length() + 9 + string.length() + 1);
        sb2.append("Event{name='");
        sb2.append(str);
        sb2.append("', timestamp=");
        sb2.append(j10);
        sb2.append(", params=");
        sb2.append(string);
        sb2.append('}');
        return sb2.toString();
    }
}
