package j$.util.stream;

import j$.util.InterfaceC1352v;
import j$.util.Spliterator;

/* loaded from: classes2.dex */
public abstract class Q3 {

    /* renamed from: a, reason: collision with root package name */
    public final long f11026a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11027b;

    /* renamed from: c, reason: collision with root package name */
    public Spliterator f11028c;

    /* renamed from: d, reason: collision with root package name */
    public long f11029d;

    /* renamed from: e, reason: collision with root package name */
    public long f11030e;

    public abstract Spliterator a(Spliterator spliterator, long j, long j6, long j7, long j8);

    public Q3(Spliterator spliterator, long j, long j6, long j7, long j8) {
        this.f11028c = spliterator;
        this.f11026a = j;
        this.f11027b = j6;
        this.f11029d = j7;
        this.f11030e = j8;
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public final Spliterator m21trySplit() {
        long j = this.f11030e;
        if (this.f11026a >= j || this.f11029d >= j) {
            return null;
        }
        while (true) {
            Spliterator trySplit = this.f11028c.trySplit();
            if (trySplit == null) {
                return null;
            }
            long estimateSize = trySplit.estimateSize() + this.f11029d;
            long min = Math.min(estimateSize, this.f11027b);
            long j6 = this.f11026a;
            if (j6 >= min) {
                this.f11029d = min;
            } else {
                long j7 = this.f11027b;
                if (min >= j7) {
                    this.f11028c = trySplit;
                    this.f11030e = min;
                } else {
                    long j8 = this.f11029d;
                    if (j8 >= j6 && estimateSize <= j7) {
                        this.f11029d = min;
                        return trySplit;
                    }
                    this.f11029d = min;
                    return a(trySplit, j6, j7, j8, min);
                }
            }
        }
    }

    public final long estimateSize() {
        long j = this.f11030e;
        long j6 = this.f11026a;
        if (j6 < j) {
            return j - Math.max(j6, this.f11029d);
        }
        return 0L;
    }

    public final int characteristics() {
        return this.f11028c.characteristics();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.E m20trySplit() {
        return (j$.util.E) m21trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.y m23trySplit() {
        return (j$.util.y) m21trySplit();
    }

    public /* bridge */ /* synthetic */ j$.util.B trySplit() {
        return (j$.util.B) m21trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC1352v m22trySplit() {
        return (InterfaceC1352v) m21trySplit();
    }
}
