package Q4;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f5432a;

    /* renamed from: b, reason: collision with root package name */
    public final long f5433b;

    /* renamed from: c, reason: collision with root package name */
    public final long f5434c;

    public a(long j9, long j10, long j11) {
        this.f5432a = j9;
        this.f5433b = j10;
        this.f5434c = j11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f5432a == aVar.f5432a && this.f5433b == aVar.f5433b && this.f5434c == aVar.f5434c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j9 = this.f5432a;
        long j10 = this.f5433b;
        int i9 = (((((int) (j9 ^ (j9 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f5434c;
        return i9 ^ ((int) ((j11 >>> 32) ^ j11));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StartupTime{epochMillis=");
        sb.append(this.f5432a);
        sb.append(", elapsedRealtime=");
        sb.append(this.f5433b);
        sb.append(", uptimeMillis=");
        return U4.e.j(sb, this.f5434c, "}");
    }
}
