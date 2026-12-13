package r7;

import java.util.List;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class j extends p {

    /* renamed from: a, reason: collision with root package name */
    public final long f15786a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15787b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15788c;

    /* renamed from: d, reason: collision with root package name */
    public final long f15789d;

    public j(long j9, long j10, long j11, long j12) {
        this.f15786a = j9;
        this.f15787b = j10;
        this.f15788c = j11;
        this.f15789d = j12;
    }

    public final List a() {
        return y7.h.K(Long.valueOf(this.f15786a), Long.valueOf(this.f15787b), Long.valueOf(this.f15788c), Long.valueOf(this.f15789d));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1404c.f(a(), ((j) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InitializationEvent(duration=");
        sb.append(this.f15786a);
        sb.append(", width=");
        sb.append(this.f15787b);
        sb.append(", height=");
        sb.append(this.f15788c);
        sb.append(", rotationCorrection=");
        return U4.e.j(sb, this.f15789d, ")");
    }
}
