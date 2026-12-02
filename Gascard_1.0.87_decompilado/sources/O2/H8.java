package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H8 {

    /* renamed from: a, reason: collision with root package name */
    public int f2404a;

    /* renamed from: b, reason: collision with root package name */
    public float f2405b;

    /* renamed from: c, reason: collision with root package name */
    public float f2406c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2407d;

    /* renamed from: e, reason: collision with root package name */
    public float f2408e;

    /* renamed from: f, reason: collision with root package name */
    public float f2409f;

    /* renamed from: g, reason: collision with root package name */
    public long f2410g;

    /* renamed from: h, reason: collision with root package name */
    public long f2411h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2412i;
    public float j;

    /* renamed from: k, reason: collision with root package name */
    public float f2413k;

    /* renamed from: l, reason: collision with root package name */
    public short f2414l;

    public final I8 a() {
        if (this.f2414l != 4095) {
            StringBuilder sb = new StringBuilder();
            if ((this.f2414l & 1) == 0) {
                sb.append(" recentFramesToCheck");
            }
            if ((this.f2414l & 2) == 0) {
                sb.append(" recentFramesContainingPredictedArea");
            }
            if ((this.f2414l & 4) == 0) {
                sb.append(" recentFramesIou");
            }
            if ((this.f2414l & 8) == 0) {
                sb.append(" maxCoverage");
            }
            if ((this.f2414l & 16) == 0) {
                sb.append(" useConfidenceScore");
            }
            if ((this.f2414l & 32) == 0) {
                sb.append(" lowerConfidenceScore");
            }
            if ((this.f2414l & 64) == 0) {
                sb.append(" higherConfidenceScore");
            }
            if ((this.f2414l & 128) == 0) {
                sb.append(" zoomIntervalInMillis");
            }
            if ((this.f2414l & 256) == 0) {
                sb.append(" resetIntervalInMillis");
            }
            if ((this.f2414l & 512) == 0) {
                sb.append(" enableZoomThreshold");
            }
            if ((this.f2414l & 1024) == 0) {
                sb.append(" zoomInThreshold");
            }
            if ((this.f2414l & 2048) == 0) {
                sb.append(" zoomOutThreshold");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new I8(this.f2404a, this.f2405b, this.f2406c, this.f2407d, this.f2408e, this.f2409f, this.f2410g, this.f2411h, this.f2412i, this.j, this.f2413k);
    }
}
