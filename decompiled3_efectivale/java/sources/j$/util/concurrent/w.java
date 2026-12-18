package j$.util.concurrent;

import j$.util.w0;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class w implements w0 {

    /* renamed from: a, reason: collision with root package name */
    public long f12432a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12433b;

    /* renamed from: c, reason: collision with root package name */
    public final double f12434c;

    /* renamed from: d, reason: collision with root package name */
    public final double f12435d;

    @Override // j$.util.i1
    public final int characteristics() {
        return 17728;
    }

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.a(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return j$.util.c.d(this);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return j$.util.c.e(this, i6);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.h(this, consumer);
    }

    @Override // j$.util.i1
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public w(long j6, long j7, double d6, double d7) {
        this.f12432a = j6;
        this.f12433b = j7;
        this.f12434c = d6;
        this.f12435d = d7;
    }

    @Override // j$.util.w0, j$.util.f1, j$.util.i1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final w trySplit() {
        long j6 = this.f12432a;
        long j7 = (this.f12433b + j6) >>> 1;
        if (j7 <= j6) {
            return null;
        }
        this.f12432a = j7;
        return new w(j6, j7, this.f12434c, this.f12435d);
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        return this.f12433b - this.f12432a;
    }

    @Override // j$.util.f1
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        long j6 = this.f12432a;
        if (j6 >= this.f12433b) {
            return false;
        }
        doubleConsumer.accept(ThreadLocalRandom.current().a(this.f12434c, this.f12435d));
        this.f12432a = j6 + 1;
        return true;
    }

    @Override // j$.util.f1
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        long j6 = this.f12432a;
        long j7 = this.f12433b;
        if (j6 < j7) {
            this.f12432a = j7;
            ThreadLocalRandom current = ThreadLocalRandom.current();
            do {
                doubleConsumer.accept(current.a(this.f12434c, this.f12435d));
                j6++;
            } while (j6 < j7);
        }
    }
}
