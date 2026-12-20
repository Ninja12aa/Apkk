package p107gc;

/* JADX INFO: renamed from: gc.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2791p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L4 f28368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2719d0 f28369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2719d0[] f28370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2719d0[] f28371d;

    public C2791p0(L4 l9, C2719d0 c2719d0) {
        int i10;
        L4 l10;
        L4 l11;
        int iE;
        int i11;
        int[] iArr;
        C2719d0 c2719d1 = c2719d0;
        this.f28368a = l9;
        this.f28369b = c2719d1;
        int[] iArr2 = c2719d1.f28183c;
        int i12 = 1;
        int length = iArr2.length - 1;
        int i13 = -1;
        length = iArr2[length] == 0 ? -1 : length;
        this.f28370c = new C2719d0[length];
        int i14 = 0;
        int i15 = 0;
        while (true) {
            i10 = length >> 1;
            l10 = this.f28368a;
            if (i15 >= i10) {
                break;
            }
            int i16 = i15 << 1;
            int[] iArr3 = new int[i16 + 1];
            iArr3[i16] = 1;
            this.f28370c[i15] = new C2719d0(l10, iArr3);
            i15++;
        }
        while (i10 < length) {
            int i17 = i10 << 1;
            int[] iArr4 = new int[i17 + 1];
            iArr4[i17] = i12;
            C2719d0 c2719d2 = new C2719d0(l10, iArr4);
            C2719d0[] c2719d0Arr = this.f28370c;
            int[] iArr5 = c2719d2.f28183c;
            int[] iArr6 = c2719d1.f28183c;
            int iA = C2719d0.a(iArr6);
            if (iA == i13) {
                throw new ArithmeticException("Division by zero");
            }
            int length2 = iArr5.length;
            int[] iArrD = new int[length2];
            int iA2 = C2719d0.a(iArr6);
            int i18 = iA2 == i13 ? i14 : iArr6[iA2];
            L4 l12 = c2719d2.f28181a;
            int iA3 = l12.a(i18);
            System.arraycopy(iArr5, i14, iArrD, i14, length2);
            while (iA <= C2719d0.a(iArrD)) {
                int iA4 = C2719d0.a(iArrD);
                int iB = C2813t.b(iA4 == i13 ? i14 : iArrD[iA4], iA3, l12.f27865b);
                int iA5 = C2719d0.a(iArrD) - iA;
                int iA6 = C2719d0.a(iArr6);
                if (iA6 == i13) {
                    iArr = new int[1];
                    i11 = 0;
                } else {
                    int[] iArr7 = new int[iA6 + iA5 + 1];
                    i11 = 0;
                    System.arraycopy(iArr6, 0, iArr7, iA5, iA6 + 1);
                    iArr = iArr7;
                }
                iArrD = c2719d2.d(c2719d2.c(iArr, iB), iArrD);
                i14 = i11;
                i13 = -1;
            }
            c2719d0Arr[i10] = new C2719d0(l12, iArrD);
            i10++;
            c2719d1 = c2719d0;
            i14 = i14;
            i12 = 1;
            i13 = -1;
        }
        int i19 = i14;
        int[] iArr8 = this.f28369b.f28183c;
        int length3 = iArr8.length - 1;
        length3 = iArr8[length3] == 0 ? -1 : length3;
        C2719d0[] c2719d0Arr2 = new C2719d0[length3];
        int i20 = length3 - 1;
        for (int i21 = i20; i21 >= 0; i21--) {
            c2719d0Arr2[i21] = new C2719d0(this.f28370c[i21]);
        }
        this.f28371d = new C2719d0[length3];
        while (true) {
            l11 = this.f28368a;
            if (i20 < 0) {
                break;
            }
            this.f28371d[i20] = new C2719d0(l11, i20);
            i20--;
        }
        for (int i22 = i19; i22 < length3; i22++) {
            if (c2719d0Arr2[i22].e(i22) == 0) {
                int i23 = i22 + 1;
                int i24 = i19;
                while (i23 < length3) {
                    if (c2719d0Arr2[i23].e(i22) != 0) {
                        C2719d0 c2719d3 = c2719d0Arr2[i22];
                        c2719d0Arr2[i22] = c2719d0Arr2[i23];
                        c2719d0Arr2[i23] = c2719d3;
                        C2719d0[] c2719d0Arr3 = this.f28371d;
                        C2719d0 c2719d4 = c2719d0Arr3[i22];
                        c2719d0Arr3[i22] = c2719d0Arr3[i23];
                        c2719d0Arr3[i23] = c2719d4;
                        i23 = length3;
                        i24 = 1;
                    }
                    i23++;
                }
                if (i24 == 0) {
                    throw new ArithmeticException("Squaring matrix is not invertible.");
                }
            }
            int iA7 = l11.a(c2719d0Arr2[i22].e(i22));
            C2719d0 c2719d5 = c2719d0Arr2[i22];
            if (!c2719d5.f28181a.b(iA7)) {
                throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
            }
            c2719d5.f28183c = c2719d5.c(c2719d5.f28183c, iA7);
            c2719d5.b();
            C2719d0 c2719d6 = this.f28371d[i22];
            if (!c2719d6.f28181a.b(iA7)) {
                throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
            }
            c2719d6.f28183c = c2719d6.c(c2719d6.f28183c, iA7);
            c2719d6.b();
            for (int i25 = i19; i25 < length3; i25++) {
                if (i25 != i22 && (iE = c2719d0Arr2[i25].e(i22)) != 0) {
                    C2719d0 c2719d7 = c2719d0Arr2[i22];
                    L4 l13 = c2719d7.f28181a;
                    if (!l13.b(iE)) {
                        throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
                    }
                    C2719d0 c2719d8 = new C2719d0(l13, c2719d7.c(c2719d7.f28183c, iE));
                    C2719d0 c2719d9 = this.f28371d[i22];
                    L4 l14 = c2719d9.f28181a;
                    if (!l14.b(iE)) {
                        throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
                    }
                    C2719d0 c2719d10 = new C2719d0(l14, c2719d9.c(c2719d9.f28183c, iE));
                    C2719d0 c2719d11 = c2719d0Arr2[i25];
                    c2719d11.f28183c = c2719d11.d(c2719d11.f28183c, c2719d8.f28183c);
                    c2719d11.b();
                    C2719d0 c2719d12 = this.f28371d[i25];
                    c2719d12.f28183c = c2719d12.d(c2719d12.f28183c, c2719d10.f28183c);
                    c2719d12.b();
                }
            }
        }
    }
}
