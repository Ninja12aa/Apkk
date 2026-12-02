package t3;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1719a {

    /* renamed from: a, reason: collision with root package name */
    public final long f13037a;

    /* renamed from: b, reason: collision with root package name */
    public final long f13038b;

    /* renamed from: c, reason: collision with root package name */
    public final long f13039c;

    public C1719a(long j, long j6, long j7) {
        this.f13037a = j;
        this.f13038b = j6;
        this.f13039c = j7;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1719a) {
            C1719a c1719a = (C1719a) obj;
            if (this.f13037a == c1719a.f13037a && this.f13038b == c1719a.f13038b && this.f13039c == c1719a.f13039c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f13037a;
        long j6 = this.f13038b;
        int i6 = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        long j7 = this.f13039c;
        return i6 ^ ((int) ((j7 >>> 32) ^ j7));
    }

    public final String toString() {
        return "StartupTime{epochMillis=" + this.f13037a + ", elapsedRealtime=" + this.f13038b + ", uptimeMillis=" + this.f13039c + "}";
    }
}
