package p107gc;

/* JADX INFO: renamed from: gc.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2738g1 extends C2767l0 {
    public C2738g1(H h10) {
        if (h10 instanceof AbstractC2790p) {
            throw new IllegalArgumentException("CTSBlockCipher can only accept ECB, or CBC ciphers");
        }
        this.f28320d = h10;
        this.f28317a = new byte[h10.c() * 2];
        this.f28318b = 0;
    }

    @Override // p107gc.C2767l0
    public final int a(int i10) {
        return i10 + this.f28318b;
    }

    @Override // p107gc.C2767l0
    public final int b(int i10, byte[] bArr) {
        if (this.f28318b + i10 > bArr.length) {
            throw new O3("output buffer to small in doFinal");
        }
        int iC = this.f28320d.c();
        int i11 = this.f28318b;
        int i12 = i11 - iC;
        byte[] bArr2 = new byte[iC];
        if (this.f28319c) {
            if (i11 < iC) {
                throw new Q0("need at least one block of input for CTS");
            }
            this.f28320d.a(0, 0, this.f28317a, bArr2);
            int i13 = this.f28318b;
            if (i13 > iC) {
                while (true) {
                    byte[] bArr3 = this.f28317a;
                    if (i13 == bArr3.length) {
                        break;
                    }
                    bArr3[i13] = bArr2[i13 - iC];
                    i13++;
                }
                for (int i14 = iC; i14 != this.f28318b; i14++) {
                    byte[] bArr4 = this.f28317a;
                    bArr4[i14] = (byte) (bArr4[i14] ^ bArr2[i14 - iC]);
                }
                H h10 = this.f28320d;
                if (h10 instanceof D0) {
                    ((D0) h10).f27657e.a(iC, i10, this.f28317a, bArr);
                } else {
                    h10.a(iC, i10, this.f28317a, bArr);
                }
                System.arraycopy(bArr2, 0, bArr, i10 + iC, i12);
            } else {
                System.arraycopy(bArr2, 0, bArr, i10, iC);
            }
        } else {
            if (i11 < iC) {
                throw new Q0("need at least one block of input for CTS");
            }
            byte[] bArr5 = new byte[iC];
            if (i11 > iC) {
                H h11 = this.f28320d;
                if (h11 instanceof D0) {
                    ((D0) h11).f27657e.a(0, 0, this.f28317a, bArr2);
                } else {
                    h11.a(0, 0, this.f28317a, bArr2);
                }
                for (int i15 = iC; i15 != this.f28318b; i15++) {
                    int i16 = i15 - iC;
                    bArr5[i16] = (byte) (bArr2[i16] ^ this.f28317a[i15]);
                }
                System.arraycopy(this.f28317a, iC, bArr2, 0, i12);
                this.f28320d.a(0, i10, bArr2, bArr);
                System.arraycopy(bArr5, 0, bArr, i10 + iC, i12);
            } else {
                this.f28320d.a(0, 0, this.f28317a, bArr2);
                System.arraycopy(bArr2, 0, bArr, i10, iC);
            }
        }
        int i17 = this.f28318b;
        f();
        return i17;
    }

    @Override // p107gc.C2767l0
    public final int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int iC = this.f28320d.c();
        int iE = e(i11);
        if (iE > 0 && iE + i12 > bArr2.length) {
            throw new O3("output buffer too short");
        }
        byte[] bArr3 = this.f28317a;
        int length = bArr3.length;
        int i13 = this.f28318b;
        int i14 = length - i13;
        int i15 = 0;
        if (i11 > i14) {
            System.arraycopy(bArr, i10, bArr3, i13, i14);
            int iA = this.f28320d.a(0, i12, this.f28317a, bArr2);
            byte[] bArr4 = this.f28317a;
            System.arraycopy(bArr4, iC, bArr4, 0, iC);
            this.f28318b = iC;
            i11 -= i14;
            i10 += i14;
            while (i11 > iC) {
                System.arraycopy(bArr, i10, this.f28317a, this.f28318b, iC);
                iA += this.f28320d.a(0, i12 + iA, this.f28317a, bArr2);
                byte[] bArr5 = this.f28317a;
                System.arraycopy(bArr5, iC, bArr5, 0, iC);
                i11 -= iC;
                i10 += iC;
            }
            i15 = iA;
        }
        System.arraycopy(bArr, i10, this.f28317a, this.f28318b, i11);
        this.f28318b += i11;
        return i15;
    }

    @Override // p107gc.C2767l0
    public final int e(int i10) {
        int i11 = i10 + this.f28318b;
        byte[] bArr = this.f28317a;
        int length = i11 % bArr.length;
        return length == 0 ? i11 - bArr.length : i11 - length;
    }
}
