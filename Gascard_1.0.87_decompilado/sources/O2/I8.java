package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I8 {

    /* renamed from: l, reason: collision with root package name */
    public static final I8 f2426l;

    /* renamed from: a, reason: collision with root package name */
    public final int f2427a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2428b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2429c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2430d;

    /* renamed from: e, reason: collision with root package name */
    public final float f2431e;

    /* renamed from: f, reason: collision with root package name */
    public final float f2432f;

    /* renamed from: g, reason: collision with root package name */
    public final long f2433g;

    /* renamed from: h, reason: collision with root package name */
    public final long f2434h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f2435i;
    public final float j;

    /* renamed from: k, reason: collision with root package name */
    public final float f2436k;

    static {
        a().a();
        H8 a6 = a();
        a6.f2407d = false;
        a6.f2414l = (short) (a6.f2414l | 16);
        f2426l = a6.a();
    }

    public I8(int i6, float f2, float f6, boolean z3, float f7, float f8, long j, long j6, boolean z4, float f9, float f10) {
        this.f2427a = i6;
        this.f2428b = f2;
        this.f2429c = f6;
        this.f2430d = z3;
        this.f2431e = f7;
        this.f2432f = f8;
        this.f2433g = j;
        this.f2434h = j6;
        this.f2435i = z4;
        this.j = f9;
        this.f2436k = f10;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, O2.H8] */
    public static H8 a() {
        ?? obj = new Object();
        short s6 = (short) (obj.f2414l | 1);
        obj.f2404a = 5;
        obj.f2405b = 0.25f;
        obj.f2406c = 0.8f;
        obj.f2407d = true;
        obj.f2408e = 0.5f;
        obj.f2409f = 0.8f;
        obj.f2410g = 1500L;
        obj.f2411h = 3000L;
        obj.f2412i = true;
        obj.j = 0.1f;
        obj.f2413k = 0.05f;
        obj.f2414l = (short) (((short) (((short) (((short) (((short) (((short) (((short) (((short) (((short) (((short) (((short) (s6 | 2)) | 4)) | 8)) | 16)) | 32)) | 64)) | 128)) | 256)) | 512)) | 1024)) | 2048);
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof I8) {
                I8 i8 = (I8) obj;
                if (this.f2427a == i8.f2427a && Float.floatToIntBits(this.f2428b) == Float.floatToIntBits(i8.f2428b) && Float.floatToIntBits(this.f2429c) == Float.floatToIntBits(i8.f2429c) && this.f2430d == i8.f2430d && Float.floatToIntBits(this.f2431e) == Float.floatToIntBits(i8.f2431e) && Float.floatToIntBits(this.f2432f) == Float.floatToIntBits(i8.f2432f) && this.f2433g == i8.f2433g && this.f2434h == i8.f2434h && this.f2435i == i8.f2435i && Float.floatToIntBits(this.j) == Float.floatToIntBits(i8.j) && Float.floatToIntBits(this.f2436k) == Float.floatToIntBits(i8.f2436k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int floatToIntBits = (((((-715379941) ^ this.f2427a) * 1000003) ^ Float.floatToIntBits(this.f2428b)) * 1000003) ^ Float.floatToIntBits(this.f2429c);
        int i7 = 1231;
        if (true != this.f2430d) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        int floatToIntBits2 = ((((((((((floatToIntBits * 1000003) ^ i6) * 1000003) ^ Float.floatToIntBits(this.f2431e)) * 1000003) ^ Float.floatToIntBits(this.f2432f)) * 1000003) ^ ((int) this.f2433g)) * 1000003) ^ ((int) this.f2434h)) * 1000003;
        if (true != this.f2435i) {
            i7 = 1237;
        }
        return ((((floatToIntBits2 ^ i7) * 1000003) ^ Float.floatToIntBits(this.j)) * 1000003) ^ Float.floatToIntBits(this.f2436k);
    }

    public final String toString() {
        return "AutoZoomOptions{recentFramesToCheck=10, recentFramesContainingPredictedArea=" + this.f2427a + ", recentFramesIou=" + this.f2428b + ", maxCoverage=" + this.f2429c + ", useConfidenceScore=" + this.f2430d + ", lowerConfidenceScore=" + this.f2431e + ", higherConfidenceScore=" + this.f2432f + ", zoomIntervalInMillis=" + this.f2433g + ", resetIntervalInMillis=" + this.f2434h + ", enableZoomThreshold=" + this.f2435i + ", zoomInThreshold=" + this.j + ", zoomOutThreshold=" + this.f2436k + "}";
    }
}
