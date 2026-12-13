package p6;

import B2.x;
import C0.C0010c;
import D6.i;
import E2.e;
import R2.C;
import V5.c;
import V5.k;
import V5.m;
import V5.n;
import V5.o;
import Z5.b;
import a7.C0363a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import q6.C1171e;
import q6.C1172f;
import r6.C1211a;
import r6.d;

/* renamed from: p6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1062a implements k {

    /* renamed from: b, reason: collision with root package name */
    public static final o[] f14974b = new o[0];

    /* renamed from: a, reason: collision with root package name */
    public final C0363a f14975a = new C0363a(22);

    @Override // V5.k
    public final m b(C c3, EnumMap enumMap) {
        ArrayList arrayList;
        int i9;
        float f9;
        float f10;
        C1211a c1211a;
        float f11;
        float f12;
        float f13;
        o[] oVarArr;
        i r9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = 4;
        C0363a c0363a = this.f14975a;
        int i20 = 0;
        int i21 = 3;
        int i22 = 1;
        if (enumMap == null || !enumMap.containsKey(c.f7057a)) {
            b j9 = c3.j();
            C0363a c0363a2 = new C0363a(j9, 23);
            if (enumMap != null && enumMap.get(c.f7065v) != null) {
                throw new ClassCastException();
            }
            C0010c c0010c = new C0010c(j9, 4);
            boolean z8 = enumMap != null && enumMap.containsKey(c.f7059c);
            int i23 = j9.f8178b;
            int i24 = (i23 * 3) / 388;
            if (i24 < 3 || z8) {
                i24 = 3;
            }
            int[] iArr = new int[5];
            int i25 = i24 - 1;
            boolean z9 = false;
            while (true) {
                arrayList = (ArrayList) c0010c.f820c;
                if (i25 >= i23 || z9) {
                    break;
                }
                C0010c.d(iArr);
                int i26 = i21;
                int i27 = i24;
                int i28 = 0;
                int i29 = 0;
                while (true) {
                    i10 = j9.f8177a;
                    if (i28 >= i10) {
                        break;
                    }
                    if (j9.b(i28, i25)) {
                        if ((i29 & 1) == i22) {
                            i29 += i22;
                        }
                        iArr[i29] = iArr[i29] + i22;
                        i11 = i19;
                        i12 = i23;
                    } else if ((i29 & 1) != 0) {
                        i11 = i19;
                        i12 = i23;
                        iArr[i29] = iArr[i29] + 1;
                    } else if (i29 == i19) {
                        if (!C0010c.i(iArr)) {
                            i11 = i19;
                            int i30 = i22;
                            i12 = i23;
                            iArr[0] = iArr[2];
                            iArr[i30] = iArr[i26];
                            iArr[2] = iArr[i11];
                            iArr[i26] = i30;
                            iArr[i11] = 0;
                        } else if (c0010c.l(i25, i28, iArr)) {
                            if (c0010c.f818a) {
                                z9 = c0010c.m();
                                i11 = i19;
                                i12 = i23;
                                i13 = 2;
                            } else {
                                if (arrayList.size() > i22) {
                                    Iterator it = arrayList.iterator();
                                    i11 = i19;
                                    r6.c cVar = null;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i12 = i23;
                                            i13 = 2;
                                            i14 = 0;
                                            break;
                                        }
                                        r6.c cVar2 = (r6.c) it.next();
                                        i12 = i23;
                                        if (cVar2.f15745d >= 2) {
                                            if (cVar != null) {
                                                c0010c.f818a = true;
                                                i13 = 2;
                                                i14 = ((int) (Math.abs(cVar.f7104a - cVar2.f7104a) - Math.abs(cVar.f7105b - cVar2.f7105b))) / 2;
                                                break;
                                            }
                                            cVar = cVar2;
                                        }
                                        i23 = i12;
                                    }
                                } else {
                                    i11 = i19;
                                    i12 = i23;
                                    i14 = 0;
                                    i13 = 2;
                                }
                                if (i14 > iArr[i13]) {
                                    i25 += (i14 - r3) - 2;
                                    i28 = i10 - 1;
                                }
                            }
                            C0010c.d(iArr);
                            i29 = 0;
                            i27 = i13;
                        } else {
                            i11 = i19;
                            int i31 = i22;
                            i12 = i23;
                            iArr[0] = iArr[2];
                            iArr[i31] = iArr[i26];
                            iArr[2] = iArr[i11];
                            iArr[i26] = i31;
                            iArr[i11] = 0;
                        }
                        i29 = i26;
                    } else {
                        i11 = i19;
                        i12 = i23;
                        i29++;
                        iArr[i29] = iArr[i29] + 1;
                    }
                    i28++;
                    i19 = i11;
                    i23 = i12;
                    i22 = 1;
                }
                int i32 = i19;
                int i33 = i23;
                if (C0010c.i(iArr) && c0010c.l(i25, i10, iArr)) {
                    int i34 = iArr[0];
                    if (c0010c.f818a) {
                        i24 = i34;
                        z9 = c0010c.m();
                    } else {
                        i24 = i34;
                    }
                } else {
                    i24 = i27;
                }
                i25 += i24;
                i21 = i26;
                i19 = i32;
                i23 = i33;
                i22 = 1;
            }
            int i35 = i19;
            int i36 = i21;
            int size = arrayList.size();
            if (size < i36) {
                throw V5.i.f7080c;
            }
            float f14 = 0.0f;
            if (size > i36) {
                Iterator it2 = arrayList.iterator();
                float f15 = 0.0f;
                float f16 = 0.0f;
                while (it2.hasNext()) {
                    float f17 = ((r6.c) it2.next()).f15744c;
                    f15 += f17;
                    f16 += f17 * f17;
                }
                float f18 = f15 / size;
                float sqrt = (float) Math.sqrt((f16 / r1) - (f18 * f18));
                Collections.sort(arrayList, new d(f18, 1));
                float max = Math.max(0.2f * f18, sqrt);
                int i37 = 0;
                while (i37 < arrayList.size() && arrayList.size() > 3) {
                    if (Math.abs(((r6.c) arrayList.get(i37)).f15744c - f18) > max) {
                        arrayList.remove(i37);
                        i37--;
                    }
                    i37++;
                }
            }
            if (arrayList.size() > 3) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    f14 += ((r6.c) it3.next()).f15744c;
                }
                i9 = 0;
                Collections.sort(arrayList, new d(f14 / arrayList.size(), 0));
                arrayList.subList(3, arrayList.size()).clear();
            } else {
                i9 = 0;
            }
            r6.c[] cVarArr = {(r6.c) arrayList.get(i9), (r6.c) arrayList.get(1), (r6.c) arrayList.get(2)};
            o.b(cVarArr);
            r6.c cVar3 = cVarArr[i9];
            r6.c cVar4 = cVarArr[1];
            r6.c cVar5 = cVarArr[2];
            float p9 = (c0363a2.p(cVar4, cVar3) + c0363a2.p(cVar4, cVar5)) / 2.0f;
            if (p9 < 1.0f) {
                throw V5.i.f7080c;
            }
            int H8 = (e.H(o.a(cVar4, cVar3) / p9) + e.H(o.a(cVar4, cVar5) / p9)) / 2;
            int i38 = H8 + 7;
            int i39 = i38 & 3;
            if (i39 == 0) {
                i38 = H8 + 8;
            } else if (i39 == 2) {
                i38 = H8 + 6;
            } else if (i39 == 3) {
                throw V5.i.f7080c;
            }
            int[] iArr2 = C1172f.f15628e;
            if (i38 % 4 != 1) {
                throw V5.e.a();
            }
            try {
                C1172f c9 = C1172f.c((i38 - 17) / 4);
                int i40 = (c9.f15630a * 4) + 10;
                int length = c9.f15631b.length;
                float f19 = cVar4.f7105b;
                float f20 = cVar4.f7104a;
                float f21 = cVar5.f7105b;
                float f22 = cVar5.f7104a;
                float f23 = cVar3.f7105b;
                float f24 = cVar3.f7104a;
                if (length > 0) {
                    float f25 = 1.0f - (3.0f / i40);
                    int i41 = (int) (((((f22 - f20) + f24) - f20) * f25) + f20);
                    int i42 = (int) (((((f21 - f19) + f23) - f19) * f25) + f19);
                    f9 = f24;
                    f10 = f23;
                    for (int i43 = i35; i43 <= 16; i43 <<= 1) {
                        try {
                            c1211a = c0363a2.s(p9, i41, i42, i43);
                            break;
                        } catch (V5.i unused) {
                        }
                    }
                } else {
                    f9 = f24;
                    f10 = f23;
                }
                c1211a = null;
                float f26 = i38 - 3.5f;
                if (c1211a != null) {
                    f11 = c1211a.f7104a;
                    f12 = c1211a.f7105b;
                    f13 = f26 - 3.0f;
                } else {
                    f11 = (f22 - f20) + f9;
                    f12 = (f21 - f19) + f10;
                    f13 = f26;
                }
                b t5 = x.t(j9, i38, i38, Z5.e.a(3.5f, 3.5f, f26, 3.5f, f13, f13, 3.5f, f26, cVar4.f7104a, cVar4.f7105b, cVar5.f7104a, cVar5.f7105b, f11, f12, cVar3.f7104a, cVar3.f7105b));
                if (c1211a == null) {
                    oVarArr = new o[]{cVar3, cVar4, cVar5};
                } else {
                    o[] oVarArr2 = new o[i35];
                    oVarArr2[0] = cVar3;
                    oVarArr2[1] = cVar4;
                    oVarArr2[2] = cVar5;
                    oVarArr2[3] = c1211a;
                    oVarArr = oVarArr2;
                }
                r9 = c0363a.r(t5, enumMap);
            } catch (IllegalArgumentException unused2) {
                throw V5.e.a();
            }
        } else {
            b j10 = c3.j();
            int[] e9 = j10.e();
            int[] c10 = j10.c();
            if (e9 == null || c10 == null) {
                throw V5.i.f7080c;
            }
            int i44 = e9[0];
            int i45 = e9[1];
            int i46 = 0;
            boolean z10 = true;
            while (true) {
                i16 = j10.f8177a;
                i17 = i20;
                i18 = j10.f8178b;
                if (i44 >= i16 || i45 >= i18) {
                    break;
                }
                if (z10 != j10.b(i44, i45)) {
                    i46++;
                    if (i46 == 5) {
                        break;
                    }
                    z10 = !z10;
                }
                i44++;
                i45++;
                i20 = i17;
            }
            if (i44 == i16 || i45 == i18) {
                throw V5.i.f7080c;
            }
            int i47 = e9[i17];
            float f27 = (i44 - i47) / 7.0f;
            int i48 = e9[1];
            int i49 = c10[1];
            int i50 = c10[i17];
            if (i47 >= i50 || i48 >= i49) {
                throw V5.i.f7080c;
            }
            int i51 = i49 - i48;
            if (i51 != i50 - i47 && (i50 = i47 + i51) >= i16) {
                throw V5.i.f7080c;
            }
            int round = Math.round(((i50 - i47) + 1) / f27);
            int round2 = Math.round((i51 + 1) / f27);
            if (round <= 0 || round2 <= 0) {
                throw V5.i.f7080c;
            }
            if (round2 != round) {
                throw V5.i.f7080c;
            }
            int i52 = (int) (f27 / 2.0f);
            int i53 = i48 + i52;
            int i54 = i47 + i52;
            int i55 = (((int) ((round - 1) * f27)) + i54) - i50;
            if (i55 > 0) {
                if (i55 > i52) {
                    throw V5.i.f7080c;
                }
                i54 -= i55;
            }
            int i56 = (((int) ((round2 - 1) * f27)) + i53) - i49;
            if (i56 > 0) {
                if (i56 > i52) {
                    throw V5.i.f7080c;
                }
                i53 -= i56;
            }
            b bVar = new b(round, round2);
            for (int i57 = i17; i57 < round2; i57++) {
                int i58 = ((int) (i57 * f27)) + i53;
                for (int i59 = i17; i59 < round; i59++) {
                    if (j10.b(((int) (i59 * f27)) + i54, i58)) {
                        bVar.f(i59, i57);
                    }
                }
            }
            r9 = c0363a.r(bVar, enumMap);
            oVarArr = f14974b;
        }
        Object obj = r9.f1559t;
        if (obj instanceof C1171e) {
            ((C1171e) obj).getClass();
            if (oVarArr.length >= 3) {
                o oVar = oVarArr[0];
                oVarArr[0] = oVarArr[2];
                oVarArr[2] = oVar;
            }
        }
        m mVar = new m((String) r9.f1555c, (byte[]) r9.f1556d, oVarArr, V5.a.f7054y);
        ArrayList arrayList2 = (ArrayList) r9.f1557e;
        if (arrayList2 != null) {
            mVar.b(n.f7094b, arrayList2);
        }
        String str = (String) r9.f1558f;
        if (str != null) {
            mVar.b(n.f7095c, str);
        }
        int i60 = r9.f1553a;
        if (i60 >= 0 && (i15 = r9.f1554b) >= 0) {
            mVar.b(n.f7101v, Integer.valueOf(i15));
            mVar.b(n.f7102w, Integer.valueOf(i60));
        }
        return mVar;
    }

    @Override // V5.k
    public final void a() {
    }
}
