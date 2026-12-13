package E5;

import B.j;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f2064a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2065b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2066c;

    /* renamed from: d, reason: collision with root package name */
    public final b f2067d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2068e;

    public a(String str, String str2, String str3, b bVar, int i9) {
        this.f2064a = str;
        this.f2065b = str2;
        this.f2066c = str3;
        this.f2067d = bVar;
        this.f2068e = i9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f2064a;
        if (str == null) {
            if (aVar.f2064a != null) {
                return false;
            }
        } else if (!str.equals(aVar.f2064a)) {
            return false;
        }
        String str2 = this.f2065b;
        if (str2 == null) {
            if (aVar.f2065b != null) {
                return false;
            }
        } else if (!str2.equals(aVar.f2065b)) {
            return false;
        }
        String str3 = this.f2066c;
        if (str3 == null) {
            if (aVar.f2066c != null) {
                return false;
            }
        } else if (!str3.equals(aVar.f2066c)) {
            return false;
        }
        b bVar = this.f2067d;
        if (bVar == null) {
            if (aVar.f2067d != null) {
                return false;
            }
        } else if (!bVar.equals(aVar.f2067d)) {
            return false;
        }
        int i9 = this.f2068e;
        return i9 == 0 ? aVar.f2068e == 0 : j.a(i9, aVar.f2068e);
    }

    public final int hashCode() {
        String str = this.f2064a;
        int hashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f2065b;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f2066c;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        b bVar = this.f2067d;
        int hashCode4 = (hashCode3 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        int i9 = this.f2068e;
        return (i9 != 0 ? j.d(i9) : 0) ^ hashCode4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallationResponse{uri=");
        sb.append(this.f2064a);
        sb.append(", fid=");
        sb.append(this.f2065b);
        sb.append(", refreshToken=");
        sb.append(this.f2066c);
        sb.append(", authToken=");
        sb.append(this.f2067d);
        sb.append(", responseCode=");
        int i9 = this.f2068e;
        sb.append(i9 != 1 ? i9 != 2 ? "null" : "BAD_CONFIG" : "OK");
        sb.append("}");
        return sb.toString();
    }
}
