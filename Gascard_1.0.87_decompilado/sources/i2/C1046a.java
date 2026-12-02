package i2;

import B.AbstractC0025m0;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import io.sentry.SentryReplayEvent;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: i2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1046a {

    /* renamed from: f, reason: collision with root package name */
    public static final C1046a f7714f = new C1046a(SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE, 200, ModuleDescriptor.MODULE_VERSION, 604800000, 81920);

    /* renamed from: a, reason: collision with root package name */
    public final long f7715a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7716b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7717c;

    /* renamed from: d, reason: collision with root package name */
    public final long f7718d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7719e;

    public C1046a(long j, int i6, int i7, long j6, int i8) {
        this.f7715a = j;
        this.f7716b = i6;
        this.f7717c = i7;
        this.f7718d = j6;
        this.f7719e = i8;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1046a) {
            C1046a c1046a = (C1046a) obj;
            if (this.f7715a == c1046a.f7715a && this.f7716b == c1046a.f7716b && this.f7717c == c1046a.f7717c && this.f7718d == c1046a.f7718d && this.f7719e == c1046a.f7719e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f7715a;
        int i6 = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f7716b) * 1000003) ^ this.f7717c) * 1000003;
        long j6 = this.f7718d;
        return ((i6 ^ ((int) ((j6 >>> 32) ^ j6))) * 1000003) ^ this.f7719e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb.append(this.f7715a);
        sb.append(", loadBatchSize=");
        sb.append(this.f7716b);
        sb.append(", criticalSectionEnterTimeoutMs=");
        sb.append(this.f7717c);
        sb.append(", eventCleanUpAge=");
        sb.append(this.f7718d);
        sb.append(", maxBlobByteSizePerRow=");
        return AbstractC0025m0.n(sb, this.f7719e, "}");
    }
}
