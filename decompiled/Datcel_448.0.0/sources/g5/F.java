package g5;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final long f12146a;

    public F(long j9) {
        this.f12146a = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && F.class == obj.getClass() && this.f12146a == ((F) obj).f12146a;
    }

    public final int hashCode() {
        long j9 = this.f12146a;
        return (int) (j9 ^ (j9 >>> 32));
    }

    public final String toString() {
        return "Tag{tagNumber=" + this.f12146a + '}';
    }
}
