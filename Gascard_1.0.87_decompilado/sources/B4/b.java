package B4;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements Cloneable {

    /* renamed from: H, reason: collision with root package name */
    public final int f665H;

    /* renamed from: L, reason: collision with root package name */
    public final int f666L;

    /* renamed from: M, reason: collision with root package name */
    public final int f667M;

    /* renamed from: Q, reason: collision with root package name */
    public final int[] f668Q;

    public b(int i6, int i7) {
        if (i6 > 0 && i7 > 0) {
            this.f665H = i6;
            this.f666L = i7;
            int i8 = (i6 + 31) / 32;
            this.f667M = i8;
            this.f668Q = new int[i8 * i7];
            return;
        }
        throw new IllegalArgumentException("Both dimensions must be greater than 0");
    }

    public final boolean a(int i6, int i7) {
        if (((this.f668Q[(i6 / 32) + (i7 * this.f667M)] >>> (i6 & 31)) & 1) != 0) {
            return true;
        }
        return false;
    }

    public final void b(int i6, int i7) {
        int i8 = (i6 / 32) + (i7 * this.f667M);
        int[] iArr = this.f668Q;
        iArr[i8] = (1 << (i6 & 31)) | iArr[i8];
    }

    public final void c(int i6, int i7, int i8, int i9) {
        if (i7 >= 0 && i6 >= 0) {
            if (i9 > 0 && i8 > 0) {
                int i10 = i8 + i6;
                int i11 = i9 + i7;
                if (i11 <= this.f666L && i10 <= this.f665H) {
                    while (i7 < i11) {
                        int i12 = this.f667M * i7;
                        for (int i13 = i6; i13 < i10; i13++) {
                            int i14 = (i13 / 32) + i12;
                            int[] iArr = this.f668Q;
                            iArr[i14] = iArr[i14] | (1 << (i13 & 31));
                        }
                        i7++;
                    }
                    return;
                }
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        throw new IllegalArgumentException("Left and top must be nonnegative");
    }

    public final Object clone() {
        return new b(this.f665H, this.f666L, this.f667M, (int[]) this.f668Q.clone());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f665H != bVar.f665H || this.f666L != bVar.f666L || this.f667M != bVar.f667M || !Arrays.equals(this.f668Q, bVar.f668Q)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6 = this.f665H;
        return Arrays.hashCode(this.f668Q) + (((((((i6 * 31) + i6) * 31) + this.f666L) * 31) + this.f667M) * 31);
    }

    public final String toString() {
        String str;
        int i6 = this.f665H;
        int i7 = this.f666L;
        StringBuilder sb = new StringBuilder((i6 + 1) * i7);
        for (int i8 = 0; i8 < i7; i8++) {
            for (int i9 = 0; i9 < i6; i9++) {
                if (a(i9, i8)) {
                    str = "X ";
                } else {
                    str = "  ";
                }
                sb.append(str);
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public b(int i6, int i7, int i8, int[] iArr) {
        this.f665H = i6;
        this.f666L = i7;
        this.f667M = i8;
        this.f668Q = iArr;
    }
}
