package W4;

import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_LogRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class h extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ClientInfo f8880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f8881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<n> f8883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final QosTier f8884g;

    /* JADX INFO: compiled from: AutoValue_LogRequest.java */
    public static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f8885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Long f8886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public com.google.android.datatransport.cct.internal.b f8887c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f8888d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f8889e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ArrayList f8890f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public QosTier f8891g;
    }

    private h(long j10, long j11, ClientInfo clientInfo, Integer num, String str, List<n> list, QosTier qosTier) {
        this.f8878a = j10;
        this.f8879b = j11;
        this.f8880c = clientInfo;
        this.f8881d = num;
        this.f8882e = str;
        this.f8883f = list;
        this.f8884g = qosTier;
    }

    @Override // W4.o
    public final ClientInfo a() {
        return this.f8880c;
    }

    @Override // W4.o
    public final List<n> b() {
        return this.f8883f;
    }

    @Override // W4.o
    public final Integer c() {
        return this.f8881d;
    }

    @Override // W4.o
    public final String d() {
        return this.f8882e;
    }

    @Override // W4.o
    public final QosTier e() {
        return this.f8884g;
    }

    public final boolean equals(Object obj) {
        ClientInfo clientInfo;
        Integer num;
        String str;
        List<n> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f8878a == oVar.f() && this.f8879b == oVar.g() && ((clientInfo = this.f8880c) != null ? clientInfo.equals(oVar.a()) : oVar.a() == null) && ((num = this.f8881d) != null ? num.equals(oVar.c()) : oVar.c() == null) && ((str = this.f8882e) != null ? str.equals(oVar.d()) : oVar.d() == null) && ((list = this.f8883f) != null ? list.equals(oVar.b()) : oVar.b() == null)) {
            QosTier qosTier = this.f8884g;
            if (qosTier == null) {
                if (oVar.e() == null) {
                    return true;
                }
            } else if (qosTier.equals(oVar.e())) {
                return true;
            }
        }
        return false;
    }

    @Override // W4.o
    public final long f() {
        return this.f8878a;
    }

    @Override // W4.o
    public final long g() {
        return this.f8879b;
    }

    public final int hashCode() {
        long j10 = this.f8878a;
        long j11 = this.f8879b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        ClientInfo clientInfo = this.f8880c;
        int iHashCode = (i10 ^ (clientInfo == null ? 0 : clientInfo.hashCode())) * 1000003;
        Integer num = this.f8881d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f8882e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<n> list = this.f8883f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier = this.f8884g;
        return iHashCode4 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f8878a + ", requestUptimeMs=" + this.f8879b + ", clientInfo=" + this.f8880c + ", logSource=" + this.f8881d + ", logSourceName=" + this.f8882e + ", logEvents=" + this.f8883f + ", qosTier=" + this.f8884g + "}";
    }
}
