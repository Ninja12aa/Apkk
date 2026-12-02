package Y;

import B.AbstractC0025m0;
import java.util.Arrays;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements Cloneable {

    /* renamed from: H, reason: collision with root package name */
    public /* synthetic */ boolean f5245H;

    /* renamed from: L, reason: collision with root package name */
    public /* synthetic */ long[] f5246L;

    /* renamed from: M, reason: collision with root package name */
    public /* synthetic */ Object[] f5247M;

    /* renamed from: Q, reason: collision with root package name */
    public /* synthetic */ int f5248Q;

    public h() {
        int i6;
        int i7 = 4;
        while (true) {
            i6 = 80;
            if (i7 >= 32) {
                break;
            }
            int i8 = (1 << i7) - 12;
            if (80 <= i8) {
                i6 = i8;
                break;
            }
            i7++;
        }
        int i9 = i6 / 8;
        this.f5246L = new long[i9];
        this.f5247M = new Object[i9];
    }

    public final void a(long j, Object obj) {
        Object obj2 = i.f5249a;
        int b6 = Z.a.b(this.f5246L, this.f5248Q, j);
        if (b6 >= 0) {
            this.f5247M[b6] = obj;
            return;
        }
        int i6 = ~b6;
        int i7 = this.f5248Q;
        if (i6 < i7) {
            Object[] objArr = this.f5247M;
            if (objArr[i6] == obj2) {
                this.f5246L[i6] = j;
                objArr[i6] = obj;
                return;
            }
        }
        if (this.f5245H) {
            long[] jArr = this.f5246L;
            if (i7 >= jArr.length) {
                Object[] objArr2 = this.f5247M;
                int i8 = 0;
                for (int i9 = 0; i9 < i7; i9++) {
                    Object obj3 = objArr2[i9];
                    if (obj3 != obj2) {
                        if (i9 != i8) {
                            jArr[i8] = jArr[i9];
                            objArr2[i8] = obj3;
                            objArr2[i9] = null;
                        }
                        i8++;
                    }
                }
                this.f5245H = false;
                this.f5248Q = i8;
                i6 = ~Z.a.b(this.f5246L, i8, j);
            }
        }
        int i10 = this.f5248Q;
        if (i10 >= this.f5246L.length) {
            int i11 = (i10 + 1) * 8;
            int i12 = 4;
            while (true) {
                if (i12 >= 32) {
                    break;
                }
                int i13 = (1 << i12) - 12;
                if (i11 <= i13) {
                    i11 = i13;
                    break;
                }
                i12++;
            }
            int i14 = i11 / 8;
            long[] copyOf = Arrays.copyOf(this.f5246L, i14);
            G5.i.e("copyOf(this, newSize)", copyOf);
            this.f5246L = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f5247M, i14);
            G5.i.e("copyOf(this, newSize)", copyOf2);
            this.f5247M = copyOf2;
        }
        int i15 = this.f5248Q - i6;
        if (i15 != 0) {
            long[] jArr2 = this.f5246L;
            int i16 = i6 + 1;
            G5.i.f("<this>", jArr2);
            System.arraycopy(jArr2, i6, jArr2, i16, i15);
            Object[] objArr3 = this.f5247M;
            AbstractC1728g.d(objArr3, objArr3, i16, i6, this.f5248Q);
        }
        this.f5246L[i6] = j;
        this.f5247M[i6] = obj;
        this.f5248Q++;
    }

    public final Object clone() {
        Object clone = super.clone();
        G5.i.d("null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>", clone);
        h hVar = (h) clone;
        hVar.f5246L = (long[]) this.f5246L.clone();
        hVar.f5247M = (Object[]) this.f5247M.clone();
        return hVar;
    }

    public final String toString() {
        int i6;
        int i7;
        if (this.f5245H) {
            int i8 = this.f5248Q;
            long[] jArr = this.f5246L;
            Object[] objArr = this.f5247M;
            int i9 = 0;
            for (int i10 = 0; i10 < i8; i10++) {
                Object obj = objArr[i10];
                if (obj != i.f5249a) {
                    if (i10 != i9) {
                        jArr[i9] = jArr[i10];
                        objArr[i9] = obj;
                        objArr[i10] = null;
                    }
                    i9++;
                }
            }
            this.f5245H = false;
            this.f5248Q = i9;
        }
        if (this.f5248Q <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f5248Q * 28);
        sb.append('{');
        int i11 = this.f5248Q;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb.append(", ");
            }
            if (i12 >= 0 && i12 < (i6 = this.f5248Q)) {
                if (this.f5245H) {
                    long[] jArr2 = this.f5246L;
                    Object[] objArr2 = this.f5247M;
                    int i13 = 0;
                    for (int i14 = 0; i14 < i6; i14++) {
                        Object obj2 = objArr2[i14];
                        if (obj2 != i.f5249a) {
                            if (i14 != i13) {
                                jArr2[i13] = jArr2[i14];
                                objArr2[i13] = obj2;
                                objArr2[i14] = null;
                            }
                            i13++;
                        }
                    }
                    this.f5245H = false;
                    this.f5248Q = i13;
                }
                sb.append(this.f5246L[i12]);
                sb.append('=');
                if (i12 >= 0 && i12 < (i7 = this.f5248Q)) {
                    if (this.f5245H) {
                        long[] jArr3 = this.f5246L;
                        Object[] objArr3 = this.f5247M;
                        int i15 = 0;
                        for (int i16 = 0; i16 < i7; i16++) {
                            Object obj3 = objArr3[i16];
                            if (obj3 != i.f5249a) {
                                if (i16 != i15) {
                                    jArr3[i15] = jArr3[i16];
                                    objArr3[i15] = obj3;
                                    objArr3[i16] = null;
                                }
                                i15++;
                            }
                        }
                        this.f5245H = false;
                        this.f5248Q = i15;
                    }
                    Object obj4 = this.f5247M[i12];
                    if (obj4 != sb) {
                        sb.append(obj4);
                    } else {
                        sb.append("(this Map)");
                    }
                } else {
                    throw new IllegalArgumentException(AbstractC0025m0.i(i12, "Expected index to be within 0..size()-1, but was ").toString());
                }
            } else {
                throw new IllegalArgumentException(AbstractC0025m0.i(i12, "Expected index to be within 0..size()-1, but was ").toString());
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        G5.i.e("StringBuilder(capacity).…builderAction).toString()", sb2);
        return sb2;
    }
}
