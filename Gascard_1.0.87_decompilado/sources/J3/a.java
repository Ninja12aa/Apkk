package J3;

import B.AbstractC0025m0;
import n.H0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f1568h = 0;

    /* renamed from: a, reason: collision with root package name */
    public final String f1569a;

    /* renamed from: b, reason: collision with root package name */
    public final c f1570b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1571c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1572d;

    /* renamed from: e, reason: collision with root package name */
    public final long f1573e;

    /* renamed from: f, reason: collision with root package name */
    public final long f1574f;

    /* renamed from: g, reason: collision with root package name */
    public final String f1575g;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, n.H0] */
    static {
        ?? obj = new Object();
        obj.f11852Y = 0L;
        obj.o(c.ATTEMPT_MIGRATION);
        obj.f11851X = 0L;
        obj.c();
    }

    public a(String str, c cVar, String str2, String str3, long j, long j6, String str4) {
        this.f1569a = str;
        this.f1570b = cVar;
        this.f1571c = str2;
        this.f1572d = str3;
        this.f1573e = j;
        this.f1574f = j6;
        this.f1575g = str4;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, n.H0] */
    public final H0 a() {
        ?? obj = new Object();
        obj.f11847H = this.f1569a;
        obj.f11848L = this.f1570b;
        obj.f11849M = this.f1571c;
        obj.f11850Q = this.f1572d;
        obj.f11851X = Long.valueOf(this.f1573e);
        obj.f11852Y = Long.valueOf(this.f1574f);
        obj.f11853Z = this.f1575g;
        return obj;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            String str4 = aVar.f1575g;
            String str5 = aVar.f1572d;
            String str6 = aVar.f1571c;
            String str7 = aVar.f1569a;
            String str8 = this.f1569a;
            if (str8 != null ? str8.equals(str7) : str7 == null) {
                if (this.f1570b.equals(aVar.f1570b) && ((str = this.f1571c) != null ? str.equals(str6) : str6 == null) && ((str2 = this.f1572d) != null ? str2.equals(str5) : str5 == null) && this.f1573e == aVar.f1573e && this.f1574f == aVar.f1574f && ((str3 = this.f1575g) != null ? str3.equals(str4) : str4 == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i6 = 0;
        String str = this.f1569a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode4 = (((hashCode ^ 1000003) * 1000003) ^ this.f1570b.hashCode()) * 1000003;
        String str2 = this.f1571c;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i7 = (hashCode4 ^ hashCode2) * 1000003;
        String str3 = this.f1572d;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i8 = (i7 ^ hashCode3) * 1000003;
        long j = this.f1573e;
        int i9 = (i8 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j6 = this.f1574f;
        int i10 = (i9 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        String str4 = this.f1575g;
        if (str4 != null) {
            i6 = str4.hashCode();
        }
        return i6 ^ i10;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb.append(this.f1569a);
        sb.append(", registrationStatus=");
        sb.append(this.f1570b);
        sb.append(", authToken=");
        sb.append(this.f1571c);
        sb.append(", refreshToken=");
        sb.append(this.f1572d);
        sb.append(", expiresInSecs=");
        sb.append(this.f1573e);
        sb.append(", tokenCreationEpochInSecs=");
        sb.append(this.f1574f);
        sb.append(", fisError=");
        return AbstractC0025m0.o(sb, this.f1575g, "}");
    }
}
