package b6;

/* renamed from: b6.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0447b {

    /* renamed from: a, reason: collision with root package name */
    public final C0446a f9471a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f9472b;

    public C0447b(C0446a c0446a, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f9471a = c0446a;
        int length = iArr.length;
        int i9 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f9472b = iArr;
            return;
        }
        while (i9 < length && iArr[i9] == 0) {
            i9++;
        }
        if (i9 == length) {
            this.f9472b = new int[]{0};
            return;
        }
        int i10 = length - i9;
        int[] iArr2 = new int[i10];
        this.f9472b = iArr2;
        System.arraycopy(iArr, i9, iArr2, 0, i10);
    }

    public final C0447b a(C0447b c0447b) {
        C0446a c0446a = c0447b.f9471a;
        C0446a c0446a2 = this.f9471a;
        if (!c0446a2.equals(c0446a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (e()) {
            return c0447b;
        }
        if (c0447b.e()) {
            return this;
        }
        int[] iArr = this.f9472b;
        int length = iArr.length;
        int[] iArr2 = c0447b.f9472b;
        if (length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length2 = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length2);
        for (int i9 = length2; i9 < iArr.length; i9++) {
            iArr3[i9] = iArr2[i9 - length2] ^ iArr[i9];
        }
        return new C0447b(c0446a2, iArr3);
    }

    public final int b(int i9) {
        if (i9 == 0) {
            return c(0);
        }
        int[] iArr = this.f9472b;
        if (i9 != 1) {
            int i10 = iArr[0];
            int length = iArr.length;
            for (int i11 = 1; i11 < length; i11++) {
                i10 = this.f9471a.c(i9, i10) ^ iArr[i11];
            }
            return i10;
        }
        int i12 = 0;
        for (int i13 : iArr) {
            C0446a c0446a = C0446a.f9458h;
            i12 ^= i13;
        }
        return i12;
    }

    public final int c(int i9) {
        return this.f9472b[(r0.length - 1) - i9];
    }

    public final int d() {
        return this.f9472b.length - 1;
    }

    public final boolean e() {
        return this.f9472b[0] == 0;
    }

    public final C0447b f(int i9) {
        C0446a c0446a = this.f9471a;
        if (i9 == 0) {
            return c0446a.f9466c;
        }
        if (i9 == 1) {
            return this;
        }
        int[] iArr = this.f9472b;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr2[i10] = c0446a.c(iArr[i10], i9);
        }
        return new C0447b(c0446a, iArr2);
    }

    public final C0447b g(C0447b c0447b) {
        C0446a c0446a = c0447b.f9471a;
        C0446a c0446a2 = this.f9471a;
        if (!c0446a2.equals(c0446a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (e() || c0447b.e()) {
            return c0446a2.f9466c;
        }
        int[] iArr = this.f9472b;
        int length = iArr.length;
        int[] iArr2 = c0447b.f9472b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = iArr[i9];
            for (int i11 = 0; i11 < length2; i11++) {
                int i12 = i9 + i11;
                iArr3[i12] = iArr3[i12] ^ c0446a2.c(i10, iArr2[i11]);
            }
        }
        return new C0447b(c0446a2, iArr3);
    }

    public final C0447b h(int i9, int i10) {
        if (i9 < 0) {
            throw new IllegalArgumentException();
        }
        C0446a c0446a = this.f9471a;
        if (i10 == 0) {
            return c0446a.f9466c;
        }
        int[] iArr = this.f9472b;
        int length = iArr.length;
        int[] iArr2 = new int[i9 + length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr2[i11] = c0446a.c(iArr[i11], i10);
        }
        return new C0447b(c0446a, iArr2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(d() * 8);
        for (int d4 = d(); d4 >= 0; d4--) {
            int c3 = c(d4);
            if (c3 != 0) {
                if (c3 < 0) {
                    sb.append(" - ");
                    c3 = -c3;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (d4 == 0 || c3 != 1) {
                    C0446a c0446a = this.f9471a;
                    if (c3 == 0) {
                        c0446a.getClass();
                        throw new IllegalArgumentException();
                    }
                    int i9 = c0446a.f9465b[c3];
                    if (i9 == 0) {
                        sb.append('1');
                    } else if (i9 == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(i9);
                    }
                }
                if (d4 != 0) {
                    if (d4 == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(d4);
                    }
                }
            }
        }
        return sb.toString();
    }
}
