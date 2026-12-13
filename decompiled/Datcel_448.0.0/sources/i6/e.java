package i6;

import V5.i;
import V5.m;
import V5.o;
import h6.h;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class e extends AbstractC0815a {

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f12590i = {1, 10, 34, 70, 126};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f12591j = {4, 20, 48, 81};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f12592k = {0, 161, 961, 2015, 2715};
    public static final int[] l = {0, 336, 1036, 1516};
    public static final int[] m = {8, 6, 4, 3, 1};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f12593n = {2, 4, 6, 8};

    /* renamed from: o, reason: collision with root package name */
    public static final int[][] f12594o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f12595g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f12596h = new ArrayList();

    public static void k(ArrayList arrayList, d dVar) {
        if (dVar == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            d dVar2 = (d) it.next();
            if (dVar2.f12583a == dVar.f12583a) {
                dVar2.f12589d++;
                return;
            }
        }
        arrayList.add(dVar);
    }

    @Override // h6.h, V5.k
    public final void a() {
        this.f12595g.clear();
        this.f12596h.clear();
    }

    @Override // h6.h
    public final m c(int i9, Z5.a aVar, EnumMap enumMap) {
        d m2 = m(aVar, false, i9, enumMap);
        ArrayList arrayList = this.f12595g;
        k(arrayList, m2);
        aVar.i();
        d m8 = m(aVar, true, i9, enumMap);
        ArrayList arrayList2 = this.f12596h;
        k(arrayList2, m8);
        aVar.i();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar.f12589d > 1) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    d dVar2 = (d) it2.next();
                    if (dVar2.f12589d > 1) {
                        int i10 = ((dVar2.f12584b * 16) + dVar.f12584b) % 79;
                        C0817c c0817c = dVar.f12588c;
                        int i11 = c0817c.f12585a * 9;
                        C0817c c0817c2 = dVar2.f12588c;
                        int i12 = i11 + c0817c2.f12585a;
                        if (i12 > 72) {
                            i12--;
                        }
                        if (i12 > 8) {
                            i12--;
                        }
                        if (i10 == i12) {
                            String valueOf = String.valueOf((dVar.f12583a * 4537077) + dVar2.f12583a);
                            StringBuilder sb = new StringBuilder(14);
                            for (int length = 13 - valueOf.length(); length > 0; length--) {
                                sb.append('0');
                            }
                            sb.append(valueOf);
                            int i13 = 0;
                            for (int i14 = 0; i14 < 13; i14++) {
                                int charAt = sb.charAt(i14) - '0';
                                if ((i14 & 1) == 0) {
                                    charAt *= 3;
                                }
                                i13 += charAt;
                            }
                            int i15 = 10 - (i13 % 10);
                            if (i15 == 10) {
                                i15 = 0;
                            }
                            sb.append(i15);
                            o[] oVarArr = c0817c.f12587c;
                            o[] oVarArr2 = c0817c2.f12587c;
                            return new m(sb.toString(), null, new o[]{oVarArr[0], oVarArr[1], oVarArr2[0], oVarArr2[1]}, V5.a.f7055z);
                        }
                    }
                }
            }
        }
        throw i.f7080c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x009a, code lost:
    
        if (r6 < 4) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x009c, code lost:
    
        r17 = false;
        r16 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x00a1, code lost:
    
        r16 = false;
        r17 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x00b8, code lost:
    
        if (r6 < 4) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0816b l(Z5.a aVar, C0817c c0817c, boolean z8) {
        int[] iArr;
        float[] fArr;
        float[] fArr2;
        int[] iArr2;
        int[] iArr3;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i9 = 0;
        while (true) {
            iArr = this.f12578b;
            if (i9 >= iArr.length) {
                break;
            }
            iArr[i9] = 0;
            i9++;
        }
        int[] iArr4 = c0817c.f12586b;
        if (z8) {
            h.g(iArr4[0], aVar, iArr);
        } else {
            h.f(iArr4[1] + 1, aVar, iArr);
            int i10 = 0;
            for (int length = iArr.length - 1; i10 < length; length--) {
                int i11 = iArr[i10];
                iArr[i10] = iArr[length];
                iArr[length] = i11;
                i10++;
            }
        }
        int i12 = z8 ? 16 : 15;
        float K8 = E2.e.K(iArr) / i12;
        int i13 = 0;
        while (true) {
            int length2 = iArr.length;
            fArr = this.f12580d;
            fArr2 = this.f12579c;
            iArr2 = this.f12582f;
            iArr3 = this.f12581e;
            if (i13 >= length2) {
                break;
            }
            float f9 = iArr[i13] / K8;
            int i14 = (int) (0.5f + f9);
            if (i14 <= 0) {
                i14 = 1;
            } else if (i14 > 8) {
                i14 = 8;
            }
            int i15 = i13 / 2;
            if ((i13 & 1) == 0) {
                iArr3[i15] = i14;
                fArr2[i15] = f9 - i14;
            } else {
                iArr2[i15] = i14;
                fArr[i15] = f9 - i14;
            }
            i13++;
        }
        int K9 = E2.e.K(iArr3);
        int K10 = E2.e.K(iArr2);
        if (z8) {
            if (K9 > 12) {
                z9 = false;
                z10 = true;
            } else if (K9 < 4) {
                z10 = false;
                z9 = true;
            } else {
                z9 = false;
                z10 = false;
            }
            if (K10 <= 12) {
            }
            z11 = false;
            z12 = true;
        } else {
            if (K9 > 11) {
                z9 = false;
                z10 = true;
            } else if (K9 < 5) {
                z10 = false;
                z9 = true;
            } else {
                z9 = false;
                z10 = false;
            }
            if (K10 <= 10) {
            }
            z11 = false;
            z12 = true;
        }
        int i16 = (K9 + K10) - i12;
        boolean z14 = (K9 & 1) == z8;
        boolean z15 = (K10 & 1) == 1;
        if (i16 != 1) {
            z13 = true;
            if (i16 != -1) {
                if (i16 != 0) {
                    throw i.f7080c;
                }
                if (z14) {
                    if (!z15) {
                        throw i.f7080c;
                    }
                    if (K9 < K10) {
                        z9 = true;
                        z12 = true;
                    } else {
                        z10 = true;
                        z11 = true;
                    }
                } else if (z15) {
                    throw i.f7080c;
                }
            } else if (z14) {
                if (z15) {
                    throw i.f7080c;
                }
                z9 = true;
            } else {
                if (!z15) {
                    throw i.f7080c;
                }
                z11 = true;
            }
        } else if (z14) {
            if (z15) {
                throw i.f7080c;
            }
            z10 = true;
            z13 = true;
        } else {
            if (!z15) {
                throw i.f7080c;
            }
            z12 = true;
            z13 = true;
        }
        if (z9) {
            if (z10) {
                throw i.f7080c;
            }
            AbstractC0815a.i(iArr3, fArr2);
        }
        if (z10) {
            AbstractC0815a.h(iArr3, fArr2);
        }
        if (z11) {
            if (z12) {
                throw i.f7080c;
            }
            AbstractC0815a.i(iArr2, fArr2);
        }
        if (z12) {
            AbstractC0815a.h(iArr2, fArr);
        }
        int i17 = 0;
        int i18 = 0;
        for (int length3 = iArr3.length - 1; length3 >= 0; length3--) {
            int i19 = iArr3[length3];
            i17 = (i17 * 9) + i19;
            i18 += i19;
        }
        int i20 = 0;
        int i21 = 0;
        for (int length4 = iArr2.length - 1; length4 >= 0; length4--) {
            int i22 = iArr2[length4];
            i20 = (i20 * 9) + i22;
            i21 += i22;
        }
        int i23 = (i20 * 3) + i17;
        if (!z8) {
            if ((i21 & 1) != 0 || i21 > 10 || i21 < 4) {
                throw i.f7080c;
            }
            int i24 = (10 - i21) / 2;
            int i25 = f12593n[i24];
            return new C0816b((D3.c.L(iArr2, 9 - i25, false) * f12591j[i24]) + D3.c.L(iArr3, i25, true) + l[i24], i23);
        }
        if ((i18 & 1) != 0 || i18 > 12 || i18 < 4) {
            throw i.f7080c;
        }
        int i26 = (12 - i18) / 2;
        int i27 = m[i26];
        return new C0816b((D3.c.L(iArr3, i27, false) * f12590i[i26]) + D3.c.L(iArr2, 9 - i27, z13) + f12592k[i26], i23);
    }

    public final d m(Z5.a aVar, boolean z8, int i9, EnumMap enumMap) {
        try {
            C0817c o8 = o(aVar, i9, z8, n(aVar, z8));
            if (enumMap != null && enumMap.get(V5.c.f7065v) != null) {
                throw new ClassCastException();
            }
            C0816b l8 = l(aVar, o8, true);
            C0816b l9 = l(aVar, o8, false);
            return new d((l8.f12583a * 1597) + l9.f12583a, (l9.f12584b * 4) + l8.f12584b, o8);
        } catch (i unused) {
            return null;
        }
    }

    public final int[] n(Z5.a aVar, boolean z8) {
        int[] iArr = this.f12577a;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        int i9 = aVar.f8176b;
        int i10 = 0;
        boolean z9 = false;
        while (i10 < i9) {
            z9 = !aVar.d(i10);
            if (z8 == z9) {
                break;
            }
            i10++;
        }
        int i11 = 0;
        int i12 = i10;
        while (i10 < i9) {
            if (aVar.d(i10) != z9) {
                iArr[i11] = iArr[i11] + 1;
            } else {
                if (i11 != 3) {
                    i11++;
                } else {
                    if (AbstractC0815a.j(iArr)) {
                        return new int[]{i12, i10};
                    }
                    i12 += iArr[0] + iArr[1];
                    iArr[0] = iArr[2];
                    iArr[1] = iArr[3];
                    iArr[2] = 0;
                    iArr[3] = 0;
                    i11--;
                }
                iArr[i11] = 1;
                z9 = !z9;
            }
            i10++;
        }
        throw i.f7080c;
    }

    public final C0817c o(Z5.a aVar, int i9, boolean z8, int[] iArr) {
        int i10;
        int i11;
        boolean d4 = aVar.d(iArr[0]);
        int i12 = iArr[0] - 1;
        while (i12 >= 0 && d4 != aVar.d(i12)) {
            i12--;
        }
        int i13 = i12 + 1;
        int i14 = iArr[0] - i13;
        int[] iArr2 = this.f12577a;
        System.arraycopy(iArr2, 0, iArr2, 1, iArr2.length - 1);
        iArr2[0] = i14;
        int[][] iArr3 = f12594o;
        for (int i15 = 0; i15 < 9; i15++) {
            if (h.e(iArr2, iArr3[i15], 0.45f) < 0.2f) {
                int i16 = iArr[1];
                if (z8) {
                    int i17 = aVar.f8176b - 1;
                    i10 = i17 - i16;
                    i11 = i17 - i13;
                } else {
                    i10 = i16;
                    i11 = i13;
                }
                return new C0817c(i15, i11, i10, i9, new int[]{i13, i16});
            }
        }
        throw i.f7080c;
    }
}
