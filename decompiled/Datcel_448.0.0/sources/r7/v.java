package r7;

import java.util.List;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final long f15810a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15811b;

    public v(long j9, long j10) {
        this.f15810a = j9;
        this.f15811b = j10;
    }

    public final List a() {
        return y7.h.K(Long.valueOf(this.f15810a), Long.valueOf(this.f15811b));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1404c.f(a(), ((v) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TexturePlayerIds(playerId=");
        sb.append(this.f15810a);
        sb.append(", textureId=");
        return U4.e.j(sb, this.f15811b, ")");
    }
}
