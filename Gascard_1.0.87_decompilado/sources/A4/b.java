package A4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f44a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(B4.b bVar, int i6, int i7) {
        for (int i8 = 0; i8 < i7; i8 += 2) {
            int i9 = i6 - i8;
            int i10 = i9;
            while (true) {
                int i11 = i6 + i8;
                if (i10 <= i11) {
                    bVar.b(i10, i9);
                    bVar.b(i10, i11);
                    bVar.b(i9, i10);
                    bVar.b(i11, i10);
                    i10++;
                }
            }
        }
        int i12 = i6 - i7;
        bVar.b(i12, i12);
        int i13 = i12 + 1;
        bVar.b(i13, i12);
        bVar.b(i12, i13);
        int i14 = i6 + i7;
        bVar.b(i14, i12);
        bVar.b(i14, i13);
        bVar.b(i14, i14 - 1);
    }

    public static B4.a b(B4.a aVar, int i6, int i7) {
        C4.a aVar2;
        int i8;
        int i9 = aVar.f664L / i7;
        if (i7 != 4) {
            if (i7 != 6) {
                if (i7 != 8) {
                    if (i7 != 10) {
                        if (i7 == 12) {
                            aVar2 = C4.a.f715g;
                        } else {
                            throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i7)));
                        }
                    } else {
                        aVar2 = C4.a.f716h;
                    }
                } else {
                    aVar2 = C4.a.f719l;
                }
            } else {
                aVar2 = C4.a.f717i;
            }
        } else {
            aVar2 = C4.a.j;
        }
        io.sentry.internal.debugmeta.b bVar = new io.sentry.internal.debugmeta.b(aVar2);
        int i10 = i6 / i7;
        int[] iArr = new int[i10];
        int i11 = aVar.f664L / i7;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = 0;
            for (int i14 = 0; i14 < i7; i14++) {
                if (aVar.d((i12 * i7) + i14)) {
                    i8 = 1 << ((i7 - i14) - 1);
                } else {
                    i8 = 0;
                }
                i13 |= i8;
            }
            iArr[i12] = i13;
        }
        bVar.y(iArr, i10 - i9);
        B4.a aVar3 = new B4.a();
        aVar3.b(0, i6 % i7);
        for (int i15 = 0; i15 < i10; i15++) {
            aVar3.b(iArr[i15], i7);
        }
        return aVar3;
    }

    public static B4.a c(B4.a aVar, int i6) {
        B4.a aVar2 = new B4.a();
        int i7 = aVar.f664L;
        int i8 = (1 << i6) - 2;
        int i9 = 0;
        while (i9 < i7) {
            int i10 = 0;
            for (int i11 = 0; i11 < i6; i11++) {
                int i12 = i9 + i11;
                if (i12 >= i7 || aVar.d(i12)) {
                    i10 |= 1 << ((i6 - 1) - i11);
                }
            }
            int i13 = i10 & i8;
            if (i13 == i8) {
                aVar2.b(i13, i6);
            } else if (i13 == 0) {
                aVar2.b(i10 | 1, i6);
            } else {
                aVar2.b(i10, i6);
                i9 += i6;
            }
            i9--;
            i9 += i6;
        }
        return aVar2;
    }
}
