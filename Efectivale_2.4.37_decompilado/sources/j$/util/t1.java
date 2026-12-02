package j$.util;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class t1 implements z0 {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f12932a;

    /* renamed from: b, reason: collision with root package name */
    public int f12933b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12934c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12935d;

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        c.b(this, consumer);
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
        return c.i(this, consumer);
    }

    public t1(int[] iArr, int i6, int i7, int i8) {
        this.f12932a = iArr;
        this.f12933b = i6;
        this.f12934c = i7;
        this.f12935d = i8 | 16448;
    }

    @Override // j$.util.i1
    public final z0 trySplit() {
        int i6 = this.f12933b;
        int i7 = (this.f12934c + i6) >>> 1;
        if (i6 >= i7) {
            return null;
        }
        this.f12933b = i7;
        return new t1(this.f12932a, i6, i7, this.f12935d);
    }

    @Override // j$.util.f1
    public final void forEachRemaining(IntConsumer intConsumer) {
        int i6;
        intConsumer.getClass();
        int[] iArr = this.f12932a;
        int length = iArr.length;
        int i7 = this.f12934c;
        if (length < i7 || (i6 = this.f12933b) < 0) {
            return;
        }
        this.f12933b = i7;
        if (i6 >= i7) {
            return;
        }
        do {
            intConsumer.accept(iArr[i6]);
            i6++;
        } while (i6 < i7);
    }

    @Override // j$.util.f1
    public final boolean tryAdvance(IntConsumer intConsumer) {
        intConsumer.getClass();
        int i6 = this.f12933b;
        if (i6 < 0 || i6 >= this.f12934c) {
            return false;
        }
        this.f12933b = i6 + 1;
        intConsumer.accept(this.f12932a[i6]);
        return true;
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        return this.f12934c - this.f12933b;
    }

    @Override // j$.util.i1
    public final int characteristics() {
        return this.f12935d;
    }

    @Override // j$.util.i1
    public final java.util.Comparator getComparator() {
        if (c.e(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
