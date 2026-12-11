package W3;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class a implements Cloneable {

    /* renamed from: T, reason: collision with root package name */
    public int f3626T = 0;

    /* renamed from: S, reason: collision with root package name */
    public int[] f3625S = new int[1];

    public final void b(boolean z2) {
        f(this.f3626T + 1);
        if (z2) {
            int[] iArr = this.f3625S;
            int i5 = this.f3626T;
            int i6 = i5 / 32;
            iArr[i6] = (1 << (i5 & 31)) | iArr[i6];
        }
        this.f3626T++;
    }

    public final Object clone() {
        int[] iArr = (int[]) this.f3625S.clone();
        int i5 = this.f3626T;
        a aVar = new a();
        aVar.f3625S = iArr;
        aVar.f3626T = i5;
        return aVar;
    }

    public final void e(int i5, int i6) {
        if (i6 < 0 || i6 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        f(this.f3626T + i6);
        while (i6 > 0) {
            boolean z2 = true;
            if (((i5 >> (i6 - 1)) & 1) != 1) {
                z2 = false;
            }
            b(z2);
            i6--;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f3626T == aVar.f3626T && Arrays.equals(this.f3625S, aVar.f3625S);
    }

    public final void f(int i5) {
        int[] iArr = this.f3625S;
        if (i5 > (iArr.length << 5)) {
            int[] iArr2 = new int[(i5 + 31) / 32];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f3625S = iArr2;
        }
    }

    public final boolean g(int i5) {
        return ((1 << (i5 & 31)) & this.f3625S[i5 / 32]) != 0;
    }

    public final int h() {
        return (this.f3626T + 7) / 8;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3625S) + (this.f3626T * 31);
    }

    public final String toString() {
        int i5 = this.f3626T;
        StringBuilder sb = new StringBuilder((i5 / 8) + i5 + 1);
        for (int i6 = 0; i6 < this.f3626T; i6++) {
            if ((i6 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(g(i6) ? 'X' : '.');
        }
        return sb.toString();
    }
}
