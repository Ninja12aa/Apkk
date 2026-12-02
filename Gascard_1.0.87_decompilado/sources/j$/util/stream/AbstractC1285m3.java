package j$.util.stream;

import j$.util.InterfaceC1352v;
import java.util.Objects;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* renamed from: j$.util.stream.m3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1285m3 implements j$.util.E {

    /* renamed from: a, reason: collision with root package name */
    public int f11218a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11219b;

    /* renamed from: c, reason: collision with root package name */
    public int f11220c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11221d;

    /* renamed from: e, reason: collision with root package name */
    public Object f11222e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC1290n3 f11223f;

    public abstract void a(int i6, Object obj, Object obj2);

    public abstract j$.util.E b(Object obj, int i6, int i7);

    public abstract j$.util.E c(int i6, int i7, int i8, int i9);

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 16464;
    }

    public AbstractC1285m3(AbstractC1290n3 abstractC1290n3, int i6, int i7, int i8, int i9) {
        this.f11223f = abstractC1290n3;
        this.f11218a = i6;
        this.f11219b = i7;
        this.f11220c = i8;
        this.f11221d = i9;
        Object[] objArr = abstractC1290n3.f11231f;
        this.f11222e = objArr == null ? abstractC1290n3.f11230e : objArr[i6];
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        int i6 = this.f11218a;
        int i7 = this.f11221d;
        int i8 = this.f11219b;
        if (i6 == i8) {
            return i7 - this.f11220c;
        }
        long[] jArr = this.f11223f.f11147d;
        return ((jArr[i8] + i7) - jArr[i6]) - this.f11220c;
    }

    @Override // j$.util.E
    public final boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        int i6 = this.f11218a;
        int i7 = this.f11219b;
        if (i6 >= i7 && (i6 != i7 || this.f11220c >= this.f11221d)) {
            return false;
        }
        Object obj2 = this.f11222e;
        int i8 = this.f11220c;
        this.f11220c = i8 + 1;
        a(i8, obj2, obj);
        int i9 = this.f11220c;
        Object obj3 = this.f11222e;
        AbstractC1290n3 abstractC1290n3 = this.f11223f;
        if (i9 == abstractC1290n3.q(obj3)) {
            this.f11220c = 0;
            int i10 = this.f11218a + 1;
            this.f11218a = i10;
            Object[] objArr = abstractC1290n3.f11231f;
            if (objArr != null && i10 <= i7) {
                this.f11222e = objArr[i10];
            }
        }
        return true;
    }

    @Override // j$.util.E
    public final void forEachRemaining(Object obj) {
        AbstractC1290n3 abstractC1290n3;
        Objects.requireNonNull(obj);
        int i6 = this.f11218a;
        int i7 = this.f11221d;
        int i8 = this.f11219b;
        if (i6 < i8 || (i6 == i8 && this.f11220c < i7)) {
            int i9 = this.f11220c;
            while (true) {
                abstractC1290n3 = this.f11223f;
                if (i6 >= i8) {
                    break;
                }
                Object obj2 = abstractC1290n3.f11231f[i6];
                abstractC1290n3.p(obj2, i9, abstractC1290n3.q(obj2), obj);
                i6++;
                i9 = 0;
            }
            abstractC1290n3.p(this.f11218a == i8 ? this.f11222e : abstractC1290n3.f11231f[i8], i9, i7, obj);
            this.f11218a = i8;
            this.f11220c = i7;
        }
    }

    @Override // j$.util.Spliterator
    public final j$.util.E trySplit() {
        int i6 = this.f11218a;
        int i7 = this.f11219b;
        if (i6 < i7) {
            int i8 = i7 - 1;
            int i9 = this.f11220c;
            AbstractC1290n3 abstractC1290n3 = this.f11223f;
            j$.util.E c6 = c(i6, i8, i9, abstractC1290n3.q(abstractC1290n3.f11231f[i8]));
            this.f11218a = i7;
            this.f11220c = 0;
            this.f11222e = abstractC1290n3.f11231f[i7];
            return c6;
        }
        if (i6 != i7) {
            return null;
        }
        int i10 = this.f11220c;
        int i11 = (this.f11221d - i10) / 2;
        if (i11 == 0) {
            return null;
        }
        j$.util.E b6 = b(this.f11222e, i10, i11);
        this.f11220c += i11;
        return b6;
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    @Override // j$.util.E, j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.y trySplit() {
        return (j$.util.y) trySplit();
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    @Override // j$.util.E, j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.B trySplit() {
        return (j$.util.B) trySplit();
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }

    @Override // j$.util.E, j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC1352v trySplit() {
        return (InterfaceC1352v) trySplit();
    }
}
