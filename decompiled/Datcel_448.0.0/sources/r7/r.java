package r7;

import r2.AbstractC1198l;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final long f15805a;

    public r(long j9) {
        this.f15805a = j9;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1404c.f(AbstractC1198l.m(Long.valueOf(this.f15805a)), AbstractC1198l.m(Long.valueOf(((r) obj).f15805a)));
    }

    public final int hashCode() {
        return AbstractC1198l.m(Long.valueOf(this.f15805a)).hashCode();
    }

    public final String toString() {
        return "PlatformVideoViewCreationParams(playerId=" + this.f15805a + ")";
    }
}
