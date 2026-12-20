package Q;

import com.medallia.digital.mobilesdk.W0;

/* JADX INFO: compiled from: LongRational.java */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6095b;

    public l(double d10) {
        this((long) (d10 * 10000.0d), 10000L);
    }

    public l(long j10, long j11) {
        this.f6094a = j10;
        this.f6095b = j11;
    }

    public final String toString() {
        return this.f6094a + W0.f24417c + this.f6095b;
    }
}
