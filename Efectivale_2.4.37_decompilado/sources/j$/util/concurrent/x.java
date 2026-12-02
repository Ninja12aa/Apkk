package j$.util.concurrent;

import j$.util.z0;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class x implements z0 {

    /* renamed from: a, reason: collision with root package name */
    public long f12439a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12440b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12441c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12442d;

    @Override // j$.util.i1
    public final int characteristics() {
        return 17728;
    }

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.b(this, consumer);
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
        return j$.util.c.i(this, consumer);
    }

    @Override // j$.util.i1
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public x(long j6, long j7, int i6, int i7) {
        this.f12439a = j6;
        this.f12440b = j7;
        this.f12441c = i6;
        this.f12442d = i7;
    }

    @Override // j$.util.z0, j$.util.f1, j$.util.i1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final x trySplit() {
        long j6 = this.f12439a;
        long j7 = (this.f12440b + j6) >>> 1;
        if (j7 <= j6) {
            return null;
        }
        this.f12439a = j7;
        return new x(j6, j7, this.f12441c, this.f12442d);
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        return this.f12440b - this.f12439a;
    }

    @Override // j$.util.f1
    public final boolean tryAdvance(IntConsumer intConsumer) {
        intConsumer.getClass();
        long j6 = this.f12439a;
        if (j6 >= this.f12440b) {
            return false;
        }
        intConsumer.accept(ThreadLocalRandom.current().b(this.f12441c, this.f12442d));
        this.f12439a = j6 + 1;
        return true;
    }

    @Override // j$.util.f1
    public final void forEachRemaining(IntConsumer intConsumer) {
        intConsumer.getClass();
        long j6 = this.f12439a;
        long j7 = this.f12440b;
        if (j6 < j7) {
            this.f12439a = j7;
            ThreadLocalRandom current = ThreadLocalRandom.current();
            do {
                intConsumer.accept(current.b(this.f12441c, this.f12442d));
                j6++;
            } while (j6 < j7);
        }
    }
}
