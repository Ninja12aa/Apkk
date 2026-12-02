package j$.util;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class n1 implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f12510a;

    /* renamed from: b, reason: collision with root package name */
    public int f12511b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12512c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12513d;

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return c.d(this);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return c.e(this, i6);
    }

    public n1(Object[] objArr, int i6, int i7, int i8) {
        this.f12510a = objArr;
        this.f12511b = i6;
        this.f12512c = i7;
        this.f12513d = i8 | 16448;
    }

    @Override // j$.util.i1
    public final i1 trySplit() {
        int i6 = this.f12511b;
        int i7 = (this.f12512c + i6) >>> 1;
        if (i6 >= i7) {
            return null;
        }
        this.f12511b = i7;
        return new n1(this.f12510a, i6, i7, this.f12513d);
    }

    @Override // j$.util.i1
    public final void forEachRemaining(Consumer consumer) {
        int i6;
        consumer.getClass();
        Object[] objArr = this.f12510a;
        int length = objArr.length;
        int i7 = this.f12512c;
        if (length < i7 || (i6 = this.f12511b) < 0) {
            return;
        }
        this.f12511b = i7;
        if (i6 >= i7) {
            return;
        }
        do {
            consumer.accept(objArr[i6]);
            i6++;
        } while (i6 < i7);
    }

    @Override // j$.util.i1
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        int i6 = this.f12511b;
        if (i6 < 0 || i6 >= this.f12512c) {
            return false;
        }
        this.f12511b = i6 + 1;
        consumer.accept(this.f12510a[i6]);
        return true;
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        return this.f12512c - this.f12511b;
    }

    @Override // j$.util.i1
    public final int characteristics() {
        return this.f12513d;
    }

    @Override // j$.util.i1
    public final java.util.Comparator getComparator() {
        if (c.e(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
