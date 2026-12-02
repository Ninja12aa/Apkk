package n;

import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.LinearSystem;
import java.util.ArrayList;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        if (r8 == 2) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0035, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0047, code lost:
    
        if (r8 == 2) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x025d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x038b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0395 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0499 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b2  */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [n.e] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r4v44, types: [n.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void a(f fVar, LinearSystem linearSystem, int i6, int i7, c cVar) {
        boolean z6;
        boolean z7;
        boolean z8;
        float f6;
        ArrayList arrayList;
        e eVar;
        d dVar;
        d dVar2;
        LinearSystem linearSystem2;
        d dVar3;
        androidx.constraintlayout.core.f fVar2;
        androidx.constraintlayout.core.f fVar3;
        e eVar2;
        int i8;
        d dVar4;
        androidx.constraintlayout.core.f fVar4;
        e eVar3;
        int i9;
        androidx.constraintlayout.core.f fVar5;
        float f7;
        int size;
        int i10;
        float f8;
        ArrayList arrayList2;
        boolean z9;
        boolean z10;
        int i11;
        int i12 = i6;
        e eVar4 = cVar.f13729a;
        e eVar5 = cVar.f13731c;
        e eVar6 = cVar.f13730b;
        e eVar7 = cVar.f13732d;
        e eVar8 = cVar.f13733e;
        float f9 = cVar.f13739k;
        boolean z11 = fVar.Z[i12] == e.b.WRAP_CONTENT;
        if (i12 == 0) {
            int i13 = eVar8.f13822z0;
            z6 = i13 == 0;
            z7 = i13 == 1;
        } else {
            int i14 = eVar8.A0;
            z6 = i14 == 0;
            z7 = i14 == 1;
        }
        ?? r14 = eVar4;
        boolean z12 = false;
        while (true) {
            f6 = f9;
            if (z12) {
                break;
            }
            d dVar5 = r14.W[i7];
            int i15 = z8 ? 1 : 4;
            int f10 = dVar5.f();
            e.b bVar = r14.Z[i12];
            boolean z13 = z11;
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            boolean z14 = bVar == bVar2 && r14.f13819y[i12] == 0;
            boolean z15 = z8;
            d dVar6 = dVar5.f13756f;
            if (dVar6 != null && r14 != eVar4) {
                f10 += dVar6.f();
            }
            int i16 = f10;
            if (z15 && r14 != eVar4 && r14 != eVar6) {
                i15 = 8;
            }
            boolean z16 = z14;
            d dVar7 = dVar5.f13756f;
            if (dVar7 != null) {
                if (r14 == eVar6) {
                    z9 = z12;
                    z10 = z6;
                    linearSystem.h(dVar5.f13759i, dVar7.f13759i, i16, 6);
                } else {
                    z9 = z12;
                    z10 = z6;
                    linearSystem.h(dVar5.f13759i, dVar7.f13759i, i16, 8);
                }
                if (z16 && !z15) {
                    i15 = 5;
                }
                linearSystem.e(dVar5.f13759i, dVar5.f13756f.f13759i, i16, (r14 == eVar6 && z15 && r14.h0(i12)) ? 5 : i15);
            } else {
                z9 = z12;
                z10 = z6;
            }
            if (z13) {
                if (r14.V() == 8 || r14.Z[i12] != bVar2) {
                    i11 = 0;
                } else {
                    d[] dVarArr = r14.W;
                    i11 = 0;
                    linearSystem.h(dVarArr[i7 + 1].f13759i, dVarArr[i7].f13759i, 0, 5);
                }
                linearSystem.h(r14.W[i7].f13759i, fVar.W[i7].f13759i, i11, 8);
            }
            d dVar8 = r14.W[i7 + 1].f13756f;
            if (dVar8 != null) {
                ?? r42 = dVar8.f13754d;
                d dVar9 = r42.W[i7].f13756f;
                if (dVar9 != null && dVar9.f13754d == r14) {
                    r22 = r42;
                }
            }
            if (r22 != null) {
                r14 = r22;
                z12 = z9;
            } else {
                z12 = true;
            }
            f9 = f6;
            z11 = z13;
            z8 = z15;
            z6 = z10;
            r14 = r14;
        }
        boolean z17 = z11;
        boolean z18 = z8;
        boolean z19 = z6;
        if (eVar7 != null) {
            int i17 = i7 + 1;
            if (eVar5.W[i17].f13756f != null) {
                d dVar10 = eVar7.W[i17];
                if (eVar7.Z[i12] == e.b.MATCH_CONSTRAINT && eVar7.f13819y[i12] == 0 && !z18) {
                    d dVar11 = dVar10.f13756f;
                    if (dVar11.f13754d == fVar) {
                        linearSystem.e(dVar10.f13759i, dVar11.f13759i, -dVar10.f(), 5);
                        linearSystem.j(dVar10.f13759i, eVar5.W[i17].f13756f.f13759i, -dVar10.f(), 6);
                        if (z17) {
                            int i18 = i7 + 1;
                            androidx.constraintlayout.core.f fVar6 = fVar.W[i18].f13759i;
                            d dVar12 = eVar5.W[i18];
                            linearSystem.h(fVar6, dVar12.f13759i, dVar12.f(), 8);
                        }
                        arrayList = cVar.f13736h;
                        if (arrayList != null && (size = arrayList.size()) > 1) {
                            float f11 = (cVar.f13746r || cVar.f13748t) ? f6 : cVar.f13738j;
                            float f12 = 0.0f;
                            float f13 = 0.0f;
                            e eVar9 = null;
                            i10 = 0;
                            while (i10 < size) {
                                e eVar10 = (e) arrayList.get(i10);
                                float f14 = eVar10.D0[i12];
                                if (f14 >= f12) {
                                    f8 = f12;
                                } else if (cVar.f13748t) {
                                    d[] dVarArr2 = eVar10.W;
                                    f8 = f12;
                                    linearSystem.e(dVarArr2[i7 + 1].f13759i, dVarArr2[i7].f13759i, 0, 4);
                                    arrayList2 = arrayList;
                                    i10++;
                                    f12 = f8;
                                    arrayList = arrayList2;
                                } else {
                                    f8 = f12;
                                    f14 = 1.0f;
                                }
                                float f15 = f14;
                                if (f15 == f8) {
                                    d[] dVarArr3 = eVar10.W;
                                    linearSystem.e(dVarArr3[i7 + 1].f13759i, dVarArr3[i7].f13759i, 0, 8);
                                    arrayList2 = arrayList;
                                    i10++;
                                    f12 = f8;
                                    arrayList = arrayList2;
                                } else {
                                    if (eVar9 != null) {
                                        d[] dVarArr4 = eVar9.W;
                                        androidx.constraintlayout.core.f fVar7 = dVarArr4[i7].f13759i;
                                        int i19 = i7 + 1;
                                        androidx.constraintlayout.core.f fVar8 = dVarArr4[i19].f13759i;
                                        d[] dVarArr5 = eVar10.W;
                                        arrayList2 = arrayList;
                                        androidx.constraintlayout.core.f fVar9 = dVarArr5[i7].f13759i;
                                        androidx.constraintlayout.core.f fVar10 = dVarArr5[i19].f13759i;
                                        ArrayRow r6 = linearSystem.r();
                                        r6.l(f13, f11, f15, fVar7, fVar8, fVar9, fVar10);
                                        linearSystem.d(r6);
                                    } else {
                                        arrayList2 = arrayList;
                                    }
                                    eVar9 = eVar10;
                                    f13 = f15;
                                    i10++;
                                    f12 = f8;
                                    arrayList = arrayList2;
                                }
                            }
                        }
                        if (eVar6 == null && (eVar6 == eVar7 || z18)) {
                            d dVar13 = eVar4.W[i7];
                            int i20 = i7 + 1;
                            d dVar14 = eVar5.W[i20];
                            d dVar15 = dVar13.f13756f;
                            androidx.constraintlayout.core.f fVar11 = dVar15 != null ? dVar15.f13759i : null;
                            d dVar16 = dVar14.f13756f;
                            androidx.constraintlayout.core.f fVar12 = dVar16 != null ? dVar16.f13759i : null;
                            d dVar17 = eVar6.W[i7];
                            if (eVar7 != null) {
                                dVar14 = eVar7.W[i20];
                            }
                            if (fVar11 != null && fVar12 != null) {
                                if (i12 == 0) {
                                    f7 = eVar8.f13800o0;
                                } else {
                                    f7 = eVar8.f13802p0;
                                }
                                linearSystem.c(dVar17.f13759i, fVar11, dVar17.f(), f7, fVar12, dVar14.f13759i, dVar14.f(), 7);
                            }
                        } else if (!z19 && eVar6 != null) {
                            int i21 = cVar.f13738j;
                            boolean z20 = i21 > 0 && cVar.f13737i == i21;
                            e eVar11 = eVar6;
                            e eVar12 = eVar11;
                            while (eVar11 != null) {
                                e eVar13 = eVar11.F0[i12];
                                while (true) {
                                    if (eVar13 == null) {
                                        i8 = 8;
                                        break;
                                    }
                                    i8 = 8;
                                    if (eVar13.V() != 8) {
                                        break;
                                    } else {
                                        eVar13 = eVar13.F0[i12];
                                    }
                                }
                                if (eVar13 != null || eVar11 == eVar7) {
                                    d dVar18 = eVar11.W[i7];
                                    androidx.constraintlayout.core.f fVar13 = dVar18.f13759i;
                                    d dVar19 = dVar18.f13756f;
                                    androidx.constraintlayout.core.f fVar14 = dVar19 != null ? dVar19.f13759i : null;
                                    if (eVar12 != eVar11) {
                                        fVar14 = eVar12.W[i7 + 1].f13759i;
                                    } else if (eVar11 == eVar6) {
                                        d dVar20 = eVar4.W[i7].f13756f;
                                        fVar14 = dVar20 != null ? dVar20.f13759i : null;
                                    }
                                    int f16 = dVar18.f();
                                    int i22 = i7 + 1;
                                    int f17 = eVar11.W[i22].f();
                                    if (eVar13 != null) {
                                        dVar4 = eVar13.W[i7];
                                        fVar4 = dVar4.f13759i;
                                    } else {
                                        dVar4 = eVar5.W[i22].f13756f;
                                        fVar4 = dVar4 != null ? dVar4.f13759i : null;
                                    }
                                    androidx.constraintlayout.core.f fVar15 = eVar11.W[i22].f13759i;
                                    if (dVar4 != null) {
                                        f17 += dVar4.f();
                                    }
                                    int f18 = f16 + eVar12.W[i22].f();
                                    if (fVar13 == null || fVar14 == null || fVar4 == null || fVar15 == null) {
                                        eVar3 = eVar13;
                                        i9 = 8;
                                    } else {
                                        if (eVar11 == eVar6) {
                                            f18 = eVar6.W[i7].f();
                                        }
                                        if (eVar11 == eVar7) {
                                            f17 = eVar7.W[i22].f();
                                        }
                                        eVar3 = eVar13;
                                        i9 = 8;
                                        linearSystem.c(fVar13, fVar14, f18, 0.5f, fVar4, fVar15, f17, z20 ? 8 : 5);
                                        if (eVar11.V() == i9) {
                                            eVar12 = eVar11;
                                        }
                                        i12 = i6;
                                        eVar11 = eVar3;
                                    }
                                } else {
                                    eVar3 = eVar13;
                                    i9 = i8;
                                }
                                if (eVar11.V() == i9) {
                                }
                                i12 = i6;
                                eVar11 = eVar3;
                            }
                        } else if (z7 && eVar6 != null) {
                            int i23 = cVar.f13738j;
                            boolean z21 = i23 <= 0 && cVar.f13737i == i23;
                            eVar = eVar6;
                            e eVar14 = eVar;
                            while (eVar != null) {
                                e eVar15 = eVar.F0[i6];
                                while (eVar15 != null && eVar15.V() == 8) {
                                    eVar15 = eVar15.F0[i6];
                                }
                                if (eVar != eVar6 && eVar != eVar7 && eVar15 != null) {
                                    if (eVar15 == eVar7) {
                                        eVar15 = null;
                                    }
                                    d dVar21 = eVar.W[i7];
                                    androidx.constraintlayout.core.f fVar16 = dVar21.f13759i;
                                    d dVar22 = dVar21.f13756f;
                                    if (dVar22 != null) {
                                        androidx.constraintlayout.core.f fVar17 = dVar22.f13759i;
                                    }
                                    int i24 = i7 + 1;
                                    androidx.constraintlayout.core.f fVar18 = eVar14.W[i24].f13759i;
                                    int f19 = dVar21.f();
                                    int f20 = eVar.W[i24].f();
                                    if (eVar15 != null) {
                                        dVar3 = eVar15.W[i7];
                                        fVar2 = dVar3.f13759i;
                                        d dVar23 = dVar3.f13756f;
                                        fVar3 = dVar23 != null ? dVar23.f13759i : null;
                                    } else {
                                        dVar3 = eVar7.W[i7];
                                        fVar2 = dVar3 != null ? dVar3.f13759i : null;
                                        fVar3 = eVar.W[i24].f13759i;
                                    }
                                    if (dVar3 != null) {
                                        f20 += dVar3.f();
                                    }
                                    int f21 = f19 + eVar14.W[i24].f();
                                    int i25 = z21 ? 8 : 4;
                                    if (fVar16 == null || fVar18 == null || fVar2 == null || fVar3 == null) {
                                        eVar2 = eVar15;
                                    } else {
                                        eVar2 = eVar15;
                                        linearSystem.c(fVar16, fVar18, f21, 0.5f, fVar2, fVar3, f20, i25);
                                    }
                                    eVar15 = eVar2;
                                }
                                if (eVar.V() != 8) {
                                    eVar14 = eVar;
                                }
                                eVar = eVar15;
                            }
                            d dVar24 = eVar6.W[i7];
                            dVar = eVar4.W[i7].f13756f;
                            int i26 = i7 + 1;
                            d dVar25 = eVar7.W[i26];
                            dVar2 = eVar5.W[i26].f13756f;
                            if (dVar != null) {
                                if (eVar6 != eVar7) {
                                    linearSystem.e(dVar24.f13759i, dVar.f13759i, dVar24.f(), 5);
                                } else if (dVar2 != null) {
                                    linearSystem2 = linearSystem;
                                    linearSystem2.c(dVar24.f13759i, dVar.f13759i, dVar24.f(), 0.5f, dVar25.f13759i, dVar2.f13759i, dVar25.f(), 5);
                                    if (dVar2 != null && eVar6 != eVar7) {
                                        linearSystem2.e(dVar25.f13759i, dVar2.f13759i, -dVar25.f(), 5);
                                    }
                                    if ((z19 && !z7) || eVar6 == null || eVar6 == eVar7) {
                                        return;
                                    }
                                    d[] dVarArr6 = eVar6.W;
                                    d dVar26 = dVarArr6[i7];
                                    if (eVar7 == null) {
                                        eVar7 = eVar6;
                                    }
                                    int i27 = i7 + 1;
                                    d dVar27 = eVar7.W[i27];
                                    d dVar28 = dVar26.f13756f;
                                    fVar5 = dVar28 == null ? dVar28.f13759i : null;
                                    d dVar29 = dVar27.f13756f;
                                    androidx.constraintlayout.core.f fVar19 = dVar29 == null ? dVar29.f13759i : null;
                                    if (eVar5 != eVar7) {
                                        d dVar30 = eVar5.W[i27].f13756f;
                                        fVar19 = dVar30 != null ? dVar30.f13759i : null;
                                    }
                                    if (eVar6 == eVar7) {
                                        dVar27 = dVarArr6[i27];
                                    }
                                    if (fVar5 != null || fVar19 == null) {
                                        return;
                                    }
                                    linearSystem2.c(dVar26.f13759i, fVar5, dVar26.f(), 0.5f, fVar19, dVar27.f13759i, eVar7.W[i27].f(), 5);
                                    return;
                                }
                            }
                            linearSystem2 = linearSystem;
                            if (dVar2 != null) {
                                linearSystem2.e(dVar25.f13759i, dVar2.f13759i, -dVar25.f(), 5);
                            }
                            if (z19) {
                            }
                            d[] dVarArr62 = eVar6.W;
                            d dVar262 = dVarArr62[i7];
                            if (eVar7 == null) {
                            }
                            int i272 = i7 + 1;
                            d dVar272 = eVar7.W[i272];
                            d dVar282 = dVar262.f13756f;
                            if (dVar282 == null) {
                            }
                            d dVar292 = dVar272.f13756f;
                            if (dVar292 == null) {
                            }
                            if (eVar5 != eVar7) {
                            }
                            if (eVar6 == eVar7) {
                            }
                            if (fVar5 != null) {
                                return;
                            } else {
                                return;
                            }
                        }
                        linearSystem2 = linearSystem;
                        if (z19) {
                        }
                        d[] dVarArr622 = eVar6.W;
                        d dVar2622 = dVarArr622[i7];
                        if (eVar7 == null) {
                        }
                        int i2722 = i7 + 1;
                        d dVar2722 = eVar7.W[i2722];
                        d dVar2822 = dVar2622.f13756f;
                        if (dVar2822 == null) {
                        }
                        d dVar2922 = dVar2722.f13756f;
                        if (dVar2922 == null) {
                        }
                        if (eVar5 != eVar7) {
                        }
                        if (eVar6 == eVar7) {
                        }
                        if (fVar5 != null) {
                        }
                    }
                }
                if (z18) {
                    d dVar31 = dVar10.f13756f;
                    if (dVar31.f13754d == fVar) {
                        linearSystem.e(dVar10.f13759i, dVar31.f13759i, -dVar10.f(), 4);
                    }
                }
                linearSystem.j(dVar10.f13759i, eVar5.W[i17].f13756f.f13759i, -dVar10.f(), 6);
                if (z17) {
                }
                arrayList = cVar.f13736h;
                if (arrayList != null) {
                    if (cVar.f13746r) {
                    }
                    float f122 = 0.0f;
                    float f132 = 0.0f;
                    e eVar92 = null;
                    i10 = 0;
                    while (i10 < size) {
                    }
                }
                if (eVar6 == null) {
                }
                if (!z19) {
                }
                if (z7) {
                    int i232 = cVar.f13738j;
                    if (i232 <= 0) {
                    }
                    eVar = eVar6;
                    e eVar142 = eVar;
                    while (eVar != null) {
                    }
                    d dVar242 = eVar6.W[i7];
                    dVar = eVar4.W[i7].f13756f;
                    int i262 = i7 + 1;
                    d dVar252 = eVar7.W[i262];
                    dVar2 = eVar5.W[i262].f13756f;
                    if (dVar != null) {
                    }
                    linearSystem2 = linearSystem;
                    if (dVar2 != null) {
                    }
                    if (z19) {
                    }
                    d[] dVarArr6222 = eVar6.W;
                    d dVar26222 = dVarArr6222[i7];
                    if (eVar7 == null) {
                    }
                    int i27222 = i7 + 1;
                    d dVar27222 = eVar7.W[i27222];
                    d dVar28222 = dVar26222.f13756f;
                    if (dVar28222 == null) {
                    }
                    d dVar29222 = dVar27222.f13756f;
                    if (dVar29222 == null) {
                    }
                    if (eVar5 != eVar7) {
                    }
                    if (eVar6 == eVar7) {
                    }
                    if (fVar5 != null) {
                    }
                }
                linearSystem2 = linearSystem;
                if (z19) {
                }
                d[] dVarArr62222 = eVar6.W;
                d dVar262222 = dVarArr62222[i7];
                if (eVar7 == null) {
                }
                int i272222 = i7 + 1;
                d dVar272222 = eVar7.W[i272222];
                d dVar282222 = dVar262222.f13756f;
                if (dVar282222 == null) {
                }
                d dVar292222 = dVar272222.f13756f;
                if (dVar292222 == null) {
                }
                if (eVar5 != eVar7) {
                }
                if (eVar6 == eVar7) {
                }
                if (fVar5 != null) {
                }
            }
        }
        if (z17) {
        }
        arrayList = cVar.f13736h;
        if (arrayList != null) {
        }
        if (eVar6 == null) {
        }
        if (!z19) {
        }
        if (z7) {
        }
        linearSystem2 = linearSystem;
        if (z19) {
        }
        d[] dVarArr622222 = eVar6.W;
        d dVar2622222 = dVarArr622222[i7];
        if (eVar7 == null) {
        }
        int i2722222 = i7 + 1;
        d dVar2722222 = eVar7.W[i2722222];
        d dVar2822222 = dVar2622222.f13756f;
        if (dVar2822222 == null) {
        }
        d dVar2922222 = dVar2722222.f13756f;
        if (dVar2922222 == null) {
        }
        if (eVar5 != eVar7) {
        }
        if (eVar6 == eVar7) {
        }
        if (fVar5 != null) {
        }
    }

    public static void b(f fVar, LinearSystem linearSystem, ArrayList arrayList, int i6) {
        int i7;
        c[] cVarArr;
        int i8;
        if (i6 == 0) {
            i7 = fVar.W0;
            cVarArr = fVar.Z0;
            i8 = 0;
        } else {
            i7 = fVar.X0;
            cVarArr = fVar.Y0;
            i8 = 2;
        }
        for (int i9 = 0; i9 < i7; i9++) {
            c cVar = cVarArr[i9];
            cVar.a();
            if (arrayList == null || arrayList.contains(cVar.f13729a)) {
                a(fVar, linearSystem, i6, i8, cVar);
            }
        }
    }
}
