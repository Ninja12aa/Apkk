package p107gc;

/* JADX INFO: renamed from: gc.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2784o extends C2767l0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final N f28357g;

    public C2784o(H h10) {
        this(h10, new Z4());
    }

    public C2784o(H h10, N n10) {
        this.f28320d = h10;
        this.f28357g = n10;
        this.f28317a = new byte[h10.c()];
        this.f28318b = 0;
    }

    @Override // p107gc.C2767l0
    public final int a(int i10) {
        int i11 = i10 + this.f28318b;
        byte[] bArr = this.f28317a;
        int length = i11 % bArr.length;
        if (length != 0) {
            i11 -= length;
        } else if (!this.f28319c) {
            return i11;
        }
        return i11 + bArr.length;
    }

    @Override // p107gc.C2767l0
    public final int b(int i10, byte[] bArr) {
        int iA;
        int iC = this.f28320d.c();
        boolean z10 = this.f28319c;
        N n10 = this.f28357g;
        if (!z10) {
            if (this.f28318b != iC) {
                f();
                throw new Q0("last block incomplete in decryption");
            }
            H h10 = this.f28320d;
            byte[] bArr2 = this.f28317a;
            int iA2 = h10.a(0, 0, bArr2, bArr2);
            this.f28318b = 0;
            try {
                int iC2 = iA2 - n10.c(this.f28317a);
                System.arraycopy(this.f28317a, 0, bArr, i10, iC2);
                return iC2;
            } finally {
                f();
            }
        }
        if (this.f28318b != iC) {
            iA = 0;
        } else {
            if ((iC * 2) + i10 > bArr.length) {
                f();
                throw new O3("output buffer too short");
            }
            iA = this.f28320d.a(0, i10, this.f28317a, bArr);
            this.f28318b = 0;
        }
        n10.a(this.f28318b, this.f28317a);
        int iA3 = this.f28320d.a(0, i10 + iA, this.f28317a, bArr) + iA;
        f();
        return iA3;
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
        int iA = 0;
        if (i11 > i14) {
            System.arraycopy(bArr, i10, bArr3, i13, i14);
            int iA2 = this.f28320d.a(0, i12, this.f28317a, bArr2);
            this.f28318b = 0;
            i11 -= i14;
            i10 += i14;
            iA = iA2;
            while (i11 > this.f28317a.length) {
                iA += this.f28320d.a(i10, i12 + iA, bArr, bArr2);
                i11 -= iC;
                i10 += iC;
            }
        }
        System.arraycopy(bArr, i10, this.f28317a, this.f28318b, i11);
        this.f28318b += i11;
        return iA;
    }

    @Override // p107gc.C2767l0
    public final void d(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        H h10;
        this.f28319c = z10;
        f();
        boolean z11 = interfaceC2815t1 instanceof C2843y;
        N n10 = this.f28357g;
        if (z11) {
            C2843y c2843y = (C2843y) interfaceC2815t1;
            n10.b(c2843y.f28514a);
            h10 = this.f28320d;
            interfaceC2815t1 = c2843y.f28515b;
        } else {
            n10.b(null);
            h10 = this.f28320d;
        }
        h10.c(z10, interfaceC2815t1);
    }

    @Override // p107gc.C2767l0
    public final int e(int i10) {
        int i11 = i10 + this.f28318b;
        byte[] bArr = this.f28317a;
        int length = i11 % bArr.length;
        return length == 0 ? Math.max(0, i11 - bArr.length) : i11 - length;
    }
}
