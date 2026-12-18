package j$.util.stream;

import j$.util.Objects;
import java.util.Comparator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class l6 implements j$.util.i1 {

    /* renamed from: a, reason: collision with root package name */
    public int f12710a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12711b;

    /* renamed from: c, reason: collision with root package name */
    public int f12712c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12713d;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f12714e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u6 f12715f;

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

    public l6(u6 u6Var, int i6, int i7, int i8, int i9) {
        this.f12715f = u6Var;
        this.f12710a = i6;
        this.f12711b = i7;
        this.f12712c = i8;
        this.f12713d = i9;
        Object[][] objArr = u6Var.f12845f;
        this.f12714e = objArr == null ? u6Var.f12844e : objArr[i6];
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        int i6 = this.f12710a;
        int i7 = this.f12713d;
        int i8 = this.f12711b;
        if (i6 == i8) {
            return i7 - this.f12712c;
        }
        long[] jArr = this.f12715f.f12571d;
        return ((jArr[i8] + i7) - jArr[i6]) - this.f12712c;
    }

    @Override // j$.util.i1
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        int i6 = this.f12710a;
        int i7 = this.f12711b;
        if (i6 >= i7 && (i6 != i7 || this.f12712c >= this.f12713d)) {
            return false;
        }
        Object[] objArr = this.f12714e;
        int i8 = this.f12712c;
        this.f12712c = i8 + 1;
        consumer.n(objArr[i8]);
        if (this.f12712c == this.f12714e.length) {
            this.f12712c = 0;
            int i9 = this.f12710a + 1;
            this.f12710a = i9;
            Object[][] objArr2 = this.f12715f.f12845f;
            if (objArr2 != null && i9 <= i7) {
                this.f12714e = objArr2[i9];
            }
        }
        return true;
    }

    @Override // j$.util.i1
    public final void forEachRemaining(Consumer consumer) {
        u6 u6Var;
        Objects.requireNonNull(consumer);
        int i6 = this.f12710a;
        int i7 = this.f12713d;
        int i8 = this.f12711b;
        if (i6 < i8 || (i6 == i8 && this.f12712c < i7)) {
            int i9 = this.f12712c;
            while (true) {
                u6Var = this.f12715f;
                if (i6 >= i8) {
                    break;
                }
                Object[] objArr = u6Var.f12845f[i6];
                while (i9 < objArr.length) {
                    consumer.n(objArr[i9]);
                    i9++;
                }
                i6++;
                i9 = 0;
            }
            Object[] objArr2 = this.f12710a == i8 ? this.f12714e : u6Var.f12845f[i8];
            while (i9 < i7) {
                consumer.n(objArr2[i9]);
                i9++;
            }
            this.f12710a = i8;
            this.f12712c = i7;
        }
    }

    @Override // j$.util.i1
    public final j$.util.i1 trySplit() {
        int i6 = this.f12710a;
        int i7 = this.f12711b;
        if (i6 < i7) {
            int i8 = i7 - 1;
            int i9 = this.f12712c;
            u6 u6Var = this.f12715f;
            l6 l6Var = new l6(u6Var, i6, i8, i9, u6Var.f12845f[i8].length);
            this.f12710a = i7;
            this.f12712c = 0;
            this.f12714e = u6Var.f12845f[i7];
            return l6Var;
        }
        if (i6 != i7) {
            return null;
        }
        int i10 = this.f12712c;
        int i11 = (this.f12713d - i10) / 2;
        if (i11 == 0) {
            return null;
        }
        Object[] objArr = this.f12714e;
        int i12 = i10 + i11;
        j$.util.w1.a(((Object[]) Objects.requireNonNull(objArr)).length, i10, i12);
        j$.util.n1 n1Var = new j$.util.n1(objArr, i10, i12, 1040);
        this.f12712c += i11;
        return n1Var;
    }

    @Override // j$.util.i1
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }
}
