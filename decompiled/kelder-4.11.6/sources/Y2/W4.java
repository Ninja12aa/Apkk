package Y2;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class W4 {
    public static void a(long j, x5.a aVar, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        int i8;
        int i9;
        ArrayList arrayList3;
        long j6;
        int i10;
        int i11 = i5;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i6 >= i7) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i12 = i6; i12 < i7; i12++) {
            if (((x5.b) arrayList4.get(i12)).a() < i11) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        x5.b bVar = (x5.b) arrayList.get(i6);
        x5.b bVar2 = (x5.b) arrayList4.get(i7 - 1);
        if (i11 == bVar.a()) {
            int intValue = ((Number) arrayList5.get(i6)).intValue();
            int i13 = i6 + 1;
            x5.b bVar3 = (x5.b) arrayList4.get(i13);
            i8 = i13;
            i9 = intValue;
            bVar = bVar3;
        } else {
            i8 = i6;
            i9 = -1;
        }
        if (bVar.d(i11) == bVar2.d(i11)) {
            int min = Math.min(bVar.a(), bVar2.a());
            int i14 = 0;
            for (int i15 = i11; i15 < min && bVar.d(i15) == bVar2.d(i15); i15++) {
                i14++;
            }
            long j7 = 4;
            long j8 = (aVar.f12616T / j7) + j + 2 + i14 + 1;
            aVar.p(-i14);
            aVar.p(i9);
            int i16 = i11 + i14;
            while (i11 < i16) {
                aVar.p(bVar.d(i11) & 255);
                i11++;
            }
            if (i8 + 1 == i7) {
                if (i16 != ((x5.b) arrayList4.get(i8)).a()) {
                    throw new IllegalStateException("Check failed.");
                }
                aVar.p(((Number) arrayList5.get(i8)).intValue());
                return;
            } else {
                x5.a aVar2 = new x5.a();
                aVar.p(((int) ((aVar2.f12616T / j7) + j8)) * (-1));
                a(j8, aVar2, i16, arrayList4, i8, i7, arrayList5);
                aVar.m(aVar2);
                return;
            }
        }
        int i17 = 1;
        for (int i18 = i8 + 1; i18 < i7; i18++) {
            if (((x5.b) arrayList4.get(i18 - 1)).d(i11) != ((x5.b) arrayList4.get(i18)).d(i11)) {
                i17++;
            }
        }
        long j9 = 4;
        long j10 = (aVar.f12616T / j9) + j + 2 + (i17 * 2);
        aVar.p(i17);
        aVar.p(i9);
        for (int i19 = i8; i19 < i7; i19++) {
            byte d4 = ((x5.b) arrayList4.get(i19)).d(i11);
            if (i19 == i8 || d4 != ((x5.b) arrayList4.get(i19 - 1)).d(i11)) {
                aVar.p(d4 & 255);
            }
        }
        x5.a aVar3 = new x5.a();
        int i20 = i8;
        while (i20 < i7) {
            byte d6 = ((x5.b) arrayList4.get(i20)).d(i11);
            int i21 = i20 + 1;
            int i22 = i21;
            while (true) {
                if (i22 >= i7) {
                    i22 = i7;
                    break;
                } else if (d6 != ((x5.b) arrayList4.get(i22)).d(i11)) {
                    break;
                } else {
                    i22++;
                }
            }
            if (i21 == i22 && i11 + 1 == ((x5.b) arrayList4.get(i20)).a()) {
                aVar.p(((Number) arrayList5.get(i20)).intValue());
                arrayList3 = arrayList5;
                j6 = j10;
                i10 = i22;
            } else {
                aVar.p(((int) ((aVar3.f12616T / j9) + j10)) * (-1));
                arrayList3 = arrayList5;
                j6 = j10;
                i10 = i22;
                a(j6, aVar3, i11 + 1, arrayList, i20, i10, arrayList3);
                arrayList4 = arrayList;
            }
            j10 = j6;
            i20 = i10;
            arrayList5 = arrayList3;
        }
        aVar.m(aVar3);
    }
}
