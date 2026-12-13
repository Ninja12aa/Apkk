package X2;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l extends s {

    /* renamed from: a, reason: collision with root package name */
    public final long f7395a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7396b;

    /* renamed from: c, reason: collision with root package name */
    public final j f7397c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f7398d;

    /* renamed from: e, reason: collision with root package name */
    public final String f7399e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f7400f;

    public l(long j9, long j10, j jVar, Integer num, String str, ArrayList arrayList) {
        w wVar = w.f7410a;
        this.f7395a = j9;
        this.f7396b = j10;
        this.f7397c = jVar;
        this.f7398d = num;
        this.f7399e = str;
        this.f7400f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        l lVar = (l) ((s) obj);
        if (this.f7395a != lVar.f7395a) {
            return false;
        }
        if (this.f7396b != lVar.f7396b) {
            return false;
        }
        if (!this.f7397c.equals(lVar.f7397c)) {
            return false;
        }
        Integer num = lVar.f7398d;
        Integer num2 = this.f7398d;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        String str = lVar.f7399e;
        String str2 = this.f7399e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!this.f7400f.equals(lVar.f7400f)) {
            return false;
        }
        Object obj2 = w.f7410a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        long j9 = this.f7395a;
        long j10 = this.f7396b;
        int hashCode = (((((((int) (j9 ^ (j9 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003) ^ this.f7397c.hashCode()) * 1000003;
        Integer num = this.f7398d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f7399e;
        return ((((hashCode2 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ this.f7400f.hashCode()) * 1000003) ^ w.f7410a.hashCode();
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f7395a + ", requestUptimeMs=" + this.f7396b + ", clientInfo=" + this.f7397c + ", logSource=" + this.f7398d + ", logSourceName=" + this.f7399e + ", logEvents=" + this.f7400f + ", qosTier=" + w.f7410a + "}";
    }
}
