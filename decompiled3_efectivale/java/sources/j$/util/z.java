package j$.util;

import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class z implements IntConsumer {
    private long count;
    private long sum;
    private int min = Integer.MAX_VALUE;
    private int max = Integer.MIN_VALUE;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return j$.com.android.tools.r8.a.g(this, intConsumer);
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i6) {
        this.count++;
        this.sum += i6;
        this.min = Math.min(this.min, i6);
        this.max = Math.max(this.max, i6);
    }

    public final void a(z zVar) {
        this.count += zVar.count;
        this.sum += zVar.sum;
        this.min = Math.min(this.min, zVar.min);
        this.max = Math.max(this.max, zVar.max);
    }

    public final String toString() {
        String simpleName = z.class.getSimpleName();
        Long valueOf = Long.valueOf(this.count);
        Long valueOf2 = Long.valueOf(this.sum);
        Integer valueOf3 = Integer.valueOf(this.min);
        long j6 = this.count;
        return String.format("%s{count=%d, sum=%d, min=%d, average=%f, max=%d}", simpleName, valueOf, valueOf2, valueOf3, Double.valueOf(j6 > 0 ? this.sum / j6 : 0.0d), Integer.valueOf(this.max));
    }
}
