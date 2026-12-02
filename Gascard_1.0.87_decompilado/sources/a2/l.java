package a2;

import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l extends s {

    /* renamed from: a, reason: collision with root package name */
    public final long f5449a;

    /* renamed from: b, reason: collision with root package name */
    public final long f5450b;

    /* renamed from: c, reason: collision with root package name */
    public final C0669j f5451c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f5452d;

    /* renamed from: e, reason: collision with root package name */
    public final String f5453e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f5454f;

    /* renamed from: g, reason: collision with root package name */
    public final w f5455g;

    public l(long j, long j6, C0669j c0669j, Integer num, String str, ArrayList arrayList, w wVar) {
        this.f5449a = j;
        this.f5450b = j6;
        this.f5451c = c0669j;
        this.f5452d = num;
        this.f5453e = str;
        this.f5454f = arrayList;
        this.f5455g = wVar;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof s) {
                l lVar = (l) ((s) obj);
                w wVar = lVar.f5455g;
                ArrayList arrayList = lVar.f5454f;
                String str = lVar.f5453e;
                Integer num = lVar.f5452d;
                C0669j c0669j = lVar.f5451c;
                if (this.f5449a == lVar.f5449a && this.f5450b == lVar.f5450b && this.f5451c.equals(c0669j)) {
                    Integer num2 = this.f5452d;
                    if (num2 == null) {
                        if (num != null) {
                            return false;
                        }
                    } else if (!num2.equals(num)) {
                        return false;
                    }
                    String str2 = this.f5453e;
                    if (str2 == null) {
                        if (str != null) {
                            return false;
                        }
                    } else if (!str2.equals(str)) {
                        return false;
                    }
                    if (this.f5454f.equals(arrayList)) {
                        w wVar2 = this.f5455g;
                        if (wVar2 == null) {
                            if (wVar == null) {
                                return true;
                            }
                            return false;
                        }
                        if (wVar2.equals(wVar)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        long j = this.f5449a;
        long j6 = this.f5450b;
        int hashCode3 = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j6 >>> 32) ^ j6))) * 1000003) ^ this.f5451c.hashCode()) * 1000003;
        int i6 = 0;
        Integer num = this.f5452d;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i7 = (hashCode3 ^ hashCode) * 1000003;
        String str = this.f5453e;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int hashCode4 = (((i7 ^ hashCode2) * 1000003) ^ this.f5454f.hashCode()) * 1000003;
        w wVar = this.f5455g;
        if (wVar != null) {
            i6 = wVar.hashCode();
        }
        return hashCode4 ^ i6;
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f5449a + ", requestUptimeMs=" + this.f5450b + ", clientInfo=" + this.f5451c + ", logSource=" + this.f5452d + ", logSourceName=" + this.f5453e + ", logEvents=" + this.f5454f + ", qosTier=" + this.f5455g + "}";
    }
}
