package j$.util;

import java.util.Comparator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class K implements Spliterator {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f10781a;

    /* renamed from: b, reason: collision with root package name */
    public int f10782b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10783c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10784d;

    public K(Object[] objArr, int i6, int i7, int i8) {
        this.f10781a = objArr;
        this.f10782b = i6;
        this.f10783c = i7;
        this.f10784d = i8 | 16448;
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        int i6 = this.f10782b;
        int i7 = (this.f10783c + i6) >>> 1;
        if (i6 >= i7) {
            return null;
        }
        this.f10782b = i7;
        return new K(this.f10781a, i6, i7, this.f10784d);
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        int i6;
        consumer.getClass();
        Object[] objArr = this.f10781a;
        int length = objArr.length;
        int i7 = this.f10783c;
        if (length < i7 || (i6 = this.f10782b) < 0) {
            return;
        }
        this.f10782b = i7;
        if (i6 >= i7) {
            return;
        }
        do {
            consumer.accept(objArr[i6]);
            i6++;
        } while (i6 < i7);
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        int i6 = this.f10782b;
        if (i6 < 0 || i6 >= this.f10783c) {
            return false;
        }
        this.f10782b = i6 + 1;
        consumer.accept(this.f10781a[i6]);
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f10783c - this.f10782b;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f10784d;
    }

    @Override // j$.util.Spliterator
    public final Comparator getComparator() {
        if (hasCharacteristics(4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
