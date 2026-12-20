package W4;

import com.google.android.datatransport.cct.internal.ComplianceData;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_LogEvent.java */
/* JADX INFO: loaded from: classes.dex */
public final class g extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f8861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ComplianceData f8862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f8863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f8864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f8865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f8866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final NetworkConnectionInfo f8867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f8868i;

    /* JADX INFO: compiled from: AutoValue_LogEvent.java */
    public static final class b extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f8869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f8870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public com.google.android.datatransport.cct.internal.c f8871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Long f8872d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f8873e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f8874f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Long f8875g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public com.google.android.datatransport.cct.internal.d f8876h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public d f8877i;
    }

    private g(long j10, Integer num, ComplianceData complianceData, long j11, byte[] bArr, String str, long j12, NetworkConnectionInfo networkConnectionInfo, k kVar) {
        this.f8860a = j10;
        this.f8861b = num;
        this.f8862c = complianceData;
        this.f8863d = j11;
        this.f8864e = bArr;
        this.f8865f = str;
        this.f8866g = j12;
        this.f8867h = networkConnectionInfo;
        this.f8868i = kVar;
    }

    @Override // W4.n
    public final ComplianceData a() {
        return this.f8862c;
    }

    @Override // W4.n
    public final Integer b() {
        return this.f8861b;
    }

    @Override // W4.n
    public final long c() {
        return this.f8860a;
    }

    @Override // W4.n
    public final long d() {
        return this.f8863d;
    }

    @Override // W4.n
    public final k e() {
        return this.f8868i;
    }

    public final boolean equals(Object obj) {
        Integer num;
        ComplianceData complianceData;
        String str;
        NetworkConnectionInfo networkConnectionInfo;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f8860a == nVar.c() && ((num = this.f8861b) != null ? num.equals(nVar.b()) : nVar.b() == null) && ((complianceData = this.f8862c) != null ? complianceData.equals(nVar.a()) : nVar.a() == null) && this.f8863d == nVar.d()) {
            if (Arrays.equals(this.f8864e, nVar instanceof g ? ((g) nVar).f8864e : nVar.g()) && ((str = this.f8865f) != null ? str.equals(nVar.h()) : nVar.h() == null) && this.f8866g == nVar.i() && ((networkConnectionInfo = this.f8867h) != null ? networkConnectionInfo.equals(nVar.f()) : nVar.f() == null)) {
                k kVar = this.f8868i;
                if (kVar == null) {
                    if (nVar.e() == null) {
                        return true;
                    }
                } else if (kVar.equals(nVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // W4.n
    public final NetworkConnectionInfo f() {
        return this.f8867h;
    }

    @Override // W4.n
    public final byte[] g() {
        return this.f8864e;
    }

    @Override // W4.n
    public final String h() {
        return this.f8865f;
    }

    public final int hashCode() {
        long j10 = this.f8860a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f8861b;
        int iHashCode = (i10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        ComplianceData complianceData = this.f8862c;
        int iHashCode2 = (iHashCode ^ (complianceData == null ? 0 : complianceData.hashCode())) * 1000003;
        long j11 = this.f8863d;
        int iHashCode3 = (((iHashCode2 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f8864e)) * 1000003;
        String str = this.f8865f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j12 = this.f8866g;
        int i11 = (iHashCode4 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.f8867h;
        int iHashCode5 = (i11 ^ (networkConnectionInfo == null ? 0 : networkConnectionInfo.hashCode())) * 1000003;
        k kVar = this.f8868i;
        return iHashCode5 ^ (kVar != null ? kVar.hashCode() : 0);
    }

    @Override // W4.n
    public final long i() {
        return this.f8866g;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f8860a + ", eventCode=" + this.f8861b + ", complianceData=" + this.f8862c + ", eventUptimeMs=" + this.f8863d + ", sourceExtension=" + Arrays.toString(this.f8864e) + ", sourceExtensionJsonProto3=" + this.f8865f + ", timezoneOffsetSeconds=" + this.f8866g + ", networkConnectionInfo=" + this.f8867h + ", experimentIds=" + this.f8868i + "}";
    }
}
