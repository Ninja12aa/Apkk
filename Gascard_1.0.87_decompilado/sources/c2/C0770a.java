package c2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0770a {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC0772c f6420a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6421b;

    public C0770a(EnumC0772c enumC0772c, long j) {
        if (enumC0772c != null) {
            this.f6420a = enumC0772c;
            this.f6421b = j;
            return;
        }
        throw new NullPointerException("Null status");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0770a) {
            C0770a c0770a = (C0770a) obj;
            if (this.f6420a.equals(c0770a.f6420a) && this.f6421b == c0770a.f6421b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f6420a.hashCode() ^ 1000003) * 1000003;
        long j = this.f6421b;
        return hashCode ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        return "BackendResponse{status=" + this.f6420a + ", nextRequestWaitMillis=" + this.f6421b + "}";
    }
}
