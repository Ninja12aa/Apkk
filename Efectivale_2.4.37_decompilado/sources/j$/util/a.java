package j$.util;

import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class a implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final List f12367a;

    /* renamed from: b, reason: collision with root package name */
    public int f12368b;

    /* renamed from: c, reason: collision with root package name */
    public int f12369c;

    @Override // j$.util.i1
    public final int characteristics() {
        return 16464;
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
    public final java.util.Comparator getComparator() {
        throw new IllegalStateException();
    }

    public a(List list) {
        this.f12367a = list;
        this.f12368b = 0;
        this.f12369c = -1;
    }

    public a(a aVar, int i6, int i7) {
        this.f12367a = aVar.f12367a;
        this.f12368b = i6;
        this.f12369c = i7;
    }

    public final int a() {
        List list = this.f12367a;
        int i6 = this.f12369c;
        if (i6 >= 0) {
            return i6;
        }
        int size = list.size();
        this.f12369c = size;
        return size;
    }

    @Override // j$.util.i1
    public final i1 trySplit() {
        int a7 = a();
        int i6 = this.f12368b;
        int i7 = (a7 + i6) >>> 1;
        if (i6 >= i7) {
            return null;
        }
        this.f12368b = i7;
        return new a(this, i6, i7);
    }

    @Override // j$.util.i1
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        int a7 = a();
        int i6 = this.f12368b;
        if (i6 >= a7) {
            return false;
        }
        this.f12368b = i6 + 1;
        try {
            consumer.accept(this.f12367a.get(i6));
            return true;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // j$.util.i1
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        List list = this.f12367a;
        int a7 = a();
        this.f12368b = a7;
        for (int i6 = this.f12368b; i6 < a7; i6++) {
            try {
                consumer.accept(list.get(i6));
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        return a() - this.f12368b;
    }
}
