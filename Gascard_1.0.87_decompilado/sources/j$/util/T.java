package j$.util;

import java.util.Comparator;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class T implements B {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f10803a;

    /* renamed from: b, reason: collision with root package name */
    public int f10804b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10805c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10806d;

    public T(long[] jArr, int i6, int i7, int i8) {
        this.f10803a = jArr;
        this.f10804b = i6;
        this.f10805c = i7;
        this.f10806d = i8 | 16448;
    }

    @Override // j$.util.Spliterator
    public final B trySplit() {
        int i6 = this.f10804b;
        int i7 = (this.f10805c + i6) >>> 1;
        if (i6 >= i7) {
            return null;
        }
        this.f10804b = i7;
        return new T(this.f10803a, i6, i7, this.f10806d);
    }

    @Override // j$.util.B, j$.util.E
    public final void forEachRemaining(LongConsumer longConsumer) {
        int i6;
        longConsumer.getClass();
        long[] jArr = this.f10803a;
        int length = jArr.length;
        int i7 = this.f10805c;
        if (length < i7 || (i6 = this.f10804b) < 0) {
            return;
        }
        this.f10804b = i7;
        if (i6 >= i7) {
            return;
        }
        do {
            longConsumer.accept(jArr[i6]);
            i6++;
        } while (i6 < i7);
    }

    @Override // j$.util.E
    public final boolean tryAdvance(LongConsumer longConsumer) {
        longConsumer.getClass();
        int i6 = this.f10804b;
        if (i6 < 0 || i6 >= this.f10805c) {
            return false;
        }
        this.f10804b = i6 + 1;
        longConsumer.accept(this.f10803a[i6]);
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f10805c - this.f10804b;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f10806d;
    }

    @Override // j$.util.Spliterator
    public final Comparator getComparator() {
        if (hasCharacteristics(4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
