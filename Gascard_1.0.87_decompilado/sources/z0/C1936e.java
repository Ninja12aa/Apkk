package z0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: z0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1936e {

    /* renamed from: a, reason: collision with root package name */
    public final long f14163a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14164b;

    public C1936e(long j, long j6) {
        if (j6 == 0) {
            this.f14163a = 0L;
            this.f14164b = 1L;
        } else {
            this.f14163a = j;
            this.f14164b = j6;
        }
    }

    public final String toString() {
        return this.f14163a + "/" + this.f14164b;
    }
}
