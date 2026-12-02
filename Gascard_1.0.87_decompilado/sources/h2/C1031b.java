package h2;

import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: h2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1031b {

    /* renamed from: a, reason: collision with root package name */
    public final long f7656a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7657b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f7658c;

    public C1031b(long j, long j6, Set set) {
        this.f7656a = j;
        this.f7657b = j6;
        this.f7658c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1031b) {
            C1031b c1031b = (C1031b) obj;
            if (this.f7656a == c1031b.f7656a && this.f7657b == c1031b.f7657b && this.f7658c.equals(c1031b.f7658c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f7656a;
        int i6 = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j6 = this.f7657b;
        return ((i6 ^ ((int) ((j6 >>> 32) ^ j6))) * 1000003) ^ this.f7658c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f7656a + ", maxAllowedDelay=" + this.f7657b + ", flags=" + this.f7658c + "}";
    }
}
