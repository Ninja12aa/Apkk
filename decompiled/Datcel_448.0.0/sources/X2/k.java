package X2;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class k extends r {

    /* renamed from: a, reason: collision with root package name */
    public final long f7388a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f7389b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7390c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f7391d;

    /* renamed from: e, reason: collision with root package name */
    public final String f7392e;

    /* renamed from: f, reason: collision with root package name */
    public final long f7393f;

    /* renamed from: g, reason: collision with root package name */
    public final n f7394g;

    public k(long j9, Integer num, long j10, byte[] bArr, String str, long j11, n nVar) {
        this.f7388a = j9;
        this.f7389b = num;
        this.f7390c = j10;
        this.f7391d = bArr;
        this.f7392e = str;
        this.f7393f = j11;
        this.f7394g = nVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        k kVar = (k) rVar;
        if (this.f7388a != kVar.f7388a) {
            return false;
        }
        Integer num = this.f7389b;
        if (num == null) {
            if (kVar.f7389b != null) {
                return false;
            }
        } else if (!num.equals(kVar.f7389b)) {
            return false;
        }
        if (this.f7390c != kVar.f7390c) {
            return false;
        }
        if (!Arrays.equals(this.f7391d, rVar instanceof k ? ((k) rVar).f7391d : kVar.f7391d)) {
            return false;
        }
        String str = kVar.f7392e;
        String str2 = this.f7392e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.f7393f != kVar.f7393f) {
            return false;
        }
        n nVar = kVar.f7394g;
        n nVar2 = this.f7394g;
        return nVar2 == null ? nVar == null : nVar2.equals(nVar);
    }

    public final int hashCode() {
        long j9 = this.f7388a;
        int i9 = (((int) (j9 ^ (j9 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f7389b;
        int hashCode = (i9 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        long j10 = this.f7390c;
        int hashCode2 = (((hashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f7391d)) * 1000003;
        String str = this.f7392e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j11 = this.f7393f;
        int i10 = (hashCode3 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        n nVar = this.f7394g;
        return i10 ^ (nVar != null ? nVar.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f7388a + ", eventCode=" + this.f7389b + ", eventUptimeMs=" + this.f7390c + ", sourceExtension=" + Arrays.toString(this.f7391d) + ", sourceExtensionJsonProto3=" + this.f7392e + ", timezoneOffsetSeconds=" + this.f7393f + ", networkConnectionInfo=" + this.f7394g + "}";
    }
}
