package x5;

import G4.j;
import Y2.U4;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class e extends b {

    /* renamed from: W, reason: collision with root package name */
    public final transient byte[][] f12631W;

    /* renamed from: X, reason: collision with root package name */
    public final transient int[] f12632X;

    public e(byte[][] bArr, int[] iArr) {
        super(b.f12617V.f12618S);
        this.f12631W = bArr;
        this.f12632X = iArr;
    }

    private final Object writeReplace() {
        return new b(g());
    }

    @Override // x5.b
    public final int a() {
        return this.f12632X[this.f12631W.length - 1];
    }

    @Override // x5.b
    public final String b() {
        return new b(g()).b();
    }

    @Override // x5.b
    public final byte[] c() {
        return g();
    }

    @Override // x5.b
    public final byte d(int i5) {
        byte[][] bArr = this.f12631W;
        int length = bArr.length - 1;
        int[] iArr = this.f12632X;
        U4.b(iArr[length], i5, 1L);
        int b2 = y5.b.b(this, i5);
        return bArr[b2][(i5 - (b2 == 0 ? 0 : iArr[b2 - 1])) + iArr[bArr.length + b2]];
    }

    @Override // x5.b
    public final boolean e(int i5, byte[] other, int i6, int i7) {
        l.f(other, "other");
        if (i5 < 0 || i5 > a() - i7 || i6 < 0 || i6 > other.length - i7) {
            return false;
        }
        int i8 = i7 + i5;
        int b2 = y5.b.b(this, i5);
        while (i5 < i8) {
            int[] iArr = this.f12632X;
            int i9 = b2 == 0 ? 0 : iArr[b2 - 1];
            int i10 = iArr[b2] - i9;
            byte[][] bArr = this.f12631W;
            int i11 = iArr[bArr.length + b2];
            int min = Math.min(i8, i10 + i9) - i5;
            if (!U4.a((i5 - i9) + i11, i6, min, bArr[b2], other)) {
                return false;
            }
            i6 += min;
            i5 += min;
            b2++;
        }
        return true;
    }

    @Override // x5.b
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return bVar.a() == a() && f(bVar, a());
    }

    @Override // x5.b
    public final boolean f(b other, int i5) {
        l.f(other, "other");
        if (a() - i5 >= 0) {
            int b2 = y5.b.b(this, 0);
            int i6 = 0;
            int i7 = 0;
            while (i6 < i5) {
                int[] iArr = this.f12632X;
                int i8 = b2 == 0 ? 0 : iArr[b2 - 1];
                int i9 = iArr[b2] - i8;
                byte[][] bArr = this.f12631W;
                int i10 = iArr[bArr.length + b2];
                int min = Math.min(i5, i9 + i8) - i6;
                if (other.e(i7, bArr[b2], (i6 - i8) + i10, min)) {
                    i7 += min;
                    i6 += min;
                    b2++;
                }
            }
            return true;
        }
        return false;
    }

    public final byte[] g() {
        byte[] bArr = new byte[a()];
        byte[][] bArr2 = this.f12631W;
        int length = bArr2.length;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < length) {
            int[] iArr = this.f12632X;
            int i8 = iArr[length + i5];
            int i9 = iArr[i5];
            int i10 = i9 - i6;
            j.d(i7, i8, i8 + i10, bArr2[i5], bArr);
            i7 += i10;
            i5++;
            i6 = i9;
        }
        return bArr;
    }

    @Override // x5.b
    public final int hashCode() {
        int i5 = this.f12619T;
        if (i5 != 0) {
            return i5;
        }
        byte[][] bArr = this.f12631W;
        int length = bArr.length;
        int i6 = 0;
        int i7 = 1;
        int i8 = 0;
        while (i6 < length) {
            int[] iArr = this.f12632X;
            int i9 = iArr[length + i6];
            int i10 = iArr[i6];
            byte[] bArr2 = bArr[i6];
            int i11 = (i10 - i8) + i9;
            while (i9 < i11) {
                i7 = (i7 * 31) + bArr2[i9];
                i9++;
            }
            i6++;
            i8 = i10;
        }
        this.f12619T = i7;
        return i7;
    }

    @Override // x5.b
    public final String toString() {
        return new b(g()).toString();
    }
}
