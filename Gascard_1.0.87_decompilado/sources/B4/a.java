package B4;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements Cloneable {

    /* renamed from: L, reason: collision with root package name */
    public int f664L = 0;

    /* renamed from: H, reason: collision with root package name */
    public int[] f663H = new int[1];

    public final void a(boolean z3) {
        c(this.f664L + 1);
        if (z3) {
            int[] iArr = this.f663H;
            int i6 = this.f664L;
            int i7 = i6 / 32;
            iArr[i7] = (1 << (i6 & 31)) | iArr[i7];
        }
        this.f664L++;
    }

    public final void b(int i6, int i7) {
        if (i7 >= 0 && i7 <= 32) {
            c(this.f664L + i7);
            while (i7 > 0) {
                boolean z3 = true;
                if (((i6 >> (i7 - 1)) & 1) != 1) {
                    z3 = false;
                }
                a(z3);
                i7--;
            }
            return;
        }
        throw new IllegalArgumentException("Num bits must be between 0 and 32");
    }

    public final void c(int i6) {
        int[] iArr = this.f663H;
        if (i6 > (iArr.length << 5)) {
            int[] iArr2 = new int[(i6 + 31) / 32];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f663H = iArr2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, B4.a] */
    public final Object clone() {
        int[] iArr = (int[]) this.f663H.clone();
        int i6 = this.f664L;
        ?? obj = new Object();
        obj.f663H = iArr;
        obj.f664L = i6;
        return obj;
    }

    public final boolean d(int i6) {
        if (((1 << (i6 & 31)) & this.f663H[i6 / 32]) != 0) {
            return true;
        }
        return false;
    }

    public final int e() {
        return (this.f664L + 7) / 8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f664L != aVar.f664L || !Arrays.equals(this.f663H, aVar.f663H)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f663H) + (this.f664L * 31);
    }

    public final String toString() {
        char c6;
        int i6 = this.f664L;
        StringBuilder sb = new StringBuilder((i6 / 8) + i6 + 1);
        for (int i7 = 0; i7 < this.f664L; i7++) {
            if ((i7 & 7) == 0) {
                sb.append(' ');
            }
            if (d(i7)) {
                c6 = 'X';
            } else {
                c6 = '.';
            }
            sb.append(c6);
        }
        return sb.toString();
    }
}
