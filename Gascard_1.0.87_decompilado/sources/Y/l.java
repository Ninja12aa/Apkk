package Y;

import java.util.Arrays;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements Cloneable {

    /* renamed from: H, reason: collision with root package name */
    public /* synthetic */ int[] f5260H;

    /* renamed from: L, reason: collision with root package name */
    public /* synthetic */ Object[] f5261L;

    /* renamed from: M, reason: collision with root package name */
    public /* synthetic */ int f5262M;

    public l() {
        int i6;
        int i7 = 4;
        while (true) {
            i6 = 40;
            if (i7 >= 32) {
                break;
            }
            int i8 = (1 << i7) - 12;
            if (40 <= i8) {
                i6 = i8;
                break;
            }
            i7++;
        }
        int i9 = i6 / 4;
        this.f5260H = new int[i9];
        this.f5261L = new Object[i9];
    }

    public final void a(int i6, Object obj) {
        int i7 = this.f5262M;
        if (i7 != 0 && i6 <= this.f5260H[i7 - 1]) {
            c(i6, obj);
            return;
        }
        if (i7 >= this.f5260H.length) {
            int i8 = (i7 + 1) * 4;
            int i9 = 4;
            while (true) {
                if (i9 >= 32) {
                    break;
                }
                int i10 = (1 << i9) - 12;
                if (i8 <= i10) {
                    i8 = i10;
                    break;
                }
                i9++;
            }
            int i11 = i8 / 4;
            int[] copyOf = Arrays.copyOf(this.f5260H, i11);
            G5.i.e("copyOf(this, newSize)", copyOf);
            this.f5260H = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f5261L, i11);
            G5.i.e("copyOf(this, newSize)", copyOf2);
            this.f5261L = copyOf2;
        }
        this.f5260H[i7] = i6;
        this.f5261L[i7] = obj;
        this.f5262M = i7 + 1;
    }

    public final Object b(int i6) {
        Object obj;
        int a6 = Z.a.a(this.f5262M, i6, this.f5260H);
        if (a6 >= 0 && (obj = this.f5261L[a6]) != i.f5250b) {
            return obj;
        }
        return null;
    }

    public final void c(int i6, Object obj) {
        int a6 = Z.a.a(this.f5262M, i6, this.f5260H);
        if (a6 >= 0) {
            this.f5261L[a6] = obj;
            return;
        }
        int i7 = ~a6;
        int i8 = this.f5262M;
        if (i7 < i8) {
            Object[] objArr = this.f5261L;
            if (objArr[i7] == i.f5250b) {
                this.f5260H[i7] = i6;
                objArr[i7] = obj;
                return;
            }
        }
        if (i8 >= this.f5260H.length) {
            int i9 = (i8 + 1) * 4;
            int i10 = 4;
            while (true) {
                if (i10 >= 32) {
                    break;
                }
                int i11 = (1 << i10) - 12;
                if (i9 <= i11) {
                    i9 = i11;
                    break;
                }
                i10++;
            }
            int i12 = i9 / 4;
            int[] copyOf = Arrays.copyOf(this.f5260H, i12);
            G5.i.e("copyOf(this, newSize)", copyOf);
            this.f5260H = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f5261L, i12);
            G5.i.e("copyOf(this, newSize)", copyOf2);
            this.f5261L = copyOf2;
        }
        int i13 = this.f5262M;
        if (i13 - i7 != 0) {
            int[] iArr = this.f5260H;
            int i14 = i7 + 1;
            AbstractC1728g.c(i14, i7, i13, iArr, iArr);
            Object[] objArr2 = this.f5261L;
            AbstractC1728g.d(objArr2, objArr2, i14, i7, this.f5262M);
        }
        this.f5260H[i7] = i6;
        this.f5261L[i7] = obj;
        this.f5262M++;
    }

    public final Object clone() {
        Object clone = super.clone();
        G5.i.d("null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>", clone);
        l lVar = (l) clone;
        lVar.f5260H = (int[]) this.f5260H.clone();
        lVar.f5261L = (Object[]) this.f5261L.clone();
        return lVar;
    }

    public final String toString() {
        int i6 = this.f5262M;
        if (i6 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i6 * 28);
        sb.append('{');
        int i7 = this.f5262M;
        for (int i8 = 0; i8 < i7; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            sb.append(this.f5260H[i8]);
            sb.append('=');
            Object obj = this.f5261L[i8];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        G5.i.e("buffer.toString()", sb2);
        return sb2;
    }
}
