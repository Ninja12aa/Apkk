package h0;

import i0.AbstractC1450a;
import java.util.Arrays;
import kotlin.jvm.internal.l;

/* renamed from: h0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1436g implements Cloneable {

    /* renamed from: S, reason: collision with root package name */
    public /* synthetic */ boolean f9885S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ long[] f9886T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ Object[] f9887U;

    /* renamed from: V, reason: collision with root package name */
    public /* synthetic */ int f9888V;

    public C1436g() {
        int i5;
        int i6 = 4;
        while (true) {
            i5 = 80;
            if (i6 >= 32) {
                break;
            }
            int i7 = (1 << i6) - 12;
            if (80 <= i7) {
                i5 = i7;
                break;
            }
            i6++;
        }
        int i8 = i5 / 8;
        this.f9886T = new long[i8];
        this.f9887U = new Object[i8];
    }

    public final void b() {
        int i5 = this.f9888V;
        Object[] objArr = this.f9887U;
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = null;
        }
        this.f9888V = 0;
        this.f9885S = false;
    }

    public final Object clone() {
        Object clone = super.clone();
        l.d(clone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C1436g c1436g = (C1436g) clone;
        c1436g.f9886T = (long[]) this.f9886T.clone();
        c1436g.f9887U = (Object[]) this.f9887U.clone();
        return c1436g;
    }

    public final Object e(long j) {
        Object obj;
        int b2 = AbstractC1450a.b(this.f9886T, this.f9888V, j);
        if (b2 < 0 || (obj = this.f9887U[b2]) == AbstractC1437h.f9889a) {
            return null;
        }
        return obj;
    }

    public final long f(int i5) {
        int i6;
        if (i5 < 0 || i5 >= (i6 = this.f9888V)) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.f9885S) {
            long[] jArr = this.f9886T;
            Object[] objArr = this.f9887U;
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                Object obj = objArr[i8];
                if (obj != AbstractC1437h.f9889a) {
                    if (i8 != i7) {
                        jArr[i7] = jArr[i8];
                        objArr[i7] = obj;
                        objArr[i8] = null;
                    }
                    i7++;
                }
            }
            this.f9885S = false;
            this.f9888V = i7;
        }
        return this.f9886T[i5];
    }

    public final void g(long j, Object obj) {
        int b2 = AbstractC1450a.b(this.f9886T, this.f9888V, j);
        if (b2 >= 0) {
            this.f9887U[b2] = obj;
            return;
        }
        int i5 = ~b2;
        int i6 = this.f9888V;
        Object obj2 = AbstractC1437h.f9889a;
        if (i5 < i6) {
            Object[] objArr = this.f9887U;
            if (objArr[i5] == obj2) {
                this.f9886T[i5] = j;
                objArr[i5] = obj;
                return;
            }
        }
        if (this.f9885S) {
            long[] jArr = this.f9886T;
            if (i6 >= jArr.length) {
                Object[] objArr2 = this.f9887U;
                int i7 = 0;
                for (int i8 = 0; i8 < i6; i8++) {
                    Object obj3 = objArr2[i8];
                    if (obj3 != obj2) {
                        if (i8 != i7) {
                            jArr[i7] = jArr[i8];
                            objArr2[i7] = obj3;
                            objArr2[i8] = null;
                        }
                        i7++;
                    }
                }
                this.f9885S = false;
                this.f9888V = i7;
                i5 = ~AbstractC1450a.b(this.f9886T, i7, j);
            }
        }
        int i9 = this.f9888V;
        if (i9 >= this.f9886T.length) {
            int i10 = (i9 + 1) * 8;
            int i11 = 4;
            while (true) {
                if (i11 >= 32) {
                    break;
                }
                int i12 = (1 << i11) - 12;
                if (i10 <= i12) {
                    i10 = i12;
                    break;
                }
                i11++;
            }
            int i13 = i10 / 8;
            long[] copyOf = Arrays.copyOf(this.f9886T, i13);
            l.e(copyOf, "copyOf(this, newSize)");
            this.f9886T = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f9887U, i13);
            l.e(copyOf2, "copyOf(this, newSize)");
            this.f9887U = copyOf2;
        }
        int i14 = this.f9888V - i5;
        if (i14 != 0) {
            long[] jArr2 = this.f9886T;
            int i15 = i5 + 1;
            l.f(jArr2, "<this>");
            System.arraycopy(jArr2, i5, jArr2, i15, i14);
            Object[] objArr3 = this.f9887U;
            G4.j.f(i15, i5, this.f9888V, objArr3, objArr3);
        }
        this.f9886T[i5] = j;
        this.f9887U[i5] = obj;
        this.f9888V++;
    }

    public final int h() {
        if (this.f9885S) {
            int i5 = this.f9888V;
            long[] jArr = this.f9886T;
            Object[] objArr = this.f9887U;
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                Object obj = objArr[i7];
                if (obj != AbstractC1437h.f9889a) {
                    if (i7 != i6) {
                        jArr[i6] = jArr[i7];
                        objArr[i6] = obj;
                        objArr[i7] = null;
                    }
                    i6++;
                }
            }
            this.f9885S = false;
            this.f9888V = i6;
        }
        return this.f9888V;
    }

    public final Object i(int i5) {
        int i6;
        if (i5 < 0 || i5 >= (i6 = this.f9888V)) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.f9885S) {
            long[] jArr = this.f9886T;
            Object[] objArr = this.f9887U;
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                Object obj = objArr[i8];
                if (obj != AbstractC1437h.f9889a) {
                    if (i8 != i7) {
                        jArr[i7] = jArr[i8];
                        objArr[i7] = obj;
                        objArr[i8] = null;
                    }
                    i7++;
                }
            }
            this.f9885S = false;
            this.f9888V = i7;
        }
        return this.f9887U[i5];
    }

    public final String toString() {
        if (h() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f9888V * 28);
        sb.append('{');
        int i5 = this.f9888V;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(f(i6));
            sb.append('=');
            Object i7 = i(i6);
            if (i7 != sb) {
                sb.append(i7);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        l.e(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }
}
