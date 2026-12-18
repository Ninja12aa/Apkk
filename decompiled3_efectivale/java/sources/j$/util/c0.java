package j$.util;

import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class c0 implements LongConsumer, IntConsumer {
    private long count;
    private long sum;
    private long min = Long.MAX_VALUE;
    private long max = Long.MIN_VALUE;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return j$.com.android.tools.r8.a.g(this, intConsumer);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.com.android.tools.r8.a.h(this, longConsumer);
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i6) {
        accept(i6);
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j6) {
        this.count++;
        this.sum += j6;
        this.min = Math.min(this.min, j6);
        this.max = Math.max(this.max, j6);
    }

    public final void a(c0 c0Var) {
        this.count += c0Var.count;
        this.sum += c0Var.sum;
        this.min = Math.min(this.min, c0Var.min);
        this.max = Math.max(this.max, c0Var.max);
    }

    public final String toString() {
        String simpleName = c0.class.getSimpleName();
        Long valueOf = Long.valueOf(this.count);
        Long valueOf2 = Long.valueOf(this.sum);
        Long valueOf3 = Long.valueOf(this.min);
        long j6 = this.count;
        return String.format("%s{count=%d, sum=%d, min=%d, average=%f, max=%d}", simpleName, valueOf, valueOf2, valueOf3, Double.valueOf(j6 > 0 ? this.sum / j6 : 0.0d), Long.valueOf(this.max));
    }
}
