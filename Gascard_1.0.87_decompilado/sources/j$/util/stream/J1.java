package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;

/* loaded from: classes2.dex */
public abstract class J1 extends CountedCompleter implements D2 {

    /* renamed from: a, reason: collision with root package name */
    public final Spliterator f10968a;

    /* renamed from: b, reason: collision with root package name */
    public final N1 f10969b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10970c;

    /* renamed from: d, reason: collision with root package name */
    public final long f10971d;

    /* renamed from: e, reason: collision with root package name */
    public final long f10972e;

    /* renamed from: f, reason: collision with root package name */
    public int f10973f;

    /* renamed from: g, reason: collision with root package name */
    public int f10974g;

    public abstract J1 a(Spliterator spliterator, long j, long j6);

    public J1(Spliterator spliterator, N1 n12, int i6) {
        this.f10968a = spliterator;
        this.f10969b = n12;
        this.f10970c = AbstractC1246f.e(spliterator.estimateSize());
        this.f10971d = 0L;
        this.f10972e = i6;
    }

    public J1(J1 j12, Spliterator spliterator, long j, long j6, int i6) {
        super(j12);
        this.f10968a = spliterator;
        this.f10969b = j12.f10969b;
        this.f10970c = j12.f10970c;
        this.f10971d = j;
        this.f10972e = j6;
        if (j < 0 || j6 < 0 || (j + j6) - 1 >= i6) {
            throw new IllegalArgumentException(String.format("offset and length interval [%d, %d + %d) is not within array size interval [0, %d)", Long.valueOf(j), Long.valueOf(j), Long.valueOf(j6), Integer.valueOf(i6)));
        }
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        Spliterator trySplit;
        Spliterator spliterator = this.f10968a;
        J1 j12 = this;
        while (spliterator.estimateSize() > j12.f10970c && (trySplit = spliterator.trySplit()) != null) {
            j12.setPendingCount(1);
            long estimateSize = trySplit.estimateSize();
            J1 j13 = j12;
            j13.a(trySplit, j12.f10971d, estimateSize).fork();
            j12 = j13.a(spliterator, j13.f10971d + estimateSize, j13.f10972e - estimateSize);
        }
        J1 j14 = j12;
        j14.f10969b.M(spliterator, j14);
        j14.propagateCompletion();
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        long j6 = this.f10972e;
        if (j > j6) {
            throw new IllegalStateException("size passed to Sink.begin exceeds array length");
        }
        int i6 = (int) this.f10971d;
        this.f10973f = i6;
        this.f10974g = i6 + ((int) j6);
    }
}
