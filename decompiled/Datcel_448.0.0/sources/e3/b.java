package e3;

import java.util.Set;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f11537a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11538b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f11539c;

    public b(long j9, long j10, Set set) {
        this.f11537a = j9;
        this.f11538b = j10;
        this.f11539c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f11537a == bVar.f11537a && this.f11538b == bVar.f11538b && this.f11539c.equals(bVar.f11539c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j9 = this.f11537a;
        int i9 = (((int) (j9 ^ (j9 >>> 32))) ^ 1000003) * 1000003;
        long j10 = this.f11538b;
        return ((i9 ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003) ^ this.f11539c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f11537a + ", maxAllowedDelay=" + this.f11538b + ", flags=" + this.f11539c + "}";
    }
}
