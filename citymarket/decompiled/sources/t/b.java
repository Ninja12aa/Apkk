package t;

import java.util.ArrayList;
import t.e;

/* loaded from: classes.dex */
abstract class b {
    static void a(f fVar, s.d dVar, int i10) {
        int i11;
        c[] cVarArr;
        int i12;
        if (i10 == 0) {
            i11 = fVar.G0;
            cVarArr = fVar.J0;
            i12 = 0;
        } else {
            i11 = fVar.H0;
            cVarArr = fVar.I0;
            i12 = 2;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            c cVar = cVarArr[i13];
            cVar.a();
            b(fVar, dVar, i10, i12, cVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
    
        if (r7 == 2) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0031, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0044, code lost:
    
        if (r7 == 2) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0245 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04ea A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x029f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0387 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x038f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c0  */
    /* JADX WARN: Type inference failed for: r2v55, types: [t.e] */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [t.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void b(f fVar, s.d dVar, int i10, int i11, c cVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        ArrayList arrayList;
        e eVar;
        d dVar2;
        d dVar3;
        d dVar4;
        e eVar2;
        int i12;
        d dVar5;
        s.i iVar;
        d dVar6;
        s.i iVar2;
        e eVar3;
        d dVar7;
        int b10;
        int i13;
        int b11;
        d dVar8;
        s.i iVar3;
        s.i iVar4;
        e eVar4;
        s.i iVar5;
        int size;
        int i14;
        ArrayList arrayList2;
        boolean z13;
        boolean z14;
        boolean z15;
        e eVar5;
        int i15;
        e eVar6 = cVar.f34100a;
        e eVar7 = cVar.f34102c;
        e eVar8 = cVar.f34101b;
        e eVar9 = cVar.f34103d;
        e eVar10 = cVar.f34104e;
        float f10 = cVar.f34110k;
        boolean z16 = fVar.M[i10] == e.b.WRAP_CONTENT;
        if (i10 == 0) {
            int i16 = eVar10.f34166m0;
            z10 = i16 == 0;
            z11 = i16 == 1;
        } else {
            int i17 = eVar10.f34168n0;
            z10 = i17 == 0;
            z11 = i17 == 1;
        }
        boolean z17 = z11;
        boolean z18 = false;
        boolean z19 = z10;
        ?? r82 = eVar6;
        while (true) {
            if (z18) {
                break;
            }
            d dVar9 = r82.J[i11];
            int i18 = z12 ? 1 : 4;
            int b12 = dVar9.b();
            e.b bVar = r82.M[i10];
            float f11 = f10;
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            if (bVar == bVar2 && r82.f34167n[i10] == 0) {
                z13 = z18;
                z14 = true;
            } else {
                z13 = z18;
                z14 = false;
            }
            d dVar10 = dVar9.f34125d;
            if (dVar10 != null && r82 != eVar6) {
                b12 += dVar10.b();
            }
            int i19 = b12;
            if (!z12 || r82 == eVar6 || r82 == eVar8) {
                z15 = z19;
            } else {
                z15 = z19;
                i18 = 5;
            }
            d dVar11 = dVar9.f34125d;
            e eVar11 = eVar10;
            if (dVar11 != null) {
                if (r82 == eVar8) {
                    eVar5 = eVar6;
                    dVar.h(dVar9.f34128g, dVar11.f34128g, i19, 6);
                } else {
                    eVar5 = eVar6;
                    dVar.h(dVar9.f34128g, dVar11.f34128g, i19, 8);
                }
                dVar.e(dVar9.f34128g, dVar9.f34125d.f34128g, i19, (!z14 || z12) ? i18 : 5);
            } else {
                eVar5 = eVar6;
            }
            if (z16) {
                if (r82.M() == 8 || r82.M[i10] != bVar2) {
                    i15 = 0;
                } else {
                    d[] dVarArr = r82.J;
                    i15 = 0;
                    dVar.h(dVarArr[i11 + 1].f34128g, dVarArr[i11].f34128g, 0, 5);
                }
                dVar.h(r82.J[i11].f34128g, fVar.J[i11].f34128g, i15, 8);
            }
            d dVar12 = r82.J[i11 + 1].f34125d;
            if (dVar12 != null) {
                ?? r22 = dVar12.f34123b;
                d dVar13 = r22.J[i11].f34125d;
                if (dVar13 != null && dVar13.f34123b == r82) {
                    r20 = r22;
                }
            }
            if (r20 != null) {
                r82 = r20;
                z18 = z13;
            } else {
                z18 = true;
            }
            z19 = z15;
            f10 = f11;
            eVar10 = eVar11;
            eVar6 = eVar5;
            r82 = r82;
        }
        e eVar12 = eVar10;
        float f12 = f10;
        e eVar13 = eVar6;
        boolean z20 = z19;
        if (eVar9 != null) {
            int i20 = i11 + 1;
            if (eVar7.J[i20].f34125d != null) {
                d dVar14 = eVar9.J[i20];
                if (eVar9.M[i10] == e.b.MATCH_CONSTRAINT && eVar9.f34167n[i10] == 0 && !z12) {
                    d dVar15 = dVar14.f34125d;
                    if (dVar15.f34123b == fVar) {
                        dVar.e(dVar14.f34128g, dVar15.f34128g, -dVar14.b(), 5);
                        dVar.j(dVar14.f34128g, eVar7.J[i20].f34125d.f34128g, -dVar14.b(), 6);
                        if (z16) {
                            int i21 = i11 + 1;
                            s.i iVar6 = fVar.J[i21].f34128g;
                            d dVar16 = eVar7.J[i21];
                            dVar.h(iVar6, dVar16.f34128g, dVar16.b(), 8);
                        }
                        arrayList = cVar.f34107h;
                        if (arrayList != null && (size = arrayList.size()) > 1) {
                            float f13 = (cVar.f34117r || cVar.f34119t) ? f12 : cVar.f34109j;
                            float f14 = 0.0f;
                            e eVar14 = null;
                            i14 = 0;
                            float f15 = 0.0f;
                            while (i14 < size) {
                                e eVar15 = (e) arrayList.get(i14);
                                float f16 = eVar15.f34174q0[i10];
                                if (f16 < f14) {
                                    if (cVar.f34119t) {
                                        d[] dVarArr2 = eVar15.J;
                                        dVar.e(dVarArr2[i11 + 1].f34128g, dVarArr2[i11].f34128g, 0, 4);
                                        arrayList2 = arrayList;
                                        i14++;
                                        arrayList = arrayList2;
                                        f14 = 0.0f;
                                    } else {
                                        f16 = 1.0f;
                                    }
                                }
                                if (f16 == f14) {
                                    d[] dVarArr3 = eVar15.J;
                                    dVar.e(dVarArr3[i11 + 1].f34128g, dVarArr3[i11].f34128g, 0, 8);
                                    arrayList2 = arrayList;
                                    i14++;
                                    arrayList = arrayList2;
                                    f14 = 0.0f;
                                } else {
                                    if (eVar14 != null) {
                                        d[] dVarArr4 = eVar14.J;
                                        s.i iVar7 = dVarArr4[i11].f34128g;
                                        int i22 = i11 + 1;
                                        s.i iVar8 = dVarArr4[i22].f34128g;
                                        d[] dVarArr5 = eVar15.J;
                                        s.i iVar9 = dVarArr5[i11].f34128g;
                                        s.i iVar10 = dVarArr5[i22].f34128g;
                                        arrayList2 = arrayList;
                                        s.b r10 = dVar.r();
                                        r10.l(f15, f13, f16, iVar7, iVar8, iVar9, iVar10);
                                        dVar.d(r10);
                                    } else {
                                        arrayList2 = arrayList;
                                    }
                                    eVar14 = eVar15;
                                    f15 = f16;
                                    i14++;
                                    arrayList = arrayList2;
                                    f14 = 0.0f;
                                }
                            }
                        }
                        if (eVar8 == null && (eVar8 == eVar9 || z12)) {
                            d dVar17 = eVar13.J[i11];
                            int i23 = i11 + 1;
                            d dVar18 = eVar7.J[i23];
                            d dVar19 = dVar17.f34125d;
                            s.i iVar11 = dVar19 != null ? dVar19.f34128g : null;
                            d dVar20 = dVar18.f34125d;
                            s.i iVar12 = dVar20 != null ? dVar20.f34128g : null;
                            d dVar21 = eVar8.J[i11];
                            d dVar22 = eVar9.J[i23];
                            if (iVar11 != null && iVar12 != null) {
                                dVar.c(dVar21.f34128g, iVar11, dVar21.b(), i10 == 0 ? eVar12.f34144b0 : eVar12.f34146c0, iVar12, dVar22.f34128g, dVar22.b(), 7);
                            }
                        } else if (z20 || eVar8 == null) {
                            int i24 = 8;
                            if (z17 && eVar8 != null) {
                                int i25 = cVar.f34109j;
                                boolean z21 = i25 <= 0 && cVar.f34108i == i25;
                                eVar = eVar8;
                                e eVar16 = eVar;
                                while (eVar != null) {
                                    e eVar17 = eVar.f34178s0[i10];
                                    while (eVar17 != null && eVar17.M() == i24) {
                                        eVar17 = eVar17.f34178s0[i10];
                                    }
                                    if (eVar == eVar8 || eVar == eVar9 || eVar17 == null) {
                                        eVar2 = eVar16;
                                        i12 = 8;
                                    } else {
                                        e eVar18 = eVar17 == eVar9 ? null : eVar17;
                                        d dVar23 = eVar.J[i11];
                                        s.i iVar13 = dVar23.f34128g;
                                        d dVar24 = dVar23.f34125d;
                                        if (dVar24 != null) {
                                            s.i iVar14 = dVar24.f34128g;
                                        }
                                        int i26 = i11 + 1;
                                        s.i iVar15 = eVar16.J[i26].f34128g;
                                        int b13 = dVar23.b();
                                        int b14 = eVar.J[i26].b();
                                        if (eVar18 != null) {
                                            dVar5 = eVar18.J[i11];
                                            iVar = dVar5.f34128g;
                                            dVar6 = dVar5.f34125d;
                                            if (dVar6 == null) {
                                                iVar2 = null;
                                                if (dVar5 != null) {
                                                    b14 += dVar5.b();
                                                }
                                                int i27 = b14;
                                                int b15 = eVar16.J[i26].b() + b13;
                                                int i28 = !z21 ? 8 : 4;
                                                if (iVar13 != null || iVar15 == null || iVar == null || iVar2 == null) {
                                                    eVar3 = eVar18;
                                                    eVar2 = eVar16;
                                                    i12 = 8;
                                                } else {
                                                    eVar3 = eVar18;
                                                    eVar2 = eVar16;
                                                    i12 = 8;
                                                    dVar.c(iVar13, iVar15, b15, 0.5f, iVar, iVar2, i27, i28);
                                                }
                                                eVar17 = eVar3;
                                            }
                                        } else {
                                            dVar5 = eVar9.J[i11];
                                            iVar = dVar5 != null ? dVar5.f34128g : null;
                                            dVar6 = eVar.J[i26];
                                        }
                                        iVar2 = dVar6.f34128g;
                                        if (dVar5 != null) {
                                        }
                                        int i272 = b14;
                                        int b152 = eVar16.J[i26].b() + b13;
                                        if (!z21) {
                                        }
                                        if (iVar13 != null) {
                                        }
                                        eVar3 = eVar18;
                                        eVar2 = eVar16;
                                        i12 = 8;
                                        eVar17 = eVar3;
                                    }
                                    if (eVar.M() == i12) {
                                        eVar = eVar2;
                                    }
                                    eVar16 = eVar;
                                    i24 = 8;
                                    eVar = eVar17;
                                }
                                d dVar25 = eVar8.J[i11];
                                dVar2 = eVar13.J[i11].f34125d;
                                int i29 = i11 + 1;
                                dVar3 = eVar9.J[i29];
                                dVar4 = eVar7.J[i29].f34125d;
                                if (dVar2 != null) {
                                    if (eVar8 != eVar9) {
                                        dVar.e(dVar25.f34128g, dVar2.f34128g, dVar25.b(), 5);
                                    } else if (dVar4 != null) {
                                        dVar.c(dVar25.f34128g, dVar2.f34128g, dVar25.b(), 0.5f, dVar3.f34128g, dVar4.f34128g, dVar3.b(), 5);
                                    }
                                }
                                if (dVar4 != null && eVar8 != eVar9) {
                                    dVar.e(dVar3.f34128g, dVar4.f34128g, -dVar3.b(), 5);
                                }
                            }
                        } else {
                            int i30 = cVar.f34109j;
                            boolean z22 = i30 > 0 && cVar.f34108i == i30;
                            e eVar19 = eVar8;
                            e eVar20 = eVar19;
                            while (eVar19 != null) {
                                e eVar21 = eVar19.f34178s0[i10];
                                while (eVar21 != null && eVar21.M() == 8) {
                                    eVar21 = eVar21.f34178s0[i10];
                                }
                                if (eVar21 != null || eVar19 == eVar9) {
                                    d dVar26 = eVar19.J[i11];
                                    s.i iVar16 = dVar26.f34128g;
                                    d dVar27 = dVar26.f34125d;
                                    s.i iVar17 = dVar27 != null ? dVar27.f34128g : null;
                                    if (eVar20 != eVar19) {
                                        dVar7 = eVar20.J[i11 + 1];
                                    } else {
                                        if (eVar19 == eVar8 && eVar20 == eVar19) {
                                            dVar7 = eVar13.J[i11].f34125d;
                                            if (dVar7 == null) {
                                                iVar17 = null;
                                            }
                                        }
                                        b10 = dVar26.b();
                                        i13 = i11 + 1;
                                        b11 = eVar19.J[i13].b();
                                        if (eVar21 == null) {
                                            dVar8 = eVar21.J[i11];
                                            s.i iVar18 = dVar8.f34128g;
                                            iVar4 = eVar19.J[i13].f34128g;
                                            iVar3 = iVar18;
                                        } else {
                                            dVar8 = eVar7.J[i13].f34125d;
                                            iVar3 = dVar8 != null ? dVar8.f34128g : null;
                                            iVar4 = eVar19.J[i13].f34128g;
                                        }
                                        if (dVar8 != null) {
                                            b11 += dVar8.b();
                                        }
                                        if (eVar20 != null) {
                                            b10 += eVar20.J[i13].b();
                                        }
                                        if (iVar16 != null && iVar17 != null && iVar3 != null && iVar4 != null) {
                                            if (eVar19 == eVar8) {
                                                b10 = eVar8.J[i11].b();
                                            }
                                            int i31 = b10;
                                            eVar4 = eVar21;
                                            dVar.c(iVar16, iVar17, i31, 0.5f, iVar3, iVar4, eVar19 != eVar9 ? eVar9.J[i13].b() : b11, !z22 ? 8 : 5);
                                            if (eVar19.M() != 8) {
                                                eVar20 = eVar19;
                                            }
                                            eVar19 = eVar4;
                                        }
                                    }
                                    iVar17 = dVar7.f34128g;
                                    b10 = dVar26.b();
                                    i13 = i11 + 1;
                                    b11 = eVar19.J[i13].b();
                                    if (eVar21 == null) {
                                    }
                                    if (dVar8 != null) {
                                    }
                                    if (eVar20 != null) {
                                    }
                                    if (iVar16 != null) {
                                        if (eVar19 == eVar8) {
                                        }
                                        int i312 = b10;
                                        if (eVar19 != eVar9) {
                                        }
                                        eVar4 = eVar21;
                                        dVar.c(iVar16, iVar17, i312, 0.5f, iVar3, iVar4, eVar19 != eVar9 ? eVar9.J[i13].b() : b11, !z22 ? 8 : 5);
                                        if (eVar19.M() != 8) {
                                        }
                                        eVar19 = eVar4;
                                    }
                                }
                                eVar4 = eVar21;
                                if (eVar19.M() != 8) {
                                }
                                eVar19 = eVar4;
                            }
                        }
                        if ((z20 && !z17) || eVar8 == null || eVar8 == eVar9) {
                            return;
                        }
                        d[] dVarArr6 = eVar8.J;
                        d dVar28 = dVarArr6[i11];
                        int i32 = i11 + 1;
                        d dVar29 = eVar9.J[i32];
                        d dVar30 = dVar28.f34125d;
                        iVar5 = dVar30 != null ? dVar30.f34128g : null;
                        d dVar31 = dVar29.f34125d;
                        s.i iVar19 = dVar31 != null ? dVar31.f34128g : null;
                        if (eVar7 != eVar9) {
                            d dVar32 = eVar7.J[i32].f34125d;
                            iVar19 = dVar32 != null ? dVar32.f34128g : null;
                        }
                        if (eVar8 == eVar9) {
                            dVar29 = dVarArr6[i32];
                        }
                        if (iVar5 == null || iVar19 == null) {
                            return;
                        }
                        dVar.c(dVar28.f34128g, iVar5, dVar28.b(), 0.5f, iVar19, dVar29.f34128g, eVar9.J[i32].b(), 5);
                        return;
                    }
                }
                if (z12) {
                    d dVar33 = dVar14.f34125d;
                    if (dVar33.f34123b == fVar) {
                        dVar.e(dVar14.f34128g, dVar33.f34128g, -dVar14.b(), 4);
                    }
                }
                dVar.j(dVar14.f34128g, eVar7.J[i20].f34125d.f34128g, -dVar14.b(), 6);
                if (z16) {
                }
                arrayList = cVar.f34107h;
                if (arrayList != null) {
                    if (cVar.f34117r) {
                    }
                    float f142 = 0.0f;
                    e eVar142 = null;
                    i14 = 0;
                    float f152 = 0.0f;
                    while (i14 < size) {
                    }
                }
                if (eVar8 == null) {
                }
                if (z20) {
                }
                int i242 = 8;
                if (z17) {
                    int i252 = cVar.f34109j;
                    if (i252 <= 0) {
                    }
                    eVar = eVar8;
                    e eVar162 = eVar;
                    while (eVar != null) {
                    }
                    d dVar252 = eVar8.J[i11];
                    dVar2 = eVar13.J[i11].f34125d;
                    int i292 = i11 + 1;
                    dVar3 = eVar9.J[i292];
                    dVar4 = eVar7.J[i292].f34125d;
                    if (dVar2 != null) {
                    }
                    if (dVar4 != null) {
                        dVar.e(dVar3.f34128g, dVar4.f34128g, -dVar3.b(), 5);
                    }
                }
                if (z20) {
                }
                d[] dVarArr62 = eVar8.J;
                d dVar282 = dVarArr62[i11];
                int i322 = i11 + 1;
                d dVar292 = eVar9.J[i322];
                d dVar302 = dVar282.f34125d;
                if (dVar302 != null) {
                }
                d dVar312 = dVar292.f34125d;
                if (dVar312 != null) {
                }
                if (eVar7 != eVar9) {
                }
                if (eVar8 == eVar9) {
                }
                if (iVar5 == null) {
                    return;
                } else {
                    return;
                }
            }
        }
        if (z16) {
        }
        arrayList = cVar.f34107h;
        if (arrayList != null) {
        }
        if (eVar8 == null) {
        }
        if (z20) {
        }
        int i2422 = 8;
        if (z17) {
        }
        if (z20) {
        }
        d[] dVarArr622 = eVar8.J;
        d dVar2822 = dVarArr622[i11];
        int i3222 = i11 + 1;
        d dVar2922 = eVar9.J[i3222];
        d dVar3022 = dVar2822.f34125d;
        if (dVar3022 != null) {
        }
        d dVar3122 = dVar2922.f34125d;
        if (dVar3122 != null) {
        }
        if (eVar7 != eVar9) {
        }
        if (eVar8 == eVar9) {
        }
        if (iVar5 == null) {
        }
    }
}
