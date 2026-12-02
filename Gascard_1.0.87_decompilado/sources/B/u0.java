package B;

import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: d, reason: collision with root package name */
    public static final u0 f318d = new u0(false, 0, false);

    /* renamed from: e, reason: collision with root package name */
    public static final u0 f319e = new u0(true, 500, false);

    /* renamed from: f, reason: collision with root package name */
    public static final u0 f320f;

    /* renamed from: a, reason: collision with root package name */
    public final long f321a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f322b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f323c;

    static {
        new u0(true, 100L, false);
        f320f = new u0(false, 0L, true);
    }

    public u0(boolean z3, long j, boolean z4) {
        this.f322b = z3;
        this.f321a = j;
        if (z4) {
            AbstractC1394c.a("shouldRetry must be false when completeWithoutFailure is set to true", !z3);
        }
        this.f323c = z4;
    }
}
