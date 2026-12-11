package V3;

import U.g;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f3536a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(W3.b bVar, int i5, int i6) {
        for (int i7 = 0; i7 < i6; i7 += 2) {
            int i8 = i5 - i7;
            int i9 = i8;
            while (true) {
                int i10 = i5 + i7;
                if (i9 <= i10) {
                    bVar.e(i9, i8);
                    bVar.e(i9, i10);
                    bVar.e(i8, i9);
                    bVar.e(i10, i9);
                    i9++;
                }
            }
        }
        int i11 = i5 - i6;
        bVar.e(i11, i11);
        int i12 = i11 + 1;
        bVar.e(i12, i11);
        bVar.e(i11, i12);
        int i13 = i5 + i6;
        bVar.e(i13, i11);
        bVar.e(i13, i12);
        bVar.e(i13, i13 - 1);
    }

    public static W3.a b(W3.a aVar, int i5, int i6) {
        X3.a aVar2;
        int i7 = aVar.f3626T / i6;
        if (i6 == 4) {
            aVar2 = X3.a.j;
        } else if (i6 == 6) {
            aVar2 = X3.a.f4031i;
        } else if (i6 == 8) {
            aVar2 = X3.a.f4033l;
        } else if (i6 == 10) {
            aVar2 = X3.a.f4030h;
        } else {
            if (i6 != 12) {
                throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i6)));
            }
            aVar2 = X3.a.f4029g;
        }
        g gVar = new g(aVar2);
        int i8 = i5 / i6;
        int[] iArr = new int[i8];
        int i9 = aVar.f3626T / i6;
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = 0;
            for (int i12 = 0; i12 < i6; i12++) {
                i11 |= aVar.g((i10 * i6) + i12) ? 1 << ((i6 - i12) - 1) : 0;
            }
            iArr[i10] = i11;
        }
        gVar.d(iArr, i8 - i7);
        W3.a aVar3 = new W3.a();
        aVar3.e(0, i5 % i6);
        for (int i13 = 0; i13 < i8; i13++) {
            aVar3.e(iArr[i13], i6);
        }
        return aVar3;
    }

    public static W3.a c(W3.a aVar, int i5) {
        W3.a aVar2 = new W3.a();
        int i6 = aVar.f3626T;
        int i7 = (1 << i5) - 2;
        int i8 = 0;
        while (i8 < i6) {
            int i9 = 0;
            for (int i10 = 0; i10 < i5; i10++) {
                int i11 = i8 + i10;
                if (i11 >= i6 || aVar.g(i11)) {
                    i9 |= 1 << ((i5 - 1) - i10);
                }
            }
            int i12 = i9 & i7;
            if (i12 == i7) {
                aVar2.e(i12, i5);
            } else if (i12 == 0) {
                aVar2.e(i9 | 1, i5);
            } else {
                aVar2.e(i9, i5);
                i8 += i5;
            }
            i8--;
            i8 += i5;
        }
        return aVar2;
    }
}
