package l2;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class t extends AbstractC1520F {

    /* renamed from: a, reason: collision with root package name */
    public final long f10677a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f10678b;

    /* renamed from: c, reason: collision with root package name */
    public final p f10679c;

    /* renamed from: d, reason: collision with root package name */
    public final long f10680d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f10681e;

    /* renamed from: f, reason: collision with root package name */
    public final String f10682f;

    /* renamed from: g, reason: collision with root package name */
    public final long f10683g;

    /* renamed from: h, reason: collision with root package name */
    public final w f10684h;

    /* renamed from: i, reason: collision with root package name */
    public final q f10685i;

    public t(long j, Integer num, p pVar, long j6, byte[] bArr, String str, long j7, w wVar, q qVar) {
        this.f10677a = j;
        this.f10678b = num;
        this.f10679c = pVar;
        this.f10680d = j6;
        this.f10681e = bArr;
        this.f10682f = str;
        this.f10683g = j7;
        this.f10684h = wVar;
        this.f10685i = qVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1520F)) {
            return false;
        }
        AbstractC1520F abstractC1520F = (AbstractC1520F) obj;
        t tVar = (t) abstractC1520F;
        if (this.f10677a != tVar.f10677a) {
            return false;
        }
        Integer num = this.f10678b;
        if (num == null) {
            if (tVar.f10678b != null) {
                return false;
            }
        } else if (!num.equals(tVar.f10678b)) {
            return false;
        }
        p pVar = this.f10679c;
        if (pVar == null) {
            if (tVar.f10679c != null) {
                return false;
            }
        } else if (!pVar.equals(tVar.f10679c)) {
            return false;
        }
        if (this.f10680d != tVar.f10680d) {
            return false;
        }
        if (!Arrays.equals(this.f10681e, abstractC1520F instanceof t ? ((t) abstractC1520F).f10681e : tVar.f10681e)) {
            return false;
        }
        String str = tVar.f10682f;
        String str2 = this.f10682f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.f10683g != tVar.f10683g) {
            return false;
        }
        w wVar = tVar.f10684h;
        w wVar2 = this.f10684h;
        if (wVar2 == null) {
            if (wVar != null) {
                return false;
            }
        } else if (!wVar2.equals(wVar)) {
            return false;
        }
        q qVar = tVar.f10685i;
        q qVar2 = this.f10685i;
        return qVar2 == null ? qVar == null : qVar2.equals(qVar);
    }

    public final int hashCode() {
        long j = this.f10677a;
        int i5 = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f10678b;
        int hashCode = (i5 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        p pVar = this.f10679c;
        int hashCode2 = (hashCode ^ (pVar == null ? 0 : pVar.hashCode())) * 1000003;
        long j6 = this.f10680d;
        int hashCode3 = (((hashCode2 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f10681e)) * 1000003;
        String str = this.f10682f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j7 = this.f10683g;
        int i6 = (hashCode4 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003;
        w wVar = this.f10684h;
        int hashCode5 = (i6 ^ (wVar == null ? 0 : wVar.hashCode())) * 1000003;
        q qVar = this.f10685i;
        return hashCode5 ^ (qVar != null ? qVar.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f10677a + ", eventCode=" + this.f10678b + ", complianceData=" + this.f10679c + ", eventUptimeMs=" + this.f10680d + ", sourceExtension=" + Arrays.toString(this.f10681e) + ", sourceExtensionJsonProto3=" + this.f10682f + ", timezoneOffsetSeconds=" + this.f10683g + ", networkConnectionInfo=" + this.f10684h + ", experimentIds=" + this.f10685i + "}";
    }
}
