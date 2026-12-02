package I3;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f1475a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1476b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1477c;

    public a(long j, long j6, String str) {
        this.f1475a = str;
        this.f1476b = j;
        this.f1477c = j6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f1475a.equals(aVar.f1475a) && this.f1476b == aVar.f1476b && this.f1477c == aVar.f1477c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f1475a.hashCode() ^ 1000003) * 1000003;
        long j = this.f1476b;
        long j6 = this.f1477c;
        return ((hashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)));
    }

    public final String toString() {
        return "InstallationTokenResult{token=" + this.f1475a + ", tokenExpirationTimestamp=" + this.f1476b + ", tokenCreationTimestamp=" + this.f1477c + "}";
    }
}
