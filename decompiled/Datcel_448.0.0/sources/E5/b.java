package E5;

import B.j;
import D0.k;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f2069a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2070b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2071c;

    public b(String str, long j9, int i9) {
        this.f2069a = str;
        this.f2070b = j9;
        this.f2071c = i9;
    }

    public static k a() {
        k kVar = new k();
        kVar.f1285b = 0L;
        return kVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        String str = this.f2069a;
        if (str == null) {
            if (bVar.f2069a != null) {
                return false;
            }
        } else if (!str.equals(bVar.f2069a)) {
            return false;
        }
        if (this.f2070b != bVar.f2070b) {
            return false;
        }
        int i9 = bVar.f2071c;
        int i10 = this.f2071c;
        return i10 == 0 ? i9 == 0 : j.a(i10, i9);
    }

    public final int hashCode() {
        String str = this.f2069a;
        int hashCode = str == null ? 0 : str.hashCode();
        long j9 = this.f2070b;
        int i9 = (((hashCode ^ 1000003) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        int i10 = this.f2071c;
        return (i10 != 0 ? j.d(i10) : 0) ^ i9;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TokenResult{token=");
        sb.append(this.f2069a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.f2070b);
        sb.append(", responseCode=");
        int i9 = this.f2071c;
        sb.append(i9 != 1 ? i9 != 2 ? i9 != 3 ? "null" : "AUTH_ERROR" : "BAD_CONFIG" : "OK");
        sb.append("}");
        return sb.toString();
    }
}
