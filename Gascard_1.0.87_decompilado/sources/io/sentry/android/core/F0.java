package io.sentry.android.core;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F0 implements Comparable {

    /* renamed from: H, reason: collision with root package name */
    public final long f8898H;

    /* renamed from: L, reason: collision with root package name */
    public final long f8899L;

    /* renamed from: M, reason: collision with root package name */
    public final long f8900M;

    /* renamed from: Q, reason: collision with root package name */
    public final long f8901Q;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f8902X;

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f8903Y;

    /* renamed from: Z, reason: collision with root package name */
    public final long f8904Z;

    public F0(long j) {
        this(j, j, 0L, 0L, false, false, 0L);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f8899L, ((F0) obj).f8899L);
    }

    public F0(long j, long j6, long j7, long j8, boolean z3, boolean z4, long j9) {
        this.f8898H = j;
        this.f8899L = j6;
        this.f8900M = j7;
        this.f8901Q = j8;
        this.f8902X = z3;
        this.f8903Y = z4;
        this.f8904Z = j9;
    }
}
