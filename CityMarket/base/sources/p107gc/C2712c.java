package p107gc;

/* JADX INFO: renamed from: gc.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2712c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final short[][][] f28152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final short[][][] f28153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final short[][] f28154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final short[] f28155g;

    public C2712c(byte b10, byte b11, short[][][] sArr, short[][][] sArr2, short[][] sArr3, short[] sArr4) {
        int i10 = b10 & 255;
        this.f28149a = i10;
        int i11 = b11 & 255;
        this.f28150b = i11;
        this.f28151c = i11 - i10;
        this.f28152d = sArr;
        this.f28153e = sArr2;
        this.f28154f = sArr3;
        this.f28155g = sArr4;
    }

    public final boolean equals(Object obj) {
        boolean zD;
        boolean zD2;
        if (obj == null || !(obj instanceof C2712c)) {
            return false;
        }
        C2712c c2712c = (C2712c) obj;
        if (this.f28149a != c2712c.f28149a || this.f28150b != c2712c.f28150b || this.f28151c != c2712c.f28151c) {
            return false;
        }
        short[][][] sArr = this.f28152d;
        short[][][] sArr2 = c2712c.f28152d;
        if (sArr.length != sArr2.length) {
            zD = false;
        } else {
            zD = true;
            for (int length = sArr.length - 1; length >= 0; length--) {
                zD &= C2807s.d(sArr[length], sArr2[length]);
            }
        }
        if (!zD) {
            return false;
        }
        short[][][] sArr3 = this.f28153e;
        short[][][] sArr4 = c2712c.f28153e;
        if (sArr3.length != sArr4.length) {
            zD2 = false;
        } else {
            zD2 = true;
            for (int length2 = sArr3.length - 1; length2 >= 0; length2--) {
                zD2 &= C2807s.d(sArr3[length2], sArr4[length2]);
            }
        }
        return zD2 && C2807s.d(this.f28154f, c2712c.f28154f) && C2807s.c(this.f28155g, c2712c.f28155g);
    }

    public final int hashCode() {
        int i10 = ((((this.f28149a * 37) + this.f28150b) * 37) + this.f28151c) * 37;
        short[][][] sArr = this.f28152d;
        int iA = 0;
        for (int i11 = 0; i11 != sArr.length; i11++) {
            iA = (iA * 257) + C2761k0.a(sArr[i11]);
        }
        int i12 = (iA + i10) * 37;
        short[][][] sArr2 = this.f28153e;
        int iA2 = 0;
        for (int i13 = 0; i13 != sArr2.length; i13++) {
            iA2 = (iA2 * 257) + C2761k0.a(sArr2[i13]);
        }
        return C2761k0.g(this.f28155g) + ((C2761k0.a(this.f28154f) + ((iA2 + i12) * 37)) * 37);
    }
}
