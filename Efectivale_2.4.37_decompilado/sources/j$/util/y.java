package j$.util;

import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class y implements DoubleConsumer {

    /* renamed from: a, reason: collision with root package name */
    public double f12957a;

    /* renamed from: b, reason: collision with root package name */
    public double f12958b;
    private long count;
    private double sum;
    private double min = Double.POSITIVE_INFINITY;
    private double max = Double.NEGATIVE_INFINITY;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.com.android.tools.r8.a.f(this, doubleConsumer);
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.count++;
        this.f12958b += d6;
        b(d6);
        this.min = Math.min(this.min, d6);
        this.max = Math.max(this.max, d6);
    }

    public final void a(y yVar) {
        this.count += yVar.count;
        this.f12958b += yVar.f12958b;
        b(yVar.sum);
        b(yVar.f12957a);
        this.min = Math.min(this.min, yVar.min);
        this.max = Math.max(this.max, yVar.max);
    }

    public final void b(double d6) {
        double d7 = d6 - this.f12957a;
        double d8 = this.sum;
        double d9 = d8 + d7;
        this.f12957a = (d9 - d8) - d7;
        this.sum = d9;
    }

    public final String toString() {
        double d6;
        String simpleName = y.class.getSimpleName();
        Long valueOf = Long.valueOf(this.count);
        double d7 = this.sum + this.f12957a;
        if (Double.isNaN(d7) && Double.isInfinite(this.f12958b)) {
            d7 = this.f12958b;
        }
        Double valueOf2 = Double.valueOf(d7);
        Double valueOf3 = Double.valueOf(this.min);
        if (this.count > 0) {
            double d8 = this.sum + this.f12957a;
            if (Double.isNaN(d8) && Double.isInfinite(this.f12958b)) {
                d8 = this.f12958b;
            }
            d6 = d8 / this.count;
        } else {
            d6 = 0.0d;
        }
        return String.format("%s{count=%d, sum=%f, min=%f, average=%f, max=%f}", simpleName, valueOf, valueOf2, valueOf3, Double.valueOf(d6), Double.valueOf(this.max));
    }
}
