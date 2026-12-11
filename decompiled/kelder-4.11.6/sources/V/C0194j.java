package V;

/* renamed from: V.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0194j {

    /* renamed from: a, reason: collision with root package name */
    public final long f3367a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3368b;

    /* renamed from: c, reason: collision with root package name */
    public final C0186b f3369c;

    public C0194j(long j, long j6, C0186b c0186b) {
        this.f3367a = j;
        this.f3368b = j6;
        this.f3369c = c0186b;
    }

    public static C0194j a(long j, long j6, C0186b c0186b) {
        v0.e.b(j >= 0, "duration must be positive value.");
        v0.e.b(j6 >= 0, "bytes must be positive value.");
        return new C0194j(j, j6, c0186b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0194j) {
            C0194j c0194j = (C0194j) obj;
            if (this.f3367a == c0194j.f3367a && this.f3368b == c0194j.f3368b && this.f3369c.equals(c0194j.f3369c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f3367a;
        int i5 = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j6 = this.f3368b;
        return ((i5 ^ ((int) ((j6 >>> 32) ^ j6))) * 1000003) ^ this.f3369c.hashCode();
    }

    public final String toString() {
        return "RecordingStats{recordedDurationNanos=" + this.f3367a + ", numBytesRecorded=" + this.f3368b + ", audioStats=" + this.f3369c + "}";
    }
}
