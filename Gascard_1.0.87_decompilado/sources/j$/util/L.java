package j$.util;

import java.util.Comparator;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class L implements InterfaceC1352v {

    /* renamed from: a, reason: collision with root package name */
    public final double[] f10785a;

    /* renamed from: b, reason: collision with root package name */
    public int f10786b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10787c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10788d;

    public L(double[] dArr, int i6, int i7, int i8) {
        this.f10785a = dArr;
        this.f10786b = i6;
        this.f10787c = i7;
        this.f10788d = i8 | 16448;
    }

    @Override // j$.util.Spliterator
    public final InterfaceC1352v trySplit() {
        int i6 = this.f10786b;
        int i7 = (this.f10787c + i6) >>> 1;
        if (i6 >= i7) {
            return null;
        }
        this.f10786b = i7;
        return new L(this.f10785a, i6, i7, this.f10788d);
    }

    @Override // j$.util.InterfaceC1352v, j$.util.E
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        int i6;
        doubleConsumer.getClass();
        double[] dArr = this.f10785a;
        int length = dArr.length;
        int i7 = this.f10787c;
        if (length < i7 || (i6 = this.f10786b) < 0) {
            return;
        }
        this.f10786b = i7;
        if (i6 >= i7) {
            return;
        }
        do {
            doubleConsumer.accept(dArr[i6]);
            i6++;
        } while (i6 < i7);
    }

    @Override // j$.util.E
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        int i6 = this.f10786b;
        if (i6 < 0 || i6 >= this.f10787c) {
            return false;
        }
        this.f10786b = i6 + 1;
        doubleConsumer.accept(this.f10785a[i6]);
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f10787c - this.f10786b;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f10788d;
    }

    @Override // j$.util.Spliterator
    public final Comparator getComparator() {
        if (hasCharacteristics(4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
