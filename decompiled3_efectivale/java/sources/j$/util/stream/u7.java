package j$.util.stream;

/* loaded from: classes2.dex */
public abstract class u7 {

    /* renamed from: a, reason: collision with root package name */
    public final long f12846a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12847b;

    /* renamed from: c, reason: collision with root package name */
    public j$.util.i1 f12848c;

    /* renamed from: d, reason: collision with root package name */
    public long f12849d;

    /* renamed from: e, reason: collision with root package name */
    public long f12850e;

    public abstract j$.util.i1 a(j$.util.i1 i1Var, long j6, long j7, long j8, long j9);

    public u7(j$.util.i1 i1Var, long j6, long j7, long j8, long j9) {
        this.f12848c = i1Var;
        this.f12846a = j6;
        this.f12847b = j7;
        this.f12849d = j8;
        this.f12850e = j9;
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public final j$.util.i1 m7trySplit() {
        long j6 = this.f12850e;
        if (this.f12846a >= j6 || this.f12849d >= j6) {
            return null;
        }
        while (true) {
            j$.util.i1 trySplit = this.f12848c.trySplit();
            if (trySplit == null) {
                return null;
            }
            long estimateSize = trySplit.estimateSize() + this.f12849d;
            long min = Math.min(estimateSize, this.f12847b);
            long j7 = this.f12846a;
            if (j7 >= min) {
                this.f12849d = min;
            } else {
                long j8 = this.f12847b;
                if (min >= j8) {
                    this.f12848c = trySplit;
                    this.f12850e = min;
                } else {
                    long j9 = this.f12849d;
                    if (j9 >= j7 && estimateSize <= j8) {
                        this.f12849d = min;
                        return trySplit;
                    }
                    this.f12849d = min;
                    return a(trySplit, j7, j8, j9, min);
                }
            }
        }
    }

    public final long estimateSize() {
        long j6 = this.f12850e;
        long j7 = this.f12846a;
        if (j7 < j6) {
            return j6 - Math.max(j7, this.f12849d);
        }
        return 0L;
    }

    public final int characteristics() {
        return this.f12848c.characteristics();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.f1 m6trySplit() {
        return (j$.util.f1) m7trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.z0 m9trySplit() {
        return (j$.util.z0) m7trySplit();
    }

    public /* bridge */ /* synthetic */ j$.util.c1 trySplit() {
        return (j$.util.c1) m7trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.w0 m8trySplit() {
        return (j$.util.w0) m7trySplit();
    }
}
