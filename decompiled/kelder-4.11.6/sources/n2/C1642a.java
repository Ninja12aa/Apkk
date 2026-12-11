package n2;

import u.AbstractC1781v;

/* renamed from: n2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1642a {

    /* renamed from: a, reason: collision with root package name */
    public final int f11309a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11310b;

    public C1642a(int i5, long j) {
        if (i5 == 0) {
            throw new NullPointerException("Null status");
        }
        this.f11309a = i5;
        this.f11310b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1642a)) {
            return false;
        }
        C1642a c1642a = (C1642a) obj;
        return AbstractC1781v.a(this.f11309a, c1642a.f11309a) && this.f11310b == c1642a.f11310b;
    }

    public final int hashCode() {
        int j = (AbstractC1781v.j(this.f11309a) ^ 1000003) * 1000003;
        long j6 = this.f11310b;
        return j ^ ((int) (j6 ^ (j6 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i5 = this.f11309a;
        sb.append(i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? "null" : "INVALID_PAYLOAD" : "FATAL_ERROR" : "TRANSIENT_ERROR" : "OK");
        sb.append(", nextRequestWaitMillis=");
        return android.support.v4.media.session.a.o(sb, this.f11310b, "}");
    }
}
