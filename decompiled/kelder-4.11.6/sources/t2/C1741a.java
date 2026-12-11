package t2;

import B.AbstractC0020i;

/* renamed from: t2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1741a {

    /* renamed from: f, reason: collision with root package name */
    public static final C1741a f11813f = new C1741a(10485760, 200, 10000, 604800000, 81920);

    /* renamed from: a, reason: collision with root package name */
    public final long f11814a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11815b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11816c;

    /* renamed from: d, reason: collision with root package name */
    public final long f11817d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11818e;

    public C1741a(long j, int i5, int i6, long j6, int i7) {
        this.f11814a = j;
        this.f11815b = i5;
        this.f11816c = i6;
        this.f11817d = j6;
        this.f11818e = i7;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1741a) {
            C1741a c1741a = (C1741a) obj;
            if (this.f11814a == c1741a.f11814a && this.f11815b == c1741a.f11815b && this.f11816c == c1741a.f11816c && this.f11817d == c1741a.f11817d && this.f11818e == c1741a.f11818e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f11814a;
        int i5 = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f11815b) * 1000003) ^ this.f11816c) * 1000003;
        long j6 = this.f11817d;
        return ((i5 ^ ((int) ((j6 >>> 32) ^ j6))) * 1000003) ^ this.f11818e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb.append(this.f11814a);
        sb.append(", loadBatchSize=");
        sb.append(this.f11815b);
        sb.append(", criticalSectionEnterTimeoutMs=");
        sb.append(this.f11816c);
        sb.append(", eventCleanUpAge=");
        sb.append(this.f11817d);
        sb.append(", maxBlobByteSizePerRow=");
        return AbstractC0020i.k(sb, this.f11818e, "}");
    }
}
