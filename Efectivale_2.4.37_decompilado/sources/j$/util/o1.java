package j$.util;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class o1 implements w0 {

    /* renamed from: a, reason: collision with root package name */
    public final double[] f12517a;

    /* renamed from: b, reason: collision with root package name */
    public int f12518b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12519c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12520d;

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        c.a(this, consumer);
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
        return c.h(this, consumer);
    }

    public o1(double[] dArr, int i6, int i7, int i8) {
        this.f12517a = dArr;
        this.f12518b = i6;
        this.f12519c = i7;
        this.f12520d = i8 | 16448;
    }

    @Override // j$.util.i1
    public final w0 trySplit() {
        int i6 = this.f12518b;
        int i7 = (this.f12519c + i6) >>> 1;
        if (i6 >= i7) {
            return null;
        }
        this.f12518b = i7;
        return new o1(this.f12517a, i6, i7, this.f12520d);
    }

    @Override // j$.util.f1
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        int i6;
        doubleConsumer.getClass();
        double[] dArr = this.f12517a;
        int length = dArr.length;
        int i7 = this.f12519c;
        if (length < i7 || (i6 = this.f12518b) < 0) {
            return;
        }
        this.f12518b = i7;
        if (i6 >= i7) {
            return;
        }
        do {
            doubleConsumer.accept(dArr[i6]);
            i6++;
        } while (i6 < i7);
    }

    @Override // j$.util.f1
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        int i6 = this.f12518b;
        if (i6 < 0 || i6 >= this.f12519c) {
            return false;
        }
        this.f12518b = i6 + 1;
        doubleConsumer.accept(this.f12517a[i6]);
        return true;
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        return this.f12519c - this.f12518b;
    }

    @Override // j$.util.i1
    public final int characteristics() {
        return this.f12520d;
    }

    @Override // j$.util.i1
    public final java.util.Comparator getComparator() {
        if (c.e(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
