package j$.util.stream;

import j$.util.Objects;
import java.util.Comparator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class l6 implements j$.util.i1 {

    /* renamed from: a, reason: collision with root package name */
    public int f12713a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12714b;

    /* renamed from: c, reason: collision with root package name */
    public int f12715c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12716d;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f12717e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u6 f12718f;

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
        this.f12718f = u6Var;
        this.f12713a = i6;
        this.f12714b = i7;
        this.f12715c = i8;
        this.f12716d = i9;
        Object[][] objArr = u6Var.f12848f;
        this.f12717e = objArr == null ? u6Var.f12847e : objArr[i6];
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        int i6 = this.f12713a;
        int i7 = this.f12716d;
        int i8 = this.f12714b;
        if (i6 == i8) {
            return i7 - this.f12715c;
        }
        long[] jArr = this.f12718f.f12574d;
        return ((jArr[i8] + i7) - jArr[i6]) - this.f12715c;
    }

    @Override // j$.util.i1
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        int i6 = this.f12713a;
        int i7 = this.f12714b;
        if (i6 >= i7 && (i6 != i7 || this.f12715c >= this.f12716d)) {
            return false;
        }
        Object[] objArr = this.f12717e;
        int i8 = this.f12715c;
        this.f12715c = i8 + 1;
        consumer.n(objArr[i8]);
        if (this.f12715c == this.f12717e.length) {
            this.f12715c = 0;
            int i9 = this.f12713a + 1;
            this.f12713a = i9;
            Object[][] objArr2 = this.f12718f.f12848f;
            if (objArr2 != null && i9 <= i7) {
                this.f12717e = objArr2[i9];
            }
        }
        return true;
    }

    @Override // j$.util.i1
    public final void forEachRemaining(Consumer consumer) {
        u6 u6Var;
        Objects.requireNonNull(consumer);
        int i6 = this.f12713a;
        int i7 = this.f12716d;
        int i8 = this.f12714b;
        if (i6 < i8 || (i6 == i8 && this.f12715c < i7)) {
            int i9 = this.f12715c;
            while (true) {
                u6Var = this.f12718f;
                if (i6 >= i8) {
                    break;
                }
                Object[] objArr = u6Var.f12848f[i6];
                while (i9 < objArr.length) {
                    consumer.n(objArr[i9]);
                    i9++;
                }
                i6++;
                i9 = 0;
            }
            Object[] objArr2 = this.f12713a == i8 ? this.f12717e : u6Var.f12848f[i8];
            while (i9 < i7) {
                consumer.n(objArr2[i9]);
                i9++;
            }
            this.f12713a = i8;
            this.f12715c = i7;
        }
    }

    @Override // j$.util.i1
    public final j$.util.i1 trySplit() {
        int i6 = this.f12713a;
        int i7 = this.f12714b;
        if (i6 < i7) {
            int i8 = i7 - 1;
            int i9 = this.f12715c;
            u6 u6Var = this.f12718f;
            l6 l6Var = new l6(u6Var, i6, i8, i9, u6Var.f12848f[i8].length);
            this.f12713a = i7;
            this.f12715c = 0;
            this.f12717e = u6Var.f12848f[i7];
            return l6Var;
        }
        if (i6 != i7) {
            return null;
        }
        int i10 = this.f12715c;
        int i11 = (this.f12716d - i10) / 2;
        if (i11 == 0) {
            return null;
        }
        Object[] objArr = this.f12717e;
        int i12 = i10 + i11;
        j$.util.w1.a(((Object[]) Objects.requireNonNull(objArr)).length, i10, i12);
        j$.util.n1 n1Var = new j$.util.n1(objArr, i10, i12, 1040);
        this.f12715c += i11;
        return n1Var;
    }

    @Override // j$.util.i1
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }
}
