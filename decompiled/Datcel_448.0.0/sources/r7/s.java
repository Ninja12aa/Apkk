package r7;

import java.util.List;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final long f15806a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15807b;

    public s(long j9, long j10) {
        this.f15806a = j9;
        this.f15807b = j10;
    }

    public final List a() {
        return y7.h.K(Long.valueOf(this.f15806a), Long.valueOf(this.f15807b));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1404c.f(a(), ((s) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState(playPosition=");
        sb.append(this.f15806a);
        sb.append(", bufferPosition=");
        return U4.e.j(sb, this.f15807b, ")");
    }
}
