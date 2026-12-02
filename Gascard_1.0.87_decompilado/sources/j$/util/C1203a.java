package j$.util;

import java.util.function.DoubleConsumer;

/* renamed from: j$.util.a, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1203a implements DoubleConsumer {

    /* renamed from: a, reason: collision with root package name */
    public double f10809a;

    /* renamed from: b, reason: collision with root package name */
    public double f10810b;
    private long count;
    private double sum;
    private double min = Double.POSITIVE_INFINITY;
    private double max = Double.NEGATIVE_INFINITY;

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.count++;
        this.f10810b += d6;
        b(d6);
        this.min = Math.min(this.min, d6);
        this.max = Math.max(this.max, d6);
    }

    public final void a(C1203a c1203a) {
        this.count += c1203a.count;
        this.f10810b += c1203a.f10810b;
        b(c1203a.sum);
        b(c1203a.f10809a);
        this.min = Math.min(this.min, c1203a.min);
        this.max = Math.max(this.max, c1203a.max);
    }

    public final void b(double d6) {
        double d7 = d6 - this.f10809a;
        double d8 = this.sum;
        double d9 = d8 + d7;
        this.f10809a = (d9 - d8) - d7;
        this.sum = d9;
    }

    public final String toString() {
        double d6;
        String simpleName = C1203a.class.getSimpleName();
        Long valueOf = Long.valueOf(this.count);
        double d7 = this.sum + this.f10809a;
        if (Double.isNaN(d7) && Double.isInfinite(this.f10810b)) {
            d7 = this.f10810b;
        }
        Double valueOf2 = Double.valueOf(d7);
        Double valueOf3 = Double.valueOf(this.min);
        if (this.count > 0) {
            double d8 = this.sum + this.f10809a;
            if (Double.isNaN(d8) && Double.isInfinite(this.f10810b)) {
                d8 = this.f10810b;
            }
            d6 = d8 / this.count;
        } else {
            d6 = 0.0d;
        }
        return String.format("%s{count=%d, sum=%f, min=%f, average=%f, max=%f}", simpleName, valueOf, valueOf2, valueOf3, Double.valueOf(d6), Double.valueOf(this.max));
    }
}
