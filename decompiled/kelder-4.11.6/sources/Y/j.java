package Y;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final int f4095a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4096b;

    public j(int i5, long j) {
        this.f4095a = i5;
        this.f4096b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f4095a == jVar.f4095a && this.f4096b == jVar.f4096b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i5 = (this.f4095a ^ 1000003) * 1000003;
        long j = this.f4096b;
        return i5 ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PacketInfo{sizeInBytes=");
        sb.append(this.f4095a);
        sb.append(", timestampNs=");
        return android.support.v4.media.session.a.o(sb, this.f4096b, "}");
    }
}
