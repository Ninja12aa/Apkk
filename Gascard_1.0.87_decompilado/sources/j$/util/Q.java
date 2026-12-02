package j$.util;

import java.util.Comparator;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class Q implements y {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f10789a;

    /* renamed from: b, reason: collision with root package name */
    public int f10790b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10791c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10792d;

    public Q(int[] iArr, int i6, int i7, int i8) {
        this.f10789a = iArr;
        this.f10790b = i6;
        this.f10791c = i7;
        this.f10792d = i8 | 16448;
    }

    @Override // j$.util.Spliterator
    public final y trySplit() {
        int i6 = this.f10790b;
        int i7 = (this.f10791c + i6) >>> 1;
        if (i6 >= i7) {
            return null;
        }
        this.f10790b = i7;
        return new Q(this.f10789a, i6, i7, this.f10792d);
    }

    @Override // j$.util.y, j$.util.E
    public final void forEachRemaining(IntConsumer intConsumer) {
        int i6;
        intConsumer.getClass();
        int[] iArr = this.f10789a;
        int length = iArr.length;
        int i7 = this.f10791c;
        if (length < i7 || (i6 = this.f10790b) < 0) {
            return;
        }
        this.f10790b = i7;
        if (i6 >= i7) {
            return;
        }
        do {
            intConsumer.accept(iArr[i6]);
            i6++;
        } while (i6 < i7);
    }

    @Override // j$.util.E
    public final boolean tryAdvance(IntConsumer intConsumer) {
        intConsumer.getClass();
        int i6 = this.f10790b;
        if (i6 < 0 || i6 >= this.f10791c) {
            return false;
        }
        this.f10790b = i6 + 1;
        intConsumer.accept(this.f10789a[i6]);
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f10791c - this.f10790b;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f10792d;
    }

    @Override // j$.util.Spliterator
    public final Comparator getComparator() {
        if (hasCharacteristics(4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
