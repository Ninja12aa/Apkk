package C5;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f1115a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1116b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1117c;

    public a(long j9, long j10, String str) {
        this.f1115a = str;
        this.f1116b = j9;
        this.f1117c = j10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f1115a.equals(aVar.f1115a) && this.f1116b == aVar.f1116b && this.f1117c == aVar.f1117c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f1115a.hashCode() ^ 1000003) * 1000003;
        long j9 = this.f1116b;
        long j10 = this.f1117c;
        return ((hashCode ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallationTokenResult{token=");
        sb.append(this.f1115a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.f1116b);
        sb.append(", tokenCreationTimestamp=");
        return U4.e.j(sb, this.f1117c, "}");
    }
}
