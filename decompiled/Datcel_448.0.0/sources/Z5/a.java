package Z5;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class a implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public int[] f8175a;

    /* renamed from: b, reason: collision with root package name */
    public int f8176b;

    public a() {
        this.f8176b = 0;
        this.f8175a = new int[1];
    }

    public final void a(boolean z8) {
        c(this.f8176b + 1);
        if (z8) {
            int[] iArr = this.f8175a;
            int i9 = this.f8176b;
            int i10 = i9 / 32;
            iArr[i10] = (1 << (i9 & 31)) | iArr[i10];
        }
        this.f8176b++;
    }

    public final void b(int i9, int i10) {
        if (i10 < 0 || i10 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        c(this.f8176b + i10);
        while (i10 > 0) {
            boolean z8 = true;
            if (((i9 >> (i10 - 1)) & 1) != 1) {
                z8 = false;
            }
            a(z8);
            i10--;
        }
    }

    public final void c(int i9) {
        int[] iArr = this.f8175a;
        if (i9 > (iArr.length << 5)) {
            int[] iArr2 = new int[(i9 + 31) / 32];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f8175a = iArr2;
        }
    }

    public final Object clone() {
        int[] iArr = (int[]) this.f8175a.clone();
        int i9 = this.f8176b;
        a aVar = new a();
        aVar.f8175a = iArr;
        aVar.f8176b = i9;
        return aVar;
    }

    public final boolean d(int i9) {
        return ((1 << (i9 & 31)) & this.f8175a[i9 / 32]) != 0;
    }

    public final int e(int i9) {
        int i10 = this.f8176b;
        if (i9 >= i10) {
            return i10;
        }
        int i11 = i9 / 32;
        int i12 = (~((1 << (i9 & 31)) - 1)) & this.f8175a[i11];
        while (i12 == 0) {
            i11++;
            int[] iArr = this.f8175a;
            if (i11 == iArr.length) {
                return this.f8176b;
            }
            i12 = iArr[i11];
        }
        int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i12) + (i11 << 5);
        int i13 = this.f8176b;
        return numberOfTrailingZeros > i13 ? i13 : numberOfTrailingZeros;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f8176b == aVar.f8176b && Arrays.equals(this.f8175a, aVar.f8175a);
    }

    public final int f(int i9) {
        int i10 = this.f8176b;
        if (i9 >= i10) {
            return i10;
        }
        int i11 = i9 / 32;
        int i12 = (~((1 << (i9 & 31)) - 1)) & (~this.f8175a[i11]);
        while (i12 == 0) {
            i11++;
            int[] iArr = this.f8175a;
            if (i11 == iArr.length) {
                return this.f8176b;
            }
            i12 = ~iArr[i11];
        }
        int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i12) + (i11 << 5);
        int i13 = this.f8176b;
        return numberOfTrailingZeros > i13 ? i13 : numberOfTrailingZeros;
    }

    public final int g() {
        return (this.f8176b + 7) / 8;
    }

    public final boolean h(int i9, int i10) {
        if (i10 < i9 || i9 < 0 || i10 > this.f8176b) {
            throw new IllegalArgumentException();
        }
        if (i10 != i9) {
            int i11 = i10 - 1;
            int i12 = i9 / 32;
            int i13 = i11 / 32;
            int i14 = i12;
            while (i14 <= i13) {
                if ((((2 << (i14 >= i13 ? 31 & i11 : 31)) - (1 << (i14 > i12 ? 0 : i9 & 31))) & this.f8175a[i14]) != 0) {
                    return false;
                }
                i14++;
            }
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f8175a) + (this.f8176b * 31);
    }

    public final void i() {
        int[] iArr = new int[this.f8175a.length];
        int i9 = (this.f8176b - 1) / 32;
        int i10 = i9 + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            long j9 = this.f8175a[i11];
            long j10 = ((j9 & 1431655765) << 1) | ((j9 >> 1) & 1431655765);
            long j11 = ((j10 & 858993459) << 2) | ((j10 >> 2) & 858993459);
            long j12 = ((j11 & 252645135) << 4) | ((j11 >> 4) & 252645135);
            long j13 = ((j12 & 16711935) << 8) | ((j12 >> 8) & 16711935);
            iArr[i9 - i11] = (int) (((j13 & 65535) << 16) | ((j13 >> 16) & 65535));
        }
        int i12 = this.f8176b;
        int i13 = i10 << 5;
        if (i12 != i13) {
            int i14 = i13 - i12;
            int i15 = iArr[0] >>> i14;
            for (int i16 = 1; i16 < i10; i16++) {
                int i17 = iArr[i16];
                iArr[i16 - 1] = i15 | (i17 << (32 - i14));
                i15 = i17 >>> i14;
            }
            iArr[i9] = i15;
        }
        this.f8175a = iArr;
    }

    public final void j(int i9) {
        int[] iArr = this.f8175a;
        int i10 = i9 / 32;
        iArr[i10] = (1 << (i9 & 31)) | iArr[i10];
    }

    public final String toString() {
        int i9 = this.f8176b;
        StringBuilder sb = new StringBuilder((i9 / 8) + i9 + 1);
        for (int i10 = 0; i10 < this.f8176b; i10++) {
            if ((i10 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(d(i10) ? 'X' : '.');
        }
        return sb.toString();
    }

    public a(int i9) {
        this.f8176b = i9;
        this.f8175a = new int[(i9 + 31) / 32];
    }
}
