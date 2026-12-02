package j$.util.stream;

import j$.util.Objects;
import java.util.Comparator;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public abstract class s6 implements j$.util.f1 {

    /* renamed from: a, reason: collision with root package name */
    public int f12802a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12803b;

    /* renamed from: c, reason: collision with root package name */
    public int f12804c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12805d;

    /* renamed from: e, reason: collision with root package name */
    public Object f12806e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t6 f12807f;

    public abstract void a(int i6, Object obj, Object obj2);

    public abstract j$.util.f1 b(Object obj, int i6, int i7);

    public abstract j$.util.f1 c(int i6, int i7, int i8, int i9);

    @Override // j$.util.i1
    public final int characteristics() {
        return 16464;
    }

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return j$.util.c.d(this);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return j$.util.c.e(this, i6);
    }

    @Override // j$.util.i1
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public s6(t6 t6Var, int i6, int i7, int i8, int i9) {
        this.f12807f = t6Var;
        this.f12802a = i6;
        this.f12803b = i7;
        this.f12804c = i8;
        this.f12805d = i9;
        Object[] objArr = t6Var.f12824f;
        this.f12806e = objArr == null ? t6Var.f12823e : objArr[i6];
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        int i6 = this.f12802a;
        int i7 = this.f12805d;
        int i8 = this.f12803b;
        if (i6 == i8) {
            return i7 - this.f12804c;
        }
        long[] jArr = this.f12807f.f12574d;
        return ((jArr[i8] + i7) - jArr[i6]) - this.f12804c;
    }

    @Override // j$.util.f1
    public final boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        int i6 = this.f12802a;
        int i7 = this.f12803b;
        if (i6 >= i7 && (i6 != i7 || this.f12804c >= this.f12805d)) {
            return false;
        }
        Object obj2 = this.f12806e;
        int i8 = this.f12804c;
        this.f12804c = i8 + 1;
        a(i8, obj2, obj);
        int i9 = this.f12804c;
        Object obj3 = this.f12806e;
        t6 t6Var = this.f12807f;
        if (i9 == t6Var.q(obj3)) {
            this.f12804c = 0;
            int i10 = this.f12802a + 1;
            this.f12802a = i10;
            Object[] objArr = t6Var.f12824f;
            if (objArr != null && i10 <= i7) {
                this.f12806e = objArr[i10];
            }
        }
        return true;
    }

    @Override // j$.util.f1
    public final void forEachRemaining(Object obj) {
        t6 t6Var;
        Objects.requireNonNull(obj);
        int i6 = this.f12802a;
        int i7 = this.f12805d;
        int i8 = this.f12803b;
        if (i6 < i8 || (i6 == i8 && this.f12804c < i7)) {
            int i9 = this.f12804c;
            while (true) {
                t6Var = this.f12807f;
                if (i6 >= i8) {
                    break;
                }
                Object obj2 = t6Var.f12824f[i6];
                t6Var.p(obj2, i9, t6Var.q(obj2), obj);
                i6++;
                i9 = 0;
            }
            t6Var.p(this.f12802a == i8 ? this.f12806e : t6Var.f12824f[i8], i9, i7, obj);
            this.f12802a = i8;
            this.f12804c = i7;
        }
    }

    @Override // j$.util.i1
    public final j$.util.f1 trySplit() {
        int i6 = this.f12802a;
        int i7 = this.f12803b;
        if (i6 < i7) {
            int i8 = i7 - 1;
            int i9 = this.f12804c;
            t6 t6Var = this.f12807f;
            j$.util.f1 c7 = c(i6, i8, i9, t6Var.q(t6Var.f12824f[i8]));
            this.f12802a = i7;
            this.f12804c = 0;
            this.f12806e = t6Var.f12824f[i7];
            return c7;
        }
        if (i6 != i7) {
            return null;
        }
        int i10 = this.f12804c;
        int i11 = (this.f12805d - i10) / 2;
        if (i11 == 0) {
            return null;
        }
        j$.util.f1 b7 = b(this.f12806e, i10, i11);
        this.f12804c += i11;
        return b7;
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    @Override // j$.util.f1, j$.util.i1
    public /* bridge */ /* synthetic */ j$.util.z0 trySplit() {
        return (j$.util.z0) trySplit();
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    @Override // j$.util.f1, j$.util.i1
    public /* bridge */ /* synthetic */ j$.util.c1 trySplit() {
        return (j$.util.c1) trySplit();
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }

    @Override // j$.util.f1, j$.util.i1
    public /* bridge */ /* synthetic */ j$.util.w0 trySplit() {
        return (j$.util.w0) trySplit();
    }
}
