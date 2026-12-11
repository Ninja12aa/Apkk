package s2;

import java.util.Set;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f11717a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11718b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f11719c;

    public b(long j, long j6, Set set) {
        this.f11717a = j;
        this.f11718b = j6;
        this.f11719c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f11717a == bVar.f11717a && this.f11718b == bVar.f11718b && this.f11719c.equals(bVar.f11719c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f11717a;
        int i5 = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j6 = this.f11718b;
        return ((i5 ^ ((int) ((j6 >>> 32) ^ j6))) * 1000003) ^ this.f11719c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f11717a + ", maxAllowedDelay=" + this.f11718b + ", flags=" + this.f11719c + "}";
    }
}
