package f3;

import B2.v;
import org.apache.tika.pipes.PipesConfigBase;

/* renamed from: f3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0722a {

    /* renamed from: f, reason: collision with root package name */
    public static final C0722a f11943f = new C0722a(10485760, 200, PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS, 604800000, 81920);

    /* renamed from: a, reason: collision with root package name */
    public final long f11944a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11945b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11946c;

    /* renamed from: d, reason: collision with root package name */
    public final long f11947d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11948e;

    public C0722a(long j9, int i9, int i10, long j10, int i11) {
        this.f11944a = j9;
        this.f11945b = i9;
        this.f11946c = i10;
        this.f11947d = j10;
        this.f11948e = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0722a) {
            C0722a c0722a = (C0722a) obj;
            if (this.f11944a == c0722a.f11944a && this.f11945b == c0722a.f11945b && this.f11946c == c0722a.f11946c && this.f11947d == c0722a.f11947d && this.f11948e == c0722a.f11948e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j9 = this.f11944a;
        int i9 = (((((((int) (j9 ^ (j9 >>> 32))) ^ 1000003) * 1000003) ^ this.f11945b) * 1000003) ^ this.f11946c) * 1000003;
        long j10 = this.f11947d;
        return ((i9 ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003) ^ this.f11948e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb.append(this.f11944a);
        sb.append(", loadBatchSize=");
        sb.append(this.f11945b);
        sb.append(", criticalSectionEnterTimeoutMs=");
        sb.append(this.f11946c);
        sb.append(", eventCleanUpAge=");
        sb.append(this.f11947d);
        sb.append(", maxBlobByteSizePerRow=");
        return v.m(sb, this.f11948e, "}");
    }
}
