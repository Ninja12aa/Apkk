package io.sentry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n1 extends P0 {

    /* renamed from: H, reason: collision with root package name */
    public final long f9984H;

    /* renamed from: L, reason: collision with root package name */
    public final long f9985L;

    public n1(long j, long j6) {
        this.f9984H = j;
        this.f9985L = j6;
    }

    @Override // io.sentry.P0, java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(P0 p02) {
        if (p02 instanceof n1) {
            n1 n1Var = (n1) p02;
            long j = n1Var.f9984H;
            long j6 = this.f9984H;
            if (j6 == j) {
                return Long.compare(this.f9985L, n1Var.f9985L);
            }
            return Long.compare(j6, j);
        }
        return super.compareTo(p02);
    }

    @Override // io.sentry.P0
    public final long b(P0 p02) {
        if (p02 instanceof n1) {
            return this.f9985L - ((n1) p02).f9985L;
        }
        return super.b(p02);
    }

    @Override // io.sentry.P0
    public final long d(P0 p02) {
        if (p02 instanceof n1) {
            n1 n1Var = (n1) p02;
            long j = n1Var.f9985L;
            int compareTo = compareTo(p02);
            long j6 = this.f9985L;
            if (compareTo < 0) {
                return e() + (j - j6);
            }
            return n1Var.e() + (j6 - j);
        }
        return super.d(p02);
    }

    @Override // io.sentry.P0
    public final long e() {
        return this.f9984H * 1000000;
    }

    public n1() {
        this(System.currentTimeMillis(), System.nanoTime());
    }
}
