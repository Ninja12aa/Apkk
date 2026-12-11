package W3;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class b implements Cloneable {

    /* renamed from: S, reason: collision with root package name */
    public final int f3627S;

    /* renamed from: T, reason: collision with root package name */
    public final int f3628T;

    /* renamed from: U, reason: collision with root package name */
    public final int f3629U;

    /* renamed from: V, reason: collision with root package name */
    public final int[] f3630V;

    public b(int i5, int i6) {
        if (i5 <= 0 || i6 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f3627S = i5;
        this.f3628T = i6;
        int i7 = (i5 + 31) / 32;
        this.f3629U = i7;
        this.f3630V = new int[i7 * i6];
    }

    public final boolean b(int i5, int i6) {
        return ((this.f3630V[(i5 / 32) + (i6 * this.f3629U)] >>> (i5 & 31)) & 1) != 0;
    }

    public final Object clone() {
        int[] iArr = (int[]) this.f3630V.clone();
        return new b(this.f3627S, this.f3628T, this.f3629U, iArr);
    }

    public final void e(int i5, int i6) {
        int i7 = (i5 / 32) + (i6 * this.f3629U);
        int[] iArr = this.f3630V;
        iArr[i7] = (1 << (i5 & 31)) | iArr[i7];
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f3627S == bVar.f3627S && this.f3628T == bVar.f3628T && this.f3629U == bVar.f3629U && Arrays.equals(this.f3630V, bVar.f3630V);
    }

    public final void f(int i5, int i6, int i7, int i8) {
        if (i6 < 0 || i5 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i8 <= 0 || i7 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i9 = i7 + i5;
        int i10 = i8 + i6;
        if (i10 > this.f3628T || i9 > this.f3627S) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i6 < i10) {
            int i11 = this.f3629U * i6;
            for (int i12 = i5; i12 < i9; i12++) {
                int i13 = (i12 / 32) + i11;
                int[] iArr = this.f3630V;
                iArr[i13] = iArr[i13] | (1 << (i12 & 31));
            }
            i6++;
        }
    }

    public final int hashCode() {
        int i5 = this.f3627S;
        return Arrays.hashCode(this.f3630V) + (((((((i5 * 31) + i5) * 31) + this.f3628T) * 31) + this.f3629U) * 31);
    }

    public final String toString() {
        int i5 = this.f3627S;
        int i6 = this.f3628T;
        StringBuilder sb = new StringBuilder((i5 + 1) * i6);
        for (int i7 = 0; i7 < i6; i7++) {
            for (int i8 = 0; i8 < i5; i8++) {
                sb.append(b(i8, i7) ? "X " : "  ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public b(int i5, int i6, int i7, int[] iArr) {
        this.f3627S = i5;
        this.f3628T = i6;
        this.f3629U = i7;
        this.f3630V = iArr;
    }
}
