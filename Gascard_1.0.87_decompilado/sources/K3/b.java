package K3;

import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f1669a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1670b;

    /* renamed from: c, reason: collision with root package name */
    public final f f1671c;

    public b(String str, long j, f fVar) {
        this.f1669a = str;
        this.f1670b = j;
        this.f1671c = fVar;
    }

    public static C1567k a() {
        C1567k c1567k = new C1567k(4);
        c1567k.f12439M = 0L;
        return c1567k;
    }

    public final boolean equals(Object obj) {
        f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            f fVar2 = bVar.f1671c;
            String str = bVar.f1669a;
            String str2 = this.f1669a;
            if (str2 != null ? str2.equals(str) : str == null) {
                if (this.f1670b == bVar.f1670b && ((fVar = this.f1671c) != null ? fVar.equals(fVar2) : fVar2 == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i6 = 0;
        String str = this.f1669a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        long j = this.f1670b;
        int i7 = (((hashCode ^ 1000003) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        f fVar = this.f1671c;
        if (fVar != null) {
            i6 = fVar.hashCode();
        }
        return i6 ^ i7;
    }

    public final String toString() {
        return "TokenResult{token=" + this.f1669a + ", tokenExpirationTimestamp=" + this.f1670b + ", responseCode=" + this.f1671c + "}";
    }
}
