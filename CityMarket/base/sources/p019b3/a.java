package p019b3;

import java.util.HashMap;
import java.util.Map;
import p051d3.b;

/* JADX INFO: compiled from: ShardModel.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, Object> f16221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f16222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f16223e;

    /* JADX INFO: renamed from: b3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ShardModel.java */
    public static class C0208a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f16224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f16225b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashMap f16226c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f16227d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f16228e;

        public C0208a(Q2.a aVar, R2.a aVar2) {
            b.b(aVar, "TimestampProvider must not be null!");
            b.b(aVar2, "UuidProvider must not be null!");
            this.f16227d = System.currentTimeMillis();
            this.f16228e = Long.MAX_VALUE;
            this.f16224a = R2.a.a();
            this.f16226c = new HashMap();
        }

        public final a a() {
            return new a(this.f16224a, this.f16225b, this.f16226c, this.f16227d, this.f16228e);
        }

        public final void b(Object obj, String str) {
            this.f16226c.put(str, obj);
        }
    }

    public a(String str, String str2, Map<String, Object> map, long j10, long j11) {
        b.b(str2, "Type must not be null!");
        b.b(map, "Data must not be null!");
        b.b(str, "ID must not be null!");
        this.f16219a = str;
        this.f16220b = str2;
        this.f16221c = map;
        this.f16222d = j10;
        this.f16223e = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f16222d != aVar.f16222d || this.f16223e != aVar.f16223e) {
            return false;
        }
        String str = aVar.f16219a;
        String str2 = this.f16219a;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        String str3 = aVar.f16220b;
        String str4 = this.f16220b;
        if (str4 == null ? str3 != null : !str4.equals(str3)) {
            return false;
        }
        Map<String, Object> map = aVar.f16221c;
        Map<String, Object> map2 = this.f16221c;
        if (map2 != null) {
            return map2.equals(map);
        }
        return map == null;
    }

    public final int hashCode() {
        String str = this.f16219a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f16220b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Map<String, Object> map = this.f16221c;
        int iHashCode3 = map != null ? map.hashCode() : 0;
        long j10 = this.f16222d;
        int i10 = (((iHashCode2 + iHashCode3) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f16223e;
        return i10 + ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        return "ShardModel{id='" + this.f16219a + "', type='" + this.f16220b + "', data=" + this.f16221c + ", timestamp=" + this.f16222d + ", ttl=" + this.f16223e + '}';
    }
}
