package p107gc;

/* JADX INFO: renamed from: gc.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2767l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f28317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public H f28320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f28321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28322f;

    public C2767l0() {
    }

    public C2767l0(H h10) {
        this.f28320d = h10;
        this.f28317a = new byte[h10.c()];
        boolean z10 = false;
        this.f28318b = 0;
        String strA = h10.a();
        int iIndexOf = strA.indexOf(47) + 1;
        boolean z11 = iIndexOf > 0 && strA.startsWith("PGP", iIndexOf);
        this.f28322f = z11;
        if (z11 || (h10 instanceof AbstractC2790p)) {
            this.f28321e = true;
            return;
        }
        if (iIndexOf > 0 && strA.startsWith("OpenPGP", iIndexOf)) {
            z10 = true;
        }
        this.f28321e = z10;
    }

    public int a(int i10) {
        return i10 + this.f28318b;
    }

    public int b(int i10, byte[] bArr) {
        try {
            int i11 = this.f28318b;
            if (i10 + i11 > bArr.length) {
                throw new O3("output buffer too short for doFinal()");
            }
            int i12 = 0;
            if (i11 != 0) {
                if (!this.f28321e) {
                    throw new Q0("data not block size aligned");
                }
                H h10 = this.f28320d;
                byte[] bArr2 = this.f28317a;
                h10.a(0, 0, bArr2, bArr2);
                int i13 = this.f28318b;
                this.f28318b = 0;
                System.arraycopy(this.f28317a, 0, bArr, i10, i13);
                i12 = i13;
            }
            f();
            return i12;
        } catch (Throwable th) {
            f();
            throw th;
        }
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int iA;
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
        if (i11 > i14) {
            System.arraycopy(bArr, i10, bArr3, i13, i14);
            iA = this.f28320d.a(0, i12, this.f28317a, bArr2);
            this.f28318b = 0;
            i11 -= i14;
            i10 += i14;
            while (i11 > this.f28317a.length) {
                iA += this.f28320d.a(i10, i12 + iA, bArr, bArr2);
                i11 -= iC;
                i10 += iC;
            }
        } else {
            iA = 0;
        }
        System.arraycopy(bArr, i10, this.f28317a, this.f28318b, i11);
        int i15 = this.f28318b + i11;
        this.f28318b = i15;
        byte[] bArr4 = this.f28317a;
        if (i15 != bArr4.length) {
            return iA;
        }
        int iA2 = iA + this.f28320d.a(0, i12 + iA, bArr4, bArr2);
        this.f28318b = 0;
        return iA2;
    }

    public void d(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        this.f28319c = z10;
        f();
        this.f28320d.c(z10, interfaceC2815t1);
    }

    public int e(int i10) {
        int length;
        int i11 = i10 + this.f28318b;
        if (this.f28322f && this.f28319c) {
            length = (i11 % this.f28317a.length) - (this.f28320d.c() + 2);
        } else {
            int length2 = this.f28317a.length;
            length = i11 % length2;
        }
        return i11 - length;
    }

    public final void f() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f28317a;
            if (i10 >= bArr.length) {
                this.f28318b = 0;
                this.f28320d.b();
                return;
            } else {
                bArr[i10] = 0;
                i10++;
            }
        }
    }
}
