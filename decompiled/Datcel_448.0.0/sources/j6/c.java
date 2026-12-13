package j6;

import E2.e;
import E4.g;
import V5.i;
import V5.m;
import V5.o;
import h6.h;
import i6.AbstractC0815a;
import i6.C0816b;
import i6.C0817c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import k6.C0916a;
import k6.f;
import org.apache.tika.pipes.PipesConfigBase;

/* loaded from: classes.dex */
public final class c extends AbstractC0815a {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f13411k = {7, 5, 4, 3, 1};
    public static final int[] l = {4, 20, 52, 104, 204};
    public static final int[] m = {0, 348, 1388, 2948, 3988};

    /* renamed from: n, reason: collision with root package name */
    public static final int[][] f13412n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* renamed from: o, reason: collision with root package name */
    public static final int[][] f13413o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};

    /* renamed from: p, reason: collision with root package name */
    public static final int[][] f13414p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f13415g = new ArrayList(11);

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f13416h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final int[] f13417i = new int[2];

    /* renamed from: j, reason: collision with root package name */
    public boolean f13418j;

    public static m n(List list) {
        g c0916a;
        int size = list.size() << 1;
        int i9 = size - 1;
        if (((C0878a) list.get(list.size() - 1)).f13407b == null) {
            i9 = size - 2;
        }
        Z5.a aVar = new Z5.a(i9 * 12);
        int i10 = ((C0878a) list.get(0)).f13407b.f12583a;
        int i11 = 0;
        for (int i12 = 11; i12 >= 0; i12--) {
            if (((1 << i12) & i10) != 0) {
                aVar.j(i11);
            }
            i11++;
        }
        for (int i13 = 1; i13 < list.size(); i13++) {
            C0878a c0878a = (C0878a) list.get(i13);
            C0816b c0816b = c0878a.f13406a;
            for (int i14 = 11; i14 >= 0; i14--) {
                if (((1 << i14) & c0816b.f12583a) != 0) {
                    aVar.j(i11);
                }
                i11++;
            }
            C0816b c0816b2 = c0878a.f13407b;
            if (c0816b2 != null) {
                for (int i15 = 11; i15 >= 0; i15--) {
                    if (((1 << i15) & c0816b2.f12583a) != 0) {
                        aVar.j(i11);
                    }
                    i11++;
                }
            }
        }
        if (aVar.d(1)) {
            c0916a = new k6.b(aVar, 2);
        } else if (aVar.d(2)) {
            int o8 = p2.b.o(1, 4, aVar);
            if (o8 == 4) {
                c0916a = new C0916a(aVar, 0);
            } else if (o8 != 5) {
                int o9 = p2.b.o(1, 5, aVar);
                if (o9 == 12) {
                    c0916a = new k6.b(aVar, 0);
                } else if (o9 != 13) {
                    switch (p2.b.o(1, 7, aVar)) {
                        case 56:
                            c0916a = new k6.c(aVar, "310", "11");
                            break;
                        case 57:
                            c0916a = new k6.c(aVar, "320", "11");
                            break;
                        case 58:
                            c0916a = new k6.c(aVar, "310", "13");
                            break;
                        case 59:
                            c0916a = new k6.c(aVar, "320", "13");
                            break;
                        case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                            c0916a = new k6.c(aVar, "310", "15");
                            break;
                        case 61:
                            c0916a = new k6.c(aVar, "320", "15");
                            break;
                        case 62:
                            c0916a = new k6.c(aVar, "310", "17");
                            break;
                        case 63:
                            c0916a = new k6.c(aVar, "320", "17");
                            break;
                        default:
                            throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(aVar)));
                    }
                } else {
                    c0916a = new k6.b(aVar, 1);
                }
            } else {
                c0916a = new C0916a(aVar, 1);
            }
        } else {
            c0916a = new f(aVar);
        }
        String o10 = c0916a.o();
        o[] oVarArr = ((C0878a) list.get(0)).f13408c.f12587c;
        o[] oVarArr2 = ((C0878a) list.get(list.size() - 1)).f13408c.f12587c;
        return new m(o10, null, new o[]{oVarArr[0], oVarArr[1], oVarArr2[0], oVarArr2[1]}, V5.a.f7038A);
    }

    @Override // h6.h, V5.k
    public final void a() {
        this.f13415g.clear();
        this.f13416h.clear();
    }

    @Override // h6.h
    public final m c(int i9, Z5.a aVar, EnumMap enumMap) {
        ArrayList arrayList = this.f13415g;
        arrayList.clear();
        this.f13418j = false;
        try {
            return n(p(aVar, i9));
        } catch (i unused) {
            arrayList.clear();
            this.f13418j = true;
            return n(p(aVar, i9));
        }
    }

    public final boolean k() {
        ArrayList arrayList = this.f13415g;
        C0878a c0878a = (C0878a) arrayList.get(0);
        C0816b c0816b = c0878a.f13406a;
        C0816b c0816b2 = c0878a.f13407b;
        if (c0816b2 != null) {
            int i9 = 2;
            int i10 = c0816b2.f12584b;
            for (int i11 = 1; i11 < arrayList.size(); i11++) {
                C0878a c0878a2 = (C0878a) arrayList.get(i11);
                i10 += c0878a2.f13406a.f12584b;
                int i12 = i9 + 1;
                C0816b c0816b3 = c0878a2.f13407b;
                if (c0816b3 != null) {
                    i10 += c0816b3.f12584b;
                    i9 += 2;
                } else {
                    i9 = i12;
                }
            }
            if (((i9 - 4) * 211) + (i10 % 211) == c0816b.f12583a) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        if (k() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        r1 = new java.util.ArrayList(r11);
        r1.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
    
        return l(r10 + 1, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005e, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List l(int i9, ArrayList arrayList) {
        while (true) {
            ArrayList arrayList2 = this.f13416h;
            if (i9 >= arrayList2.size()) {
                throw i.f7080c;
            }
            b bVar = (b) arrayList2.get(i9);
            ArrayList arrayList3 = this.f13415g;
            arrayList3.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.addAll(((b) it.next()).f13409a);
            }
            arrayList3.addAll(bVar.f13409a);
            int[][] iArr = f13414p;
            int i10 = 0;
            while (true) {
                if (i10 < 10) {
                    int[] iArr2 = iArr[i10];
                    if (arrayList3.size() <= iArr2.length) {
                        for (int i11 = 0; i11 < arrayList3.size(); i11++) {
                            if (((C0878a) arrayList3.get(i11)).f13408c.f12585a != iArr2[i11]) {
                                break;
                            }
                        }
                        break;
                    }
                    i10++;
                }
            }
            i9++;
        }
    }

    public final List m(boolean z8) {
        ArrayList arrayList = this.f13416h;
        List list = null;
        if (arrayList.size() > 25) {
            arrayList.clear();
            return null;
        }
        this.f13415g.clear();
        if (z8) {
            Collections.reverse(arrayList);
        }
        try {
            list = l(0, new ArrayList());
        } catch (i unused) {
        }
        if (z8) {
            Collections.reverse(arrayList);
        }
        return list;
    }

    public final C0816b o(Z5.a aVar, C0817c c0817c, boolean z8, boolean z9) {
        int[] iArr;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        int[][] iArr2;
        int i9 = 0;
        while (true) {
            iArr = this.f12578b;
            if (i9 >= iArr.length) {
                break;
            }
            iArr[i9] = 0;
            i9++;
        }
        if (z9) {
            h.g(c0817c.f12586b[0], aVar, iArr);
        } else {
            h.f(c0817c.f12586b[1], aVar, iArr);
            int i10 = 0;
            for (int length = iArr.length - 1; i10 < length; length--) {
                int i11 = iArr[i10];
                iArr[i10] = iArr[length];
                iArr[length] = i11;
                i10++;
            }
        }
        float K8 = e.K(iArr) / 17.0f;
        int[] iArr3 = c0817c.f12586b;
        float f9 = (iArr3[1] - iArr3[0]) / 15.0f;
        if (Math.abs(K8 - f9) / f9 > 0.3f) {
            throw i.f7080c;
        }
        int i12 = 0;
        while (true) {
            int length2 = iArr.length;
            float[] fArr = this.f12580d;
            float[] fArr2 = this.f12579c;
            int[] iArr4 = this.f12582f;
            int[] iArr5 = this.f12581e;
            if (i12 >= length2) {
                int K9 = e.K(iArr5);
                int K10 = e.K(iArr4);
                if (K9 > 13) {
                    z10 = false;
                    z11 = true;
                } else if (K9 < 4) {
                    z11 = false;
                    z10 = true;
                } else {
                    z10 = false;
                    z11 = false;
                }
                if (K10 > 13) {
                    z12 = false;
                    z13 = true;
                } else if (K10 < 4) {
                    z13 = false;
                    z12 = true;
                } else {
                    z12 = false;
                    z13 = false;
                }
                int i13 = (K9 + K10) - 17;
                boolean z19 = (K9 & 1) == 1;
                boolean z20 = (K10 & 1) == 0;
                if (i13 != 1) {
                    z14 = true;
                    z17 = z10;
                    z15 = z11;
                    z16 = z12;
                    z18 = z13;
                    if (i13 != -1) {
                        if (i13 != 0) {
                            throw i.f7080c;
                        }
                        if (z19) {
                            if (!z20) {
                                throw i.f7080c;
                            }
                            if (K9 < K10) {
                                z17 = true;
                                z18 = true;
                                z15 = z11;
                                z16 = z12;
                            } else {
                                z15 = true;
                                z16 = true;
                                z17 = z10;
                                z18 = z13;
                            }
                        } else if (z20) {
                            throw i.f7080c;
                        }
                    } else if (z19) {
                        if (z20) {
                            throw i.f7080c;
                        }
                        z17 = true;
                        z15 = z11;
                        z16 = z12;
                        z18 = z13;
                    } else {
                        if (!z20) {
                            throw i.f7080c;
                        }
                        z16 = true;
                        z17 = z10;
                        z15 = z11;
                        z18 = z13;
                    }
                } else if (z19) {
                    if (z20) {
                        throw i.f7080c;
                    }
                    z15 = true;
                    z14 = true;
                    z17 = z10;
                    z16 = z12;
                    z18 = z13;
                } else {
                    if (!z20) {
                        throw i.f7080c;
                    }
                    z18 = true;
                    z14 = true;
                    z17 = z10;
                    z15 = z11;
                    z16 = z12;
                }
                if (z17) {
                    if (z15) {
                        throw i.f7080c;
                    }
                    AbstractC0815a.i(iArr5, fArr2);
                }
                if (z15) {
                    AbstractC0815a.h(iArr5, fArr2);
                }
                if (z16) {
                    if (z18) {
                        throw i.f7080c;
                    }
                    AbstractC0815a.i(iArr4, fArr2);
                }
                if (z18) {
                    AbstractC0815a.h(iArr4, fArr);
                }
                int i14 = c0817c.f12585a;
                int i15 = (((i14 * 4) + (z8 ? 0 : 2)) + (!z9 ? 1 : 0)) - 1;
                int length3 = iArr5.length - 1;
                int i16 = 0;
                int i17 = 0;
                while (true) {
                    iArr2 = f13413o;
                    if (length3 < 0) {
                        break;
                    }
                    if (i14 != 0 || !z8 || !z9) {
                        i16 += iArr5[length3] * iArr2[i15][length3 * 2];
                    }
                    i17 += iArr5[length3];
                    length3--;
                }
                int i18 = 0;
                for (int length4 = iArr4.length - 1; length4 >= 0; length4--) {
                    if (i14 != 0 || !z8 || !z9) {
                        i18 += iArr4[length4] * iArr2[i15][(length4 * 2) + 1];
                    }
                }
                int i19 = i16 + i18;
                if ((i17 & 1) != 0 || i17 > 13 || i17 < 4) {
                    throw i.f7080c;
                }
                int i20 = (13 - i17) / 2;
                int i21 = f13411k[i20];
                return new C0816b((D3.c.L(iArr5, i21, z14) * l[i20]) + D3.c.L(iArr4, 9 - i21, false) + m[i20], i19);
            }
            float f10 = (iArr[i12] * 1.0f) / K8;
            int i22 = (int) (0.5f + f10);
            if (i22 <= 0) {
                if (f10 < 0.3f) {
                    throw i.f7080c;
                }
                i22 = 1;
            } else if (i22 > 8) {
                if (f10 > 8.7f) {
                    throw i.f7080c;
                }
                i22 = 8;
            }
            int i23 = i12 / 2;
            if ((i12 & 1) == 0) {
                iArr5[i23] = i22;
                fArr2[i23] = f10 - i22;
            } else {
                iArr4[i23] = i22;
                fArr[i23] = f10 - i22;
            }
            i12++;
        }
    }

    public final List p(Z5.a aVar, int i9) {
        boolean z8;
        boolean z9;
        boolean z10 = false;
        while (true) {
            ArrayList arrayList = this.f13415g;
            if (z10) {
                if (k()) {
                    return arrayList;
                }
                ArrayList arrayList2 = this.f13416h;
                boolean isEmpty = arrayList2.isEmpty();
                int i10 = 0;
                boolean z11 = false;
                while (true) {
                    if (i10 >= arrayList2.size()) {
                        z8 = false;
                        break;
                    }
                    b bVar = (b) arrayList2.get(i10);
                    int i11 = bVar.f13410b;
                    ArrayList arrayList3 = bVar.f13409a;
                    if (i11 > i9) {
                        z8 = arrayList3.equals(arrayList);
                        break;
                    }
                    z11 = arrayList3.equals(arrayList);
                    i10++;
                }
                if (!z8 && !z11) {
                    Iterator it = arrayList2.iterator();
                    loop2: while (true) {
                        if (!it.hasNext()) {
                            z9 = false;
                            break;
                        }
                        b bVar2 = (b) it.next();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            C0878a c0878a = (C0878a) it2.next();
                            Iterator it3 = bVar2.f13409a.iterator();
                            while (it3.hasNext()) {
                                if (c0878a.equals((C0878a) it3.next())) {
                                    break;
                                }
                            }
                        }
                        z9 = true;
                        break loop2;
                    }
                    if (!z9) {
                        arrayList2.add(i10, new b(i9, arrayList));
                        Iterator it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            b bVar3 = (b) it4.next();
                            if (bVar3.f13409a.size() != arrayList.size()) {
                                Iterator it5 = bVar3.f13409a.iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        it4.remove();
                                        break;
                                    }
                                    C0878a c0878a2 = (C0878a) it5.next();
                                    Iterator it6 = arrayList.iterator();
                                    while (it6.hasNext()) {
                                        if (c0878a2.equals((C0878a) it6.next())) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (!isEmpty) {
                    List m2 = m(false);
                    if (m2 != null) {
                        return m2;
                    }
                    List m8 = m(true);
                    if (m8 != null) {
                        return m8;
                    }
                }
                throw i.f7080c;
            }
            try {
                arrayList.add(q(aVar, arrayList, i9));
            } catch (i e9) {
                if (arrayList.isEmpty()) {
                    throw e9;
                }
                z10 = true;
            }
        }
    }

    public final C0878a q(Z5.a aVar, ArrayList arrayList, int i9) {
        int i10;
        int i11;
        int i12;
        int f9;
        int i13;
        C0817c c0817c;
        int[][] iArr;
        int i14;
        int i15 = 2;
        int i16 = 0;
        int i17 = 1;
        boolean z8 = arrayList.size() % 2 == 0;
        if (this.f13418j) {
            z8 = !z8;
        }
        int i18 = -1;
        boolean z9 = true;
        while (true) {
            int[] iArr2 = this.f12577a;
            iArr2[i16] = i16;
            iArr2[i17] = i16;
            iArr2[i15] = i16;
            int i19 = 3;
            iArr2[3] = i16;
            int i20 = aVar.f8176b;
            int i21 = i18 >= 0 ? i18 : arrayList.isEmpty() ? i16 : ((C0878a) arrayList.get(arrayList.size() - i17)).f13408c.f12586b[i17];
            int i22 = arrayList.size() % i15 != 0 ? i17 : i16;
            if (this.f13418j) {
                i22 ^= 1;
            }
            boolean z10 = i16;
            while (true) {
                if (i21 >= i20) {
                    break;
                }
                boolean d4 = aVar.d(i21);
                boolean z11 = !d4;
                if (d4) {
                    z10 = z11;
                    break;
                }
                i21++;
                z10 = z11;
            }
            int i23 = i15;
            int i24 = i16;
            boolean z12 = z10;
            int i25 = i21;
            while (i21 < i20) {
                int i26 = i16;
                if (aVar.d(i21) != z12) {
                    iArr2[i24] = iArr2[i24] + i17;
                    i10 = i17;
                    i11 = i19;
                } else {
                    if (i24 == i19) {
                        if (i22 != 0) {
                            int length = iArr2.length;
                            i11 = i19;
                            int i27 = i26;
                            while (true) {
                                i12 = i17;
                                if (i27 >= length / 2) {
                                    break;
                                }
                                int i28 = iArr2[i27];
                                int i29 = (length - i27) - 1;
                                iArr2[i27] = iArr2[i29];
                                iArr2[i29] = i28;
                                i27++;
                                i17 = i12;
                            }
                        } else {
                            i12 = i17;
                            i11 = i19;
                        }
                        if (AbstractC0815a.j(iArr2)) {
                            int[] iArr3 = this.f13417i;
                            iArr3[i26] = i25;
                            iArr3[i12] = i21;
                            if (z8) {
                                int i30 = i25 - 1;
                                while (i30 >= 0 && !aVar.d(i30)) {
                                    i30--;
                                }
                                i25 = i30 + 1;
                                i13 = iArr3[i26] - i25;
                                f9 = iArr3[i12];
                            } else {
                                f9 = aVar.f(i21 + 1);
                                i13 = f9 - iArr3[i12];
                            }
                            int i31 = f9;
                            int i32 = i25;
                            System.arraycopy(iArr2, i26, iArr2, i12, iArr2.length - 1);
                            iArr2[i26] = i13;
                            C0816b c0816b = null;
                            try {
                                iArr = f13412n;
                            } catch (i unused) {
                                c0817c = null;
                            }
                            for (i14 = 0; i14 < 6; i14++) {
                                if (h.e(iArr2, iArr[i14], 0.45f) < 0.2f) {
                                    c0817c = new C0817c(i14, i32, i31, i9, new int[]{i32, i31});
                                    if (c0817c == null) {
                                        int i33 = iArr3[0];
                                        i18 = aVar.d(i33) ? aVar.e(aVar.f(i33)) : aVar.f(aVar.e(i33));
                                    } else {
                                        z9 = false;
                                    }
                                    if (!z9) {
                                        C0816b o8 = o(aVar, c0817c, z8, true);
                                        if (!arrayList.isEmpty() && ((C0878a) arrayList.get(arrayList.size() - 1)).f13407b == null) {
                                            throw i.f7080c;
                                        }
                                        try {
                                            c0816b = o(aVar, c0817c, z8, false);
                                        } catch (i unused2) {
                                        }
                                        return new C0878a(o8, c0816b, c0817c);
                                    }
                                    i15 = i23;
                                    i16 = 0;
                                    i17 = 1;
                                }
                            }
                            throw i.f7080c;
                        } else {
                            if (i22 != 0) {
                                int length2 = iArr2.length;
                                for (int i34 = 0; i34 < length2 / 2; i34++) {
                                    int i35 = iArr2[i34];
                                    int i36 = (length2 - i34) - 1;
                                    iArr2[i34] = iArr2[i36];
                                    iArr2[i36] = i35;
                                }
                            }
                            i10 = 1;
                            i26 = 0;
                            i25 += iArr2[0] + iArr2[1];
                            iArr2[0] = iArr2[i23];
                            iArr2[1] = iArr2[i11];
                            iArr2[i23] = 0;
                            iArr2[i11] = 0;
                            i24--;
                        }
                    } else {
                        i10 = i17;
                        i11 = i19;
                        i24++;
                    }
                    iArr2[i24] = i10;
                    z12 = !z12;
                }
                i21++;
                i16 = i26;
                i19 = i11;
                i17 = i10;
            }
            throw i.f7080c;
        }
    }
}
