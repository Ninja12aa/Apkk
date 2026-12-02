package j$.util.stream;

import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.Objects;
import java.util.function.Consumer;

/* renamed from: j$.util.stream.f3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1250f3 implements Spliterator {

    /* renamed from: a, reason: collision with root package name */
    public int f11170a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11171b;

    /* renamed from: c, reason: collision with root package name */
    public int f11172c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11173d;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f11174e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1295o3 f11175f;

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 16464;
    }

    public C1250f3(C1295o3 c1295o3, int i6, int i7, int i8, int i9) {
        this.f11175f = c1295o3;
        this.f11170a = i6;
        this.f11171b = i7;
        this.f11172c = i8;
        this.f11173d = i9;
        Object[][] objArr = c1295o3.f11238f;
        this.f11174e = objArr == null ? c1295o3.f11237e : objArr[i6];
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        int i6 = this.f11170a;
        int i7 = this.f11173d;
        int i8 = this.f11171b;
        if (i6 == i8) {
            return i7 - this.f11172c;
        }
        long[] jArr = this.f11175f.f11147d;
        return ((jArr[i8] + i7) - jArr[i6]) - this.f11172c;
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        int i6 = this.f11170a;
        int i7 = this.f11171b;
        if (i6 >= i7 && (i6 != i7 || this.f11172c >= this.f11173d)) {
            return false;
        }
        Object[] objArr = this.f11174e;
        int i8 = this.f11172c;
        this.f11172c = i8 + 1;
        consumer.accept(objArr[i8]);
        if (this.f11172c == this.f11174e.length) {
            this.f11172c = 0;
            int i9 = this.f11170a + 1;
            this.f11170a = i9;
            Object[][] objArr2 = this.f11175f.f11238f;
            if (objArr2 != null && i9 <= i7) {
                this.f11174e = objArr2[i9];
            }
        }
        return true;
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        C1295o3 c1295o3;
        Objects.requireNonNull(consumer);
        int i6 = this.f11170a;
        int i7 = this.f11173d;
        int i8 = this.f11171b;
        if (i6 < i8 || (i6 == i8 && this.f11172c < i7)) {
            int i9 = this.f11172c;
            while (true) {
                c1295o3 = this.f11175f;
                if (i6 >= i8) {
                    break;
                }
                Object[] objArr = c1295o3.f11238f[i6];
                while (i9 < objArr.length) {
                    consumer.accept(objArr[i9]);
                    i9++;
                }
                i6++;
                i9 = 0;
            }
            Object[] objArr2 = this.f11170a == i8 ? this.f11174e : c1295o3.f11238f[i8];
            while (i9 < i7) {
                consumer.accept(objArr2[i9]);
                i9++;
            }
            this.f11170a = i8;
            this.f11172c = i7;
        }
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        int i6 = this.f11170a;
        int i7 = this.f11171b;
        if (i6 < i7) {
            int i8 = i7 - 1;
            int i9 = this.f11172c;
            C1295o3 c1295o3 = this.f11175f;
            C1250f3 c1250f3 = new C1250f3(c1295o3, i6, i8, i9, c1295o3.f11238f[i8].length);
            this.f11170a = i7;
            this.f11172c = 0;
            this.f11174e = c1295o3.f11238f[i7];
            return c1250f3;
        }
        if (i6 != i7) {
            return null;
        }
        int i10 = this.f11172c;
        int i11 = (this.f11173d - i10) / 2;
        if (i11 == 0) {
            return null;
        }
        Object[] objArr = this.f11174e;
        int i12 = i10 + i11;
        Objects.requireNonNull(objArr);
        Spliterators.a(objArr.length, i10, i12);
        j$.util.K k6 = new j$.util.K(objArr, i10, i12, 1040);
        this.f11172c += i11;
        return k6;
    }
}
