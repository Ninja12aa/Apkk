package C;

import B.k;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean[] f609a = new boolean[3];

    /* JADX WARN: Code restructure failed: missing block: B:150:0x0269, code lost:
    
        if (r8.f480b == r6) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0106, code lost:
    
        if (r5.f480b == r7) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:248:0x067a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x06b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06cd A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(e eVar, B.e eVar2, int i9) {
        int i10;
        b[] bVarArr;
        int i11;
        float f9;
        float f10;
        boolean z8;
        d dVar;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        c[] cVarArr;
        d dVar2;
        B.e eVar3;
        k kVar;
        c cVar;
        k kVar2;
        d dVar3;
        int i12;
        c cVar2;
        k kVar3;
        k kVar4;
        d dVar4;
        d dVar5;
        int i13;
        c cVar3;
        int i14;
        c cVar4;
        k kVar5;
        k kVar6;
        int size;
        float f11;
        ArrayList arrayList;
        int i15;
        float f12;
        d dVar6;
        int i16;
        float f13;
        int i17;
        boolean z13;
        int i18;
        b[] bVarArr2;
        d dVar7;
        int i19;
        int i20;
        c cVar5;
        d dVar8;
        e eVar4 = eVar;
        B.e eVar5 = eVar2;
        if (i9 == 0) {
            i10 = eVar4.f545l0;
            bVarArr = eVar4.f548o0;
            i11 = 0;
        } else {
            i10 = eVar4.f546m0;
            bVarArr = eVar4.f547n0;
            i11 = 2;
        }
        int i21 = i10;
        b[] bVarArr3 = bVarArr;
        int i22 = 0;
        while (i22 < i21) {
            b bVar = bVarArr3[i22];
            boolean z14 = bVar.f478q;
            d dVar9 = bVar.f464a;
            int i23 = 3;
            int i24 = 8;
            if (z14) {
                f9 = 0.0f;
            } else {
                int i25 = bVar.l;
                int i26 = i25 * 2;
                d dVar10 = dVar9;
                d dVar11 = dVar10;
                boolean z15 = false;
                f9 = 0.0f;
                while (!z15) {
                    bVar.f472i++;
                    dVar10.f514b0[i25] = null;
                    dVar10.f512a0[i25] = null;
                    int i27 = dVar10.f506V;
                    c[] cVarArr2 = dVar10.f491F;
                    if (i27 != i24) {
                        dVar10.h(i25);
                        cVarArr2[i26].c();
                        int i28 = i26 + 1;
                        cVarArr2[i28].c();
                        cVarArr2[i26].c();
                        cVarArr2[i28].c();
                        if (bVar.f465b == null) {
                            bVar.f465b = dVar10;
                        }
                        bVar.f467d = dVar10;
                        int i29 = dVar10.f516c0[i25];
                        if (i29 == i23) {
                            int i30 = dVar10.l[i25];
                            if (i30 == 0 || i30 == i23 || i30 == 2) {
                                bVar.f473j++;
                                float f14 = dVar10.f510Z[i25];
                                if (f14 > 0.0f) {
                                    i20 = i25;
                                    bVar.f474k += f14;
                                } else {
                                    i20 = i25;
                                }
                                if (dVar10.f506V != 8 && i29 == 3 && (i30 == 0 || i30 == 3)) {
                                    if (f14 < 0.0f) {
                                        bVar.f475n = true;
                                    } else {
                                        bVar.f476o = true;
                                    }
                                    if (bVar.f471h == null) {
                                        bVar.f471h = new ArrayList();
                                    }
                                    bVar.f471h.add(dVar10);
                                }
                                if (bVar.f469f == null) {
                                    bVar.f469f = dVar10;
                                }
                                d dVar12 = bVar.f470g;
                                if (dVar12 != null) {
                                    dVar12.f512a0[i20] = dVar10;
                                }
                                bVar.f470g = dVar10;
                            } else {
                                i20 = i25;
                            }
                            if (i20 == 0) {
                                if (dVar10.f523j == 0 && dVar10.m == 0) {
                                    int i31 = dVar10.f525n;
                                }
                            } else if (dVar10.f524k == 0 && dVar10.f527p == 0) {
                                int i32 = dVar10.f528q;
                            }
                            if (dVar11 != dVar10) {
                                dVar11.f514b0[i20] = dVar10;
                            }
                            cVar5 = cVarArr2[i26 + 1].f482d;
                            if (cVar5 != null) {
                                dVar8 = cVar5.f480b;
                                c cVar6 = dVar8.f491F[i26].f482d;
                                if (cVar6 != null) {
                                }
                            }
                            dVar8 = null;
                            if (dVar8 != null) {
                                dVar8 = dVar10;
                                z15 = true;
                            }
                            dVar11 = dVar10;
                            i23 = 3;
                            i24 = 8;
                            dVar10 = dVar8;
                            i25 = i20;
                        }
                    }
                    i20 = i25;
                    if (dVar11 != dVar10) {
                    }
                    cVar5 = cVarArr2[i26 + 1].f482d;
                    if (cVar5 != null) {
                    }
                    dVar8 = null;
                    if (dVar8 != null) {
                    }
                    dVar11 = dVar10;
                    i23 = 3;
                    i24 = 8;
                    dVar10 = dVar8;
                    i25 = i20;
                }
                int i33 = i25;
                d dVar13 = bVar.f465b;
                if (dVar13 != null) {
                    dVar13.f491F[i26].c();
                }
                d dVar14 = bVar.f467d;
                if (dVar14 != null) {
                    dVar14.f491F[i26 + 1].c();
                }
                bVar.f466c = dVar10;
                if (i33 == 0 && bVar.m) {
                    bVar.f468e = dVar10;
                } else {
                    bVar.f468e = dVar9;
                }
                bVar.f477p = bVar.f476o && bVar.f475n;
            }
            bVar.f478q = true;
            d dVar15 = bVar.f466c;
            d dVar16 = bVar.f465b;
            d dVar17 = bVar.f467d;
            d dVar18 = bVar.f468e;
            float f15 = bVar.f474k;
            boolean z16 = eVar4.f516c0[i9] == 2;
            if (i9 == 0) {
                int i34 = dVar18.f508X;
                boolean z17 = i34 == 0;
                boolean z18 = i34 == 1;
                z8 = i34 == 2;
                z9 = z16;
                z11 = z18;
                z10 = z17;
                z12 = false;
                f10 = f15;
                dVar = dVar9;
            } else {
                int i35 = dVar18.f509Y;
                boolean z19 = i35 == 0;
                boolean z20 = i35 == 1;
                f10 = f15;
                z8 = i35 == 2;
                dVar = dVar9;
                z9 = z16;
                z10 = z19;
                z11 = z20;
                z12 = false;
            }
            while (true) {
                cVarArr = eVar4.f491F;
                if (z12) {
                    break;
                }
                c cVar7 = dVar.f491F[i11];
                int i36 = z8 ? 1 : 4;
                int c3 = cVar7.c();
                boolean z21 = z12;
                int[] iArr = dVar.f516c0;
                boolean z22 = z8;
                boolean z23 = iArr[i9] == 3 && dVar.l[i9] == 0;
                c cVar8 = cVar7.f482d;
                if (cVar8 != null && dVar != dVar9) {
                    c3 = cVar8.c() + c3;
                }
                int i37 = c3;
                if (z22 && dVar != dVar9 && dVar != dVar16) {
                    i36 = 5;
                }
                boolean z24 = z23;
                c cVar9 = cVar7.f482d;
                if (cVar9 != null) {
                    if (dVar == dVar16) {
                        i18 = i21;
                        bVarArr2 = bVarArr3;
                        eVar5.f(cVar7.f485g, cVar9.f485g, i37, 6);
                    } else {
                        i18 = i21;
                        bVarArr2 = bVarArr3;
                        eVar5.f(cVar7.f485g, cVar9.f485g, i37, 8);
                    }
                    eVar5.e(cVar7.f485g, cVar7.f482d.f485g, i37, (!z24 || z22) ? i36 : 5);
                } else {
                    i18 = i21;
                    bVarArr2 = bVarArr3;
                }
                c[] cVarArr3 = dVar.f491F;
                if (z9) {
                    if (dVar.f506V == 8 || iArr[i9] != 3) {
                        i19 = 0;
                    } else {
                        i19 = 0;
                        eVar5.f(cVarArr3[i11 + 1].f485g, cVarArr3[i11].f485g, 0, 5);
                    }
                    eVar5.f(cVarArr3[i11].f485g, cVarArr[i11].f485g, i19, 8);
                }
                c cVar10 = cVarArr3[i11 + 1].f482d;
                if (cVar10 != null) {
                    dVar7 = cVar10.f480b;
                    c cVar11 = dVar7.f491F[i11].f482d;
                    if (cVar11 != null) {
                    }
                }
                dVar7 = null;
                if (dVar7 != null) {
                    dVar = dVar7;
                    z12 = z21;
                } else {
                    z12 = true;
                }
                z8 = z22;
                i21 = i18;
                bVarArr3 = bVarArr2;
            }
            boolean z25 = z8;
            int i38 = i21;
            b[] bVarArr4 = bVarArr3;
            if (dVar17 != null) {
                int i39 = i11 + 1;
                if (dVar15.f491F[i39].f482d != null) {
                    c cVar12 = dVar17.f491F[i39];
                    if (dVar17.f516c0[i9] == 3 && dVar17.l[i9] == 0 && !z25) {
                        c cVar13 = cVar12.f482d;
                        if (cVar13.f480b == eVar4) {
                            eVar5.e(cVar12.f485g, cVar13.f485g, -cVar12.c(), 5);
                            eVar5.g(cVar12.f485g, dVar15.f491F[i39].f482d.f485g, -cVar12.c(), 6);
                        }
                    }
                    if (z25) {
                        c cVar14 = cVar12.f482d;
                        if (cVar14.f480b == eVar4) {
                            eVar5.e(cVar12.f485g, cVar14.f485g, -cVar12.c(), 4);
                        }
                    }
                    eVar5.g(cVar12.f485g, dVar15.f491F[i39].f482d.f485g, -cVar12.c(), 6);
                }
            }
            if (z9) {
                int i40 = i11 + 1;
                k kVar7 = cVarArr[i40].f485g;
                c cVar15 = dVar15.f491F[i40];
                eVar5.f(kVar7, cVar15.f485g, cVar15.c(), 8);
            }
            ArrayList arrayList2 = bVar.f471h;
            if (arrayList2 != null && (size = arrayList2.size()) > 1) {
                if (bVar.f475n && !bVar.f477p) {
                    f10 = bVar.f473j;
                }
                d dVar19 = null;
                float f16 = f9;
                int i41 = 0;
                while (i41 < size) {
                    d dVar20 = (d) arrayList2.get(i41);
                    float f17 = dVar20.f510Z[i9];
                    c[] cVarArr4 = dVar20.f491F;
                    if (f17 >= f9) {
                        f11 = f17;
                    } else if (bVar.f477p) {
                        arrayList = arrayList2;
                        i15 = size;
                        eVar5.e(cVarArr4[i11 + 1].f485g, cVarArr4[i11].f485g, 0, 4);
                        z13 = false;
                        i16 = i41;
                        f13 = f9;
                        i17 = i11;
                        i41 = i16 + 1;
                        i11 = i17;
                        arrayList2 = arrayList;
                        size = i15;
                        f9 = f13;
                    } else {
                        f11 = 1.0f;
                    }
                    arrayList = arrayList2;
                    i15 = size;
                    if (f11 == f9) {
                        z13 = false;
                        eVar5.e(cVarArr4[i11 + 1].f485g, cVarArr4[i11].f485g, 0, 8);
                        i16 = i41;
                        f13 = f9;
                        i17 = i11;
                        i41 = i16 + 1;
                        i11 = i17;
                        arrayList2 = arrayList;
                        size = i15;
                        f9 = f13;
                    } else {
                        if (dVar19 != null) {
                            c[] cVarArr5 = dVar19.f491F;
                            k kVar8 = cVarArr5[i11].f485g;
                            int i42 = i11 + 1;
                            k kVar9 = cVarArr5[i42].f485g;
                            f12 = f11;
                            k kVar10 = cVarArr4[i11].f485g;
                            k kVar11 = cVarArr4[i42].f485g;
                            dVar6 = dVar20;
                            B.c k2 = eVar5.k();
                            i16 = i41;
                            float f18 = f9;
                            k2.f187b = f18;
                            f13 = f18;
                            if (f10 == f18 || f16 == f12) {
                                i17 = i11;
                                k2.f189d.h(kVar8, 1.0f);
                                k2.f189d.h(kVar9, -1.0f);
                                k2.f189d.h(kVar11, 1.0f);
                                k2.f189d.h(kVar10, -1.0f);
                            } else {
                                if (f16 == f13) {
                                    k2.f189d.h(kVar8, 1.0f);
                                    k2.f189d.h(kVar9, -1.0f);
                                } else if (f11 == f9) {
                                    k2.f189d.h(kVar10, 1.0f);
                                    k2.f189d.h(kVar11, -1.0f);
                                } else {
                                    float f19 = (f16 / f10) / (f12 / f10);
                                    i17 = i11;
                                    k2.f189d.h(kVar8, 1.0f);
                                    k2.f189d.h(kVar9, -1.0f);
                                    k2.f189d.h(kVar11, f19);
                                    k2.f189d.h(kVar10, -f19);
                                }
                                i17 = i11;
                            }
                            eVar5.c(k2);
                        } else {
                            f12 = f11;
                            dVar6 = dVar20;
                            i16 = i41;
                            f13 = f9;
                            i17 = i11;
                        }
                        dVar19 = dVar6;
                        f16 = f12;
                        i41 = i16 + 1;
                        i11 = i17;
                        arrayList2 = arrayList;
                        size = i15;
                        f9 = f13;
                    }
                }
            }
            int i43 = i11;
            if (dVar16 == null || !(dVar16 == dVar17 || z25)) {
                dVar2 = dVar17;
                if (z10 && dVar16 != null) {
                    int i44 = bVar.f473j;
                    boolean z26 = i44 > 0 && bVar.f472i == i44;
                    d dVar21 = dVar16;
                    d dVar22 = dVar21;
                    while (dVar21 != null) {
                        d dVar23 = dVar21.f514b0[i9];
                        while (true) {
                            if (dVar23 == null) {
                                i12 = 8;
                                break;
                            }
                            i12 = 8;
                            if (dVar23.f506V != 8) {
                                break;
                            } else {
                                dVar23 = dVar23.f514b0[i9];
                            }
                        }
                        if (dVar23 != null || dVar21 == dVar2) {
                            c[] cVarArr6 = dVar21.f491F;
                            c cVar16 = cVarArr6[i43];
                            k kVar12 = cVar16.f485g;
                            c cVar17 = cVar16.f482d;
                            k kVar13 = cVar17 != null ? cVar17.f485g : null;
                            if (dVar22 != dVar21) {
                                kVar13 = dVar22.f491F[i43 + 1].f485g;
                            } else if (dVar21 == dVar16 && dVar22 == dVar21) {
                                c cVar18 = dVar9.f491F[i43].f482d;
                                kVar13 = cVar18 != null ? cVar18.f485g : null;
                            }
                            int c9 = cVar16.c();
                            int i45 = i43 + 1;
                            int c10 = cVarArr6[i45].c();
                            if (dVar23 != null) {
                                cVar2 = dVar23.f491F[i43];
                                kVar3 = cVar2.f485g;
                                kVar4 = cVarArr6[i45].f485g;
                            } else {
                                cVar2 = dVar15.f491F[i45].f482d;
                                kVar3 = cVar2 != null ? cVar2.f485g : null;
                                kVar4 = cVarArr6[i45].f485g;
                            }
                            if (cVar2 != null) {
                                c10 += cVar2.c();
                            }
                            if (dVar22 != null) {
                                c9 += dVar22.f491F[i45].c();
                            }
                            if (kVar12 == null || kVar13 == null || kVar3 == null || kVar4 == null) {
                                dVar4 = dVar9;
                                dVar5 = dVar22;
                                i13 = 8;
                            } else {
                                if (dVar21 == dVar16) {
                                    c9 = dVar16.f491F[i43].c();
                                }
                                if (dVar21 == dVar2) {
                                    c10 = dVar2.f491F[i45].c();
                                }
                                dVar4 = dVar9;
                                dVar5 = dVar22;
                                i13 = 8;
                                eVar2.b(kVar12, kVar13, c9, 0.5f, kVar3, kVar4, c10, z26 ? 8 : 5);
                            }
                        } else {
                            dVar4 = dVar9;
                            dVar5 = dVar22;
                            i13 = i12;
                        }
                        if (dVar21.f506V != i13) {
                            dVar5 = dVar21;
                        }
                        dVar21 = dVar23;
                        dVar22 = dVar5;
                        dVar9 = dVar4;
                    }
                } else if (z11 && dVar16 != null) {
                    int i46 = bVar.f473j;
                    boolean z27 = i46 > 0 && bVar.f472i == i46;
                    d dVar24 = dVar16;
                    d dVar25 = dVar24;
                    while (dVar24 != null) {
                        d dVar26 = dVar24.f514b0[i9];
                        while (dVar26 != null && dVar26.f506V == 8) {
                            dVar26 = dVar26.f514b0[i9];
                        }
                        if (dVar24 != dVar16 && dVar24 != dVar2 && dVar26 != null) {
                            if (dVar26 == dVar2) {
                                dVar26 = null;
                            }
                            c[] cVarArr7 = dVar24.f491F;
                            c cVar19 = cVarArr7[i43];
                            k kVar14 = cVar19.f485g;
                            int i47 = i43 + 1;
                            k kVar15 = dVar25.f491F[i47].f485g;
                            int c11 = cVar19.c();
                            int c12 = cVarArr7[i47].c();
                            if (dVar26 != null) {
                                cVar = dVar26.f491F[i43];
                                kVar2 = cVar.f485g;
                                c cVar20 = cVar.f482d;
                                kVar = cVar20 != null ? cVar20.f485g : null;
                            } else {
                                c cVar21 = dVar2.f491F[i43];
                                k kVar16 = cVar21 != null ? cVar21.f485g : null;
                                kVar = cVarArr7[i47].f485g;
                                cVar = cVar21;
                                kVar2 = kVar16;
                            }
                            if (cVar != null) {
                                c12 += cVar.c();
                            }
                            int c13 = dVar25.f491F[i47].c() + c11;
                            k kVar17 = kVar2;
                            int i48 = c12;
                            k kVar18 = kVar;
                            int i49 = z27 ? 8 : 4;
                            if (kVar14 == null || kVar15 == null || kVar17 == null || kVar18 == null) {
                                dVar3 = dVar26;
                            } else {
                                dVar3 = dVar26;
                                eVar2.b(kVar14, kVar15, c13, 0.5f, kVar17, kVar18, i48, i49);
                            }
                            dVar26 = dVar3;
                        }
                        if (dVar24.f506V != 8) {
                            dVar25 = dVar24;
                        }
                        dVar24 = dVar26;
                    }
                    c cVar22 = dVar16.f491F[i43];
                    c cVar23 = dVar9.f491F[i43].f482d;
                    int i50 = i43 + 1;
                    c cVar24 = dVar2.f491F[i50];
                    c cVar25 = dVar15.f491F[i50].f482d;
                    if (cVar23 != null) {
                        if (dVar16 != dVar2) {
                            eVar2.e(cVar22.f485g, cVar23.f485g, cVar22.c(), 5);
                        } else if (cVar25 != null) {
                            eVar3 = eVar2;
                            eVar3.b(cVar22.f485g, cVar23.f485g, cVar22.c(), 0.5f, cVar24.f485g, cVar25.f485g, cVar24.c(), 5);
                            if (cVar25 != null && dVar16 != dVar2) {
                                eVar3.e(cVar24.f485g, cVar25.f485g, -cVar24.c(), 5);
                            }
                            if ((!z10 || z11) && dVar16 != null && dVar16 != dVar2) {
                                c[] cVarArr8 = dVar16.f491F;
                                cVar3 = cVarArr8[i43];
                                i14 = i43 + 1;
                                cVar4 = dVar2.f491F[i14];
                                c cVar26 = cVar3.f482d;
                                kVar5 = cVar26 != null ? cVar26.f485g : null;
                                c cVar27 = cVar4.f482d;
                                kVar6 = cVar27 != null ? cVar27.f485g : null;
                                if (dVar15 != dVar2) {
                                    c cVar28 = dVar15.f491F[i14].f482d;
                                    kVar6 = cVar28 != null ? cVar28.f485g : null;
                                }
                                if (dVar16 == dVar2) {
                                    cVar4 = cVarArr8[i14];
                                }
                                if (kVar5 == null && kVar6 != null) {
                                    eVar3.b(cVar3.f485g, kVar5, cVar3.c(), 0.5f, kVar6, cVar4.f485g, dVar2.f491F[i14].c(), 5);
                                }
                            }
                            i22++;
                            eVar4 = eVar;
                            eVar5 = eVar2;
                            i11 = i43;
                            i21 = i38;
                            bVarArr3 = bVarArr4;
                        }
                    }
                    eVar3 = eVar2;
                    if (cVar25 != null) {
                        eVar3.e(cVar24.f485g, cVar25.f485g, -cVar24.c(), 5);
                    }
                    if (!z10) {
                    }
                    c[] cVarArr82 = dVar16.f491F;
                    cVar3 = cVarArr82[i43];
                    i14 = i43 + 1;
                    cVar4 = dVar2.f491F[i14];
                    c cVar262 = cVar3.f482d;
                    if (cVar262 != null) {
                    }
                    c cVar272 = cVar4.f482d;
                    if (cVar272 != null) {
                    }
                    if (dVar15 != dVar2) {
                    }
                    if (dVar16 == dVar2) {
                    }
                    if (kVar5 == null) {
                        eVar3.b(cVar3.f485g, kVar5, cVar3.c(), 0.5f, kVar6, cVar4.f485g, dVar2.f491F[i14].c(), 5);
                    }
                    i22++;
                    eVar4 = eVar;
                    eVar5 = eVar2;
                    i11 = i43;
                    i21 = i38;
                    bVarArr3 = bVarArr4;
                }
            } else {
                c cVar29 = dVar9.f491F[i43];
                int i51 = i43 + 1;
                c cVar30 = dVar15.f491F[i51];
                c cVar31 = cVar29.f482d;
                k kVar19 = cVar31 != null ? cVar31.f485g : null;
                c cVar32 = cVar30.f482d;
                k kVar20 = cVar32 != null ? cVar32.f485g : null;
                c cVar33 = dVar16.f491F[i43];
                c cVar34 = dVar17.f491F[i51];
                if (kVar19 == null || kVar20 == null) {
                    dVar2 = dVar17;
                } else {
                    k kVar21 = kVar19;
                    dVar2 = dVar17;
                    eVar5.b(cVar33.f485g, kVar21, cVar33.c(), i9 == 0 ? dVar18.f503S : dVar18.f504T, kVar20, cVar34.f485g, cVar34.c(), 7);
                }
            }
            eVar3 = eVar2;
            if (!z10) {
            }
            c[] cVarArr822 = dVar16.f491F;
            cVar3 = cVarArr822[i43];
            i14 = i43 + 1;
            cVar4 = dVar2.f491F[i14];
            c cVar2622 = cVar3.f482d;
            if (cVar2622 != null) {
            }
            c cVar2722 = cVar4.f482d;
            if (cVar2722 != null) {
            }
            if (dVar15 != dVar2) {
            }
            if (dVar16 == dVar2) {
            }
            if (kVar5 == null) {
            }
            i22++;
            eVar4 = eVar;
            eVar5 = eVar2;
            i11 = i43;
            i21 = i38;
            bVarArr3 = bVarArr4;
        }
    }
}
