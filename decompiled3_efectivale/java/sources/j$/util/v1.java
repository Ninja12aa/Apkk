package j$.util;

import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class v1 implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f12944a;

    /* renamed from: b, reason: collision with root package name */
    public int f12945b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12946c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12947d;

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        c.c(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return c.d(this);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return c.e(this, i6);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return c.j(this, consumer);
    }

    public v1(long[] jArr, int i6, int i7, int i8) {
        this.f12944a = jArr;
        this.f12945b = i6;
        this.f12946c = i7;
        this.f12947d = i8 | 16448;
    }

    @Override // j$.util.i1
    public final c1 trySplit() {
        int i6 = this.f12945b;
        int i7 = (this.f12946c + i6) >>> 1;
        if (i6 >= i7) {
            return null;
        }
        this.f12945b = i7;
        return new v1(this.f12944a, i6, i7, this.f12947d);
    }

    @Override // j$.util.f1
    public final void forEachRemaining(LongConsumer longConsumer) {
        int i6;
        longConsumer.getClass();
        long[] jArr = this.f12944a;
        int length = jArr.length;
        int i7 = this.f12946c;
        if (length < i7 || (i6 = this.f12945b) < 0) {
            return;
        }
        this.f12945b = i7;
        if (i6 >= i7) {
            return;
        }
        do {
            longConsumer.accept(jArr[i6]);
            i6++;
        } while (i6 < i7);
    }

    @Override // j$.util.f1
    public final boolean tryAdvance(LongConsumer longConsumer) {
        longConsumer.getClass();
        int i6 = this.f12945b;
        if (i6 < 0 || i6 >= this.f12946c) {
            return false;
        }
        this.f12945b = i6 + 1;
        longConsumer.accept(this.f12944a[i6]);
        return true;
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        return this.f12946c - this.f12945b;
    }

    @Override // j$.util.i1
    public final int characteristics() {
        return this.f12947d;
    }

    @Override // j$.util.i1
    public final java.util.Comparator getComparator() {
        if (c.e(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
