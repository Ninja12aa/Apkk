package D5;

import B.j;
import B2.v;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f1518a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1519b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1520c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1521d;

    /* renamed from: e, reason: collision with root package name */
    public final long f1522e;

    /* renamed from: f, reason: collision with root package name */
    public final long f1523f;

    /* renamed from: g, reason: collision with root package name */
    public final String f1524g;

    public b(String str, int i9, String str2, String str3, long j9, long j10, String str4) {
        this.f1518a = str;
        this.f1519b = i9;
        this.f1520c = str2;
        this.f1521d = str3;
        this.f1522e = j9;
        this.f1523f = j10;
        this.f1524g = str4;
    }

    public final a a() {
        a aVar = new a();
        aVar.f1511a = this.f1518a;
        aVar.f1512b = this.f1519b;
        aVar.f1513c = this.f1520c;
        aVar.f1514d = this.f1521d;
        aVar.f1515e = Long.valueOf(this.f1522e);
        aVar.f1516f = Long.valueOf(this.f1523f);
        aVar.f1517g = this.f1524g;
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        String str = this.f1518a;
        if (str == null) {
            if (bVar.f1518a != null) {
                return false;
            }
        } else if (!str.equals(bVar.f1518a)) {
            return false;
        }
        if (!j.a(this.f1519b, bVar.f1519b)) {
            return false;
        }
        String str2 = bVar.f1520c;
        String str3 = this.f1520c;
        if (str3 == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str3.equals(str2)) {
            return false;
        }
        String str4 = bVar.f1521d;
        String str5 = this.f1521d;
        if (str5 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str5.equals(str4)) {
            return false;
        }
        if (this.f1522e != bVar.f1522e || this.f1523f != bVar.f1523f) {
            return false;
        }
        String str6 = bVar.f1524g;
        String str7 = this.f1524g;
        return str7 == null ? str6 == null : str7.equals(str6);
    }

    public final int hashCode() {
        String str = this.f1518a;
        int hashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ j.d(this.f1519b)) * 1000003;
        String str2 = this.f1520c;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f1521d;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j9 = this.f1522e;
        int i9 = (hashCode3 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        long j10 = this.f1523f;
        int i10 = (i9 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        String str4 = this.f1524g;
        return (str4 != null ? str4.hashCode() : 0) ^ i10;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb.append(this.f1518a);
        sb.append(", registrationStatus=");
        int i9 = this.f1519b;
        sb.append(i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != 5 ? "null" : "REGISTER_ERROR" : "REGISTERED" : "UNREGISTERED" : "NOT_GENERATED" : "ATTEMPT_MIGRATION");
        sb.append(", authToken=");
        sb.append(this.f1520c);
        sb.append(", refreshToken=");
        sb.append(this.f1521d);
        sb.append(", expiresInSecs=");
        sb.append(this.f1522e);
        sb.append(", tokenCreationEpochInSecs=");
        sb.append(this.f1523f);
        sb.append(", fisError=");
        return v.n(sb, this.f1524g, "}");
    }
}
