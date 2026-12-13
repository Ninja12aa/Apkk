package Z5;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class b implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final int f8177a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8178b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8179c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f8180d;

    public b(int i9, int i10) {
        if (i9 <= 0 || i10 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f8177a = i9;
        this.f8178b = i10;
        int i11 = (i9 + 31) / 32;
        this.f8179c = i11;
        this.f8180d = new int[i11 * i10];
    }

    public final void a(int i9, int i10) {
        int i11 = (i9 / 32) + (i10 * this.f8179c);
        int[] iArr = this.f8180d;
        iArr[i11] = (1 << (i9 & 31)) ^ iArr[i11];
    }

    public final boolean b(int i9, int i10) {
        return ((this.f8180d[(i9 / 32) + (i10 * this.f8179c)] >>> (i9 & 31)) & 1) != 0;
    }

    public final int[] c() {
        int[] iArr = this.f8180d;
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i9 = this.f8179c;
        int i10 = length / i9;
        int i11 = (length % i9) << 5;
        int i12 = iArr[length];
        int i13 = 31;
        while ((i12 >>> i13) == 0) {
            i13--;
        }
        return new int[]{i11 + i13, i10};
    }

    public final Object clone() {
        int[] iArr = (int[]) this.f8180d.clone();
        return new b(this.f8177a, this.f8178b, this.f8179c, iArr);
    }

    public final a d(a aVar, int i9) {
        int i10 = aVar.f8176b;
        int i11 = this.f8177a;
        if (i10 < i11) {
            aVar = new a(i11);
        } else {
            int length = aVar.f8175a.length;
            for (int i12 = 0; i12 < length; i12++) {
                aVar.f8175a[i12] = 0;
            }
        }
        int i13 = this.f8179c;
        int i14 = i9 * i13;
        for (int i15 = 0; i15 < i13; i15++) {
            aVar.f8175a[(i15 << 5) / 32] = this.f8180d[i14 + i15];
        }
        return aVar;
    }

    public final int[] e() {
        int[] iArr;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            iArr = this.f8180d;
            if (i10 >= iArr.length || iArr[i10] != 0) {
                break;
            }
            i10++;
        }
        if (i10 == iArr.length) {
            return null;
        }
        int i11 = this.f8179c;
        int i12 = i10 / i11;
        int i13 = (i10 % i11) << 5;
        while ((iArr[i10] << (31 - i9)) == 0) {
            i9++;
        }
        return new int[]{i13 + i9, i12};
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f8177a == bVar.f8177a && this.f8178b == bVar.f8178b && this.f8179c == bVar.f8179c && Arrays.equals(this.f8180d, bVar.f8180d);
    }

    public final void f(int i9, int i10) {
        int i11 = (i9 / 32) + (i10 * this.f8179c);
        int[] iArr = this.f8180d;
        iArr[i11] = (1 << (i9 & 31)) | iArr[i11];
    }

    public final void g(int i9, int i10, int i11, int i12) {
        if (i10 < 0 || i9 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i12 <= 0 || i11 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i13 = i11 + i9;
        int i14 = i12 + i10;
        if (i14 > this.f8178b || i13 > this.f8177a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i10 < i14) {
            int i15 = this.f8179c * i10;
            for (int i16 = i9; i16 < i13; i16++) {
                int i17 = (i16 / 32) + i15;
                int[] iArr = this.f8180d;
                iArr[i17] = iArr[i17] | (1 << (i16 & 31));
            }
            i10++;
        }
    }

    public final int hashCode() {
        int i9 = this.f8177a;
        return Arrays.hashCode(this.f8180d) + (((((((i9 * 31) + i9) * 31) + this.f8178b) * 31) + this.f8179c) * 31);
    }

    public final String toString() {
        int i9 = this.f8177a;
        int i10 = this.f8178b;
        StringBuilder sb = new StringBuilder((i9 + 1) * i10);
        for (int i11 = 0; i11 < i10; i11++) {
            for (int i12 = 0; i12 < i9; i12++) {
                sb.append(b(i12, i11) ? "X " : "  ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public b(int i9, int i10, int i11, int[] iArr) {
        this.f8177a = i9;
        this.f8178b = i10;
        this.f8179c = i11;
        this.f8180d = iArr;
    }
}
