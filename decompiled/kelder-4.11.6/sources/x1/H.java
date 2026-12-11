package x1;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final long f12437a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12438b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12439c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12440d;

    public H(long j, long j6, long j7, long j8) {
        this.f12437a = j;
        this.f12438b = j6;
        this.f12439c = j7;
        this.f12440d = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h6 = (H) obj;
        return this.f12437a == h6.f12437a && this.f12438b == h6.f12438b && this.f12439c == h6.f12439c && this.f12440d == h6.f12440d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f12440d) + ((Long.hashCode(this.f12439c) + ((Long.hashCode(this.f12438b) + (Long.hashCode(this.f12437a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CropRectWrapper(left=" + this.f12437a + ", top=" + this.f12438b + ", width=" + this.f12439c + ", height=" + this.f12440d + ')';
    }
}
