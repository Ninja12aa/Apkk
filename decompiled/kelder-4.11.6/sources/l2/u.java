package l2;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u extends AbstractC1521G {

    /* renamed from: a, reason: collision with root package name */
    public final long f10686a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10687b;

    /* renamed from: c, reason: collision with root package name */
    public final o f10688c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f10689d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10690e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f10691f;

    public u(long j, long j6, o oVar, Integer num, String str, ArrayList arrayList) {
        K k6 = K.f10609S;
        this.f10686a = j;
        this.f10687b = j6;
        this.f10688c = oVar;
        this.f10689d = num;
        this.f10690e = str;
        this.f10691f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1521G)) {
            return false;
        }
        u uVar = (u) ((AbstractC1521G) obj);
        if (this.f10686a != uVar.f10686a) {
            return false;
        }
        if (this.f10687b != uVar.f10687b) {
            return false;
        }
        if (!this.f10688c.equals(uVar.f10688c)) {
            return false;
        }
        Integer num = uVar.f10689d;
        Integer num2 = this.f10689d;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        String str = uVar.f10690e;
        String str2 = this.f10690e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!this.f10691f.equals(uVar.f10691f)) {
            return false;
        }
        Object obj2 = K.f10609S;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        long j = this.f10686a;
        long j6 = this.f10687b;
        int hashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j6 >>> 32) ^ j6))) * 1000003) ^ this.f10688c.hashCode()) * 1000003;
        Integer num = this.f10689d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f10690e;
        return ((((hashCode2 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ this.f10691f.hashCode()) * 1000003) ^ K.f10609S.hashCode();
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f10686a + ", requestUptimeMs=" + this.f10687b + ", clientInfo=" + this.f10688c + ", logSource=" + this.f10689d + ", logSourceName=" + this.f10690e + ", logEvents=" + this.f10691f + ", qosTier=" + K.f10609S + "}";
    }
}
