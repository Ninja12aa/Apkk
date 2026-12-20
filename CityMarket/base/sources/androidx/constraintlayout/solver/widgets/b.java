package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import java.util.ArrayList;

/* JADX INFO: compiled from: Chain.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    /* JADX WARN: Code duplicated, block: B:176:0x0273  */
    /* JADX WARN: Code duplicated, block: B:200:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:292:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:405:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:406:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:409:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:410:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:412:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:414:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:416:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:418:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:420:0x06f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:429:0x0710 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x0115  */
    public static void a(d dVar, androidx.constraintlayout.solver.c cVar, int i10) {
        int i11;
        c[] cVarArr;
        int i12;
        int i13;
        int i14;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        ConstraintAnchor[] constraintAnchorArr;
        float f10;
        ConstraintWidget constraintWidget;
        ConstraintAnchor[] constraintAnchorArr2;
        int i15;
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        SolverVariable solverVariable;
        ConstraintAnchor constraintAnchor3;
        SolverVariable solverVariable2;
        SolverVariable solverVariable3;
        int i16;
        int i17;
        SolverVariable solverVariable4;
        ConstraintAnchor constraintAnchor4;
        SolverVariable solverVariable5;
        ConstraintAnchor constraintAnchor5;
        SolverVariable solverVariable6;
        SolverVariable solverVariable7;
        int size;
        boolean z14;
        d dVar2;
        ConstraintWidget constraintWidget2;
        int i18;
        boolean z15;
        ConstraintWidget constraintWidget3;
        d dVar3 = dVar;
        if (i10 == 0) {
            i11 = dVar3.f14225m0;
            cVarArr = dVar3.f14228p0;
            i12 = 0;
        } else {
            i11 = dVar3.f14226n0;
            cVarArr = dVar3.f14227o0;
            i12 = 2;
        }
        int i19 = 0;
        while (i19 < i11) {
            c cVar2 = cVarArr[i19];
            boolean z16 = cVar2.f14217q;
            ConstraintWidget constraintWidget4 = cVar2.f14201a;
            int i20 = 1;
            int i21 = 8;
            if (z16) {
                i13 = i19;
                i14 = i11;
                z10 = true;
            } else {
                int i22 = cVar2.f14212l;
                int i23 = i22 * 2;
                ConstraintWidget constraintWidget5 = constraintWidget4;
                ConstraintWidget constraintWidget6 = constraintWidget5;
                boolean z17 = false;
                while (!z17) {
                    cVar2.f14209i += i20;
                    constraintWidget5.f14119d0[i22] = null;
                    constraintWidget5.f14117c0[i22] = null;
                    int i24 = constraintWidget5.f14109X;
                    ConstraintAnchor[] constraintAnchorArr3 = constraintWidget5.f14092G;
                    if (i24 != i21) {
                        constraintWidget5.i(i22);
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        constraintAnchorArr3[i23].c();
                        int i25 = i23 + 1;
                        constraintAnchorArr3[i25].c();
                        constraintAnchorArr3[i23].c();
                        constraintAnchorArr3[i25].c();
                        if (cVar2.f14202b == null) {
                            cVar2.f14202b = constraintWidget5;
                        }
                        cVar2.f14204d = constraintWidget5;
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidget5.f14095J[i22];
                        if (dimensionBehaviour2 == dimensionBehaviour) {
                            int i26 = constraintWidget5.f14127l[i22];
                            z15 = z17;
                            if (i26 == 0 || i26 == 3 || i26 == 2) {
                                cVar2.f14210j++;
                                float f11 = constraintWidget5.f14115b0[i22];
                                if (f11 > 0.0f) {
                                    cVar2.f14211k += f11;
                                }
                                if (constraintWidget5.f14109X != 8 && dimensionBehaviour2 == dimensionBehaviour && (i26 == 0 || i26 == 3)) {
                                    if (f11 < 0.0f) {
                                        cVar2.f14214n = true;
                                    } else {
                                        cVar2.f14215o = true;
                                    }
                                    if (cVar2.f14208h == null) {
                                        cVar2.f14208h = new ArrayList<>();
                                    }
                                    cVar2.f14208h.add(constraintWidget5);
                                }
                                if (cVar2.f14206f == null) {
                                    cVar2.f14206f = constraintWidget5;
                                }
                                ConstraintWidget constraintWidget7 = cVar2.f14207g;
                                if (constraintWidget7 != null) {
                                    constraintWidget7.f14117c0[i22] = constraintWidget5;
                                }
                                cVar2.f14207g = constraintWidget5;
                            } else {
                                i19 = i19;
                            }
                            if (i22 == 0) {
                                if (constraintWidget5.f14125j == 0 && constraintWidget5.f14128m == 0) {
                                    int i27 = constraintWidget5.f14129n;
                                }
                            } else if (constraintWidget5.f14126k == 0 && constraintWidget5.f14131p == 0) {
                                int i28 = constraintWidget5.f14132q;
                            }
                        } else {
                            z15 = z17;
                            i19 = i19;
                            i11 = i11;
                        }
                    } else {
                        z15 = z17;
                        i19 = i19;
                        i11 = i11;
                    }
                    ConstraintWidget constraintWidget8 = constraintWidget6;
                    if (constraintWidget8 != constraintWidget5) {
                        constraintWidget8.f14119d0[i22] = constraintWidget5;
                    }
                    ConstraintAnchor constraintAnchor6 = constraintAnchorArr3[i23 + 1].f14081d;
                    if (constraintAnchor6 != null) {
                        constraintWidget3 = constraintAnchor6.f14079b;
                        ConstraintAnchor constraintAnchor7 = constraintWidget3.f14092G[i23].f14081d;
                        if (constraintAnchor7 == null || constraintAnchor7.f14079b != constraintWidget5) {
                            constraintWidget3 = null;
                        }
                    } else {
                        constraintWidget3 = null;
                    }
                    if (constraintWidget3 != null) {
                        z17 = z15;
                    } else {
                        constraintWidget3 = constraintWidget5;
                        z17 = true;
                    }
                    constraintWidget6 = constraintWidget5;
                    i19 = i19;
                    i11 = i11;
                    i21 = 8;
                    constraintWidget5 = constraintWidget3;
                    i20 = 1;
                }
                i13 = i19;
                i14 = i11;
                ConstraintWidget constraintWidget9 = cVar2.f14202b;
                if (constraintWidget9 != null) {
                    constraintWidget9.f14092G[i23].c();
                }
                ConstraintWidget constraintWidget10 = cVar2.f14204d;
                if (constraintWidget10 != null) {
                    constraintWidget10.f14092G[i23 + 1].c();
                }
                cVar2.f14203c = constraintWidget5;
                if (i22 == 0 && cVar2.f14213m) {
                    cVar2.f14205e = constraintWidget5;
                } else {
                    cVar2.f14205e = constraintWidget4;
                }
                cVar2.f14216p = cVar2.f14215o && cVar2.f14214n;
                z10 = true;
            }
            cVar2.f14217q = z10;
            ConstraintWidget constraintWidget11 = cVar2.f14203c;
            ConstraintWidget constraintWidget12 = cVar2.f14202b;
            ConstraintWidget constraintWidget13 = cVar2.f14204d;
            ConstraintWidget constraintWidget14 = cVar2.f14205e;
            float f12 = cVar2.f14211k;
            boolean z18 = dVar3.f14095J[i10] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (i10 == 0) {
                int i29 = constraintWidget14.f14111Z;
                boolean z19 = i29 == 0;
                boolean z20 = i29 == 1;
                z11 = i29 == 2;
                z12 = z20;
                z13 = z19;
            } else {
                int i30 = constraintWidget14.f14113a0;
                boolean z21 = i30 == 0;
                boolean z22 = i30 == 1;
                z11 = i30 == 2;
                z12 = z22;
                z13 = z21;
            }
            boolean z23 = false;
            while (true) {
                constraintAnchorArr = dVar3.f14092G;
                f10 = f12;
                if (z23) {
                    break;
                }
                ConstraintAnchor constraintAnchor8 = constraintWidget4.f14092G[i12];
                int i31 = z11 ? 1 : 4;
                int iC = constraintAnchor8.c();
                boolean z24 = z23;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget4.f14095J;
                c[] cVarArr2 = cVarArr;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr[i10];
                ConstraintWidget constraintWidget15 = constraintWidget14;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z25 = dimensionBehaviour3 == dimensionBehaviour4 && constraintWidget4.f14127l[i10] == 0;
                ConstraintAnchor constraintAnchor9 = constraintAnchor8.f14081d;
                if (constraintAnchor9 != null && constraintWidget4 != constraintWidget4) {
                    iC = constraintAnchor9.c() + iC;
                }
                int i32 = iC;
                if (z11 && constraintWidget4 != constraintWidget4 && constraintWidget4 != constraintWidget12) {
                    i31 = 5;
                }
                ConstraintAnchor constraintAnchor10 = constraintAnchor8.f14081d;
                if (constraintAnchor10 != null) {
                    if (constraintWidget4 == constraintWidget12) {
                        cVar.f(constraintAnchor8.f14084g, constraintAnchor10.f14084g, i32, 6);
                    } else {
                        cVar.f(constraintAnchor8.f14084g, constraintAnchor10.f14084g, i32, 8);
                    }
                    cVar.e(constraintAnchor8.f14084g, constraintAnchor8.f14081d.f14084g, i32, (!z25 || z11) ? i31 : 5);
                } else {
                    constraintWidget12 = constraintWidget12;
                }
                ConstraintAnchor[] constraintAnchorArr4 = constraintWidget4.f14092G;
                if (z18) {
                    if (constraintWidget4.f14109X == 8 || dimensionBehaviourArr[i10] != dimensionBehaviour4) {
                        i18 = 0;
                    } else {
                        i18 = 0;
                        cVar.f(constraintAnchorArr4[i12 + 1].f14084g, constraintAnchorArr4[i12].f14084g, 0, 5);
                    }
                    cVar.f(constraintAnchorArr4[i12].f14084g, constraintAnchorArr[i12].f14084g, i18, 8);
                }
                ConstraintAnchor constraintAnchor11 = constraintAnchorArr4[i12 + 1].f14081d;
                if (constraintAnchor11 != null) {
                    constraintWidget2 = constraintAnchor11.f14079b;
                    ConstraintAnchor constraintAnchor12 = constraintWidget2.f14092G[i12].f14081d;
                    if (constraintAnchor12 == null || constraintAnchor12.f14079b != constraintWidget4) {
                        constraintWidget2 = null;
                    }
                } else {
                    constraintWidget2 = null;
                }
                if (constraintWidget2 != null) {
                    constraintWidget4 = constraintWidget2;
                    z23 = z24;
                } else {
                    z23 = true;
                }
                dVar3 = dVar;
                f12 = f10;
                constraintWidget4 = constraintWidget4;
                cVarArr = cVarArr2;
                constraintWidget14 = constraintWidget15;
                cVar2 = cVar2;
                constraintWidget12 = constraintWidget12;
            }
            c cVar3 = cVar2;
            ConstraintWidget constraintWidget16 = constraintWidget14;
            ConstraintWidget constraintWidget17 = constraintWidget4;
            ConstraintWidget constraintWidget18 = constraintWidget12;
            c[] cVarArr3 = cVarArr;
            if (constraintWidget13 != null) {
                int i33 = i12 + 1;
                if (constraintWidget11.f14092G[i33].f14081d != null) {
                    ConstraintAnchor constraintAnchor13 = constraintWidget13.f14092G[i33];
                    if (constraintWidget13.f14095J[i10] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget13.f14127l[i10] == 0 && !z11) {
                        ConstraintAnchor constraintAnchor14 = constraintAnchor13.f14081d;
                        dVar2 = dVar;
                        if (constraintAnchor14.f14079b == dVar2) {
                            cVar.e(constraintAnchor13.f14084g, constraintAnchor14.f14084g, -constraintAnchor13.c(), 5);
                        }
                        cVar.g(constraintAnchor13.f14084g, constraintWidget11.f14092G[i33].f14081d.f14084g, -constraintAnchor13.c(), 6);
                    } else {
                        dVar2 = dVar;
                    }
                    if (z11) {
                        ConstraintAnchor constraintAnchor15 = constraintAnchor13.f14081d;
                        if (constraintAnchor15.f14079b == dVar2) {
                            cVar.e(constraintAnchor13.f14084g, constraintAnchor15.f14084g, -constraintAnchor13.c(), 4);
                        }
                    }
                    cVar.g(constraintAnchor13.f14084g, constraintWidget11.f14092G[i33].f14081d.f14084g, -constraintAnchor13.c(), 6);
                }
            }
            if (z18) {
                int i34 = i12 + 1;
                SolverVariable solverVariable8 = constraintAnchorArr[i34].f14084g;
                ConstraintAnchor constraintAnchor16 = constraintWidget11.f14092G[i34];
                cVar.f(solverVariable8, constraintAnchor16.f14084g, constraintAnchor16.c(), 8);
            }
            ArrayList<ConstraintWidget> arrayList = cVar3.f14208h;
            if (arrayList != null && (size = arrayList.size()) > 1) {
                float f13 = (!cVar3.f14214n || cVar3.f14216p) ? f10 : cVar3.f14210j;
                ConstraintWidget constraintWidget19 = null;
                int i35 = 0;
                float f14 = 0.0f;
                while (i35 < size) {
                    ConstraintWidget constraintWidget20 = arrayList.get(i35);
                    float f15 = constraintWidget20.f14115b0[i10];
                    ConstraintAnchor[] constraintAnchorArr5 = constraintWidget20.f14092G;
                    ArrayList<ConstraintWidget> arrayList2 = arrayList;
                    if (f15 < 0.0f) {
                        if (cVar3.f14216p) {
                            SolverVariable solverVariable9 = constraintAnchorArr5[i12 + 1].f14084g;
                            SolverVariable solverVariable10 = constraintAnchorArr5[i12].f14084g;
                            z14 = false;
                            cVar.e(solverVariable9, solverVariable10, 0, 4);
                        } else {
                            f15 = 1.0f;
                        }
                        size = size;
                        i35++;
                        arrayList = arrayList2;
                        size = size;
                    }
                    if (f15 == 0.0f) {
                        SolverVariable solverVariable11 = constraintAnchorArr5[i12 + 1].f14084g;
                        SolverVariable solverVariable12 = constraintAnchorArr5[i12].f14084g;
                        z14 = false;
                        cVar.e(solverVariable11, solverVariable12, 0, 8);
                        size = size;
                    } else {
                        if (constraintWidget19 != null) {
                            ConstraintAnchor[] constraintAnchorArr6 = constraintWidget19.f14092G;
                            SolverVariable solverVariable13 = constraintAnchorArr6[i12].f14084g;
                            int i36 = i12 + 1;
                            SolverVariable solverVariable14 = constraintAnchorArr6[i36].f14084g;
                            SolverVariable solverVariable15 = constraintAnchorArr5[i12].f14084g;
                            SolverVariable solverVariable16 = constraintAnchorArr5[i36].f14084g;
                            androidx.constraintlayout.solver.b bVarK = cVar.k();
                            bVarK.f14041b = 0.0f;
                            if (f13 == 0.0f || f14 == f15) {
                                bVarK.f14043d.i(solverVariable13, 1.0f);
                                bVarK.f14043d.i(solverVariable14, -1.0f);
                                bVarK.f14043d.i(solverVariable16, 1.0f);
                                bVarK.f14043d.i(solverVariable15, -1.0f);
                            } else if (f14 == 0.0f) {
                                bVarK.f14043d.i(solverVariable13, 1.0f);
                                bVarK.f14043d.i(solverVariable14, -1.0f);
                            } else if (f15 == 0.0f) {
                                bVarK.f14043d.i(solverVariable15, 1.0f);
                                bVarK.f14043d.i(solverVariable16, -1.0f);
                            } else {
                                float f16 = (f14 / f13) / (f15 / f13);
                                bVarK.f14043d.i(solverVariable13, 1.0f);
                                bVarK.f14043d.i(solverVariable14, -1.0f);
                                bVarK.f14043d.i(solverVariable16, f16);
                                bVarK.f14043d.i(solverVariable15, -f16);
                            }
                            cVar.c(bVarK);
                        } else {
                            f15 = f15;
                        }
                        f14 = f15;
                        constraintWidget19 = constraintWidget20;
                    }
                    i35++;
                    arrayList = arrayList2;
                    size = size;
                }
            }
            if (constraintWidget18 != null) {
                constraintWidget = constraintWidget18;
                if (constraintWidget == constraintWidget13 || z11) {
                    ConstraintAnchor constraintAnchor17 = constraintWidget17.f14092G[i12];
                    int i37 = i12 + 1;
                    ConstraintAnchor constraintAnchor18 = constraintWidget11.f14092G[i37];
                    ConstraintAnchor constraintAnchor19 = constraintAnchor17.f14081d;
                    SolverVariable solverVariable17 = constraintAnchor19 != null ? constraintAnchor19.f14084g : null;
                    ConstraintAnchor constraintAnchor20 = constraintAnchor18.f14081d;
                    SolverVariable solverVariable18 = constraintAnchor20 != null ? constraintAnchor20.f14084g : null;
                    ConstraintAnchor constraintAnchor21 = constraintWidget.f14092G[i12];
                    ConstraintAnchor constraintAnchor22 = constraintWidget13.f14092G[i37];
                    if (solverVariable17 == null || solverVariable18 == null) {
                        i13 = i13;
                    } else {
                        i13 = i13;
                        cVar.b(constraintAnchor21.f14084g, solverVariable17, constraintAnchor21.c(), i10 == 0 ? constraintWidget16.f14106U : constraintWidget16.f14107V, solverVariable18, constraintAnchor22.f14084g, constraintAnchor22.c(), 7);
                    }
                }
                if ((z13 || z12) && constraintWidget != null && constraintWidget != constraintWidget13) {
                    constraintAnchorArr2 = constraintWidget.f14092G;
                    ConstraintAnchor constraintAnchor23 = constraintAnchorArr2[i12];
                    i15 = i12 + 1;
                    constraintAnchor = constraintWidget13.f14092G[i15];
                    constraintAnchor2 = constraintAnchor23.f14081d;
                    if (constraintAnchor2 != null) {
                        solverVariable = constraintAnchor2.f14084g;
                    } else {
                        solverVariable = null;
                    }
                    constraintAnchor3 = constraintAnchor.f14081d;
                    if (constraintAnchor3 != null) {
                        solverVariable2 = constraintAnchor3.f14084g;
                    } else {
                        solverVariable2 = null;
                    }
                    if (constraintWidget11 != constraintWidget13) {
                        ConstraintAnchor constraintAnchor24 = constraintWidget11.f14092G[i15].f14081d;
                        solverVariable3 = constraintAnchor24 != null ? constraintAnchor24.f14084g : null;
                    } else {
                        solverVariable3 = solverVariable2;
                    }
                    if (constraintWidget == constraintWidget13) {
                        constraintAnchor = constraintAnchorArr2[i15];
                    }
                    if (solverVariable == null && solverVariable3 != null) {
                        cVar.b(constraintAnchor23.f14084g, solverVariable, constraintAnchor23.c(), 0.5f, solverVariable3, constraintAnchor.f14084g, constraintWidget13.f14092G[i15].c(), 5);
                    }
                }
                i19 = i13 + 1;
                dVar3 = dVar;
                i11 = i14;
                cVarArr = cVarArr3;
            } else {
                constraintWidget = constraintWidget18;
            }
            if (!z13 || constraintWidget == null) {
                int i38 = 8;
                if (z12 && constraintWidget != null) {
                    int i39 = cVar3.f14210j;
                    boolean z26 = i39 > 0 && cVar3.f14209i == i39;
                    ConstraintWidget constraintWidget21 = constraintWidget;
                    ConstraintWidget constraintWidget22 = constraintWidget21;
                    while (constraintWidget21 != null) {
                        ConstraintWidget constraintWidget23 = constraintWidget21.f14119d0[i10];
                        while (constraintWidget23 != null && constraintWidget23.f14109X == i38) {
                            constraintWidget23 = constraintWidget23.f14119d0[i10];
                        }
                        if (constraintWidget21 == constraintWidget || constraintWidget21 == constraintWidget13 || constraintWidget23 == null) {
                            constraintWidget22 = constraintWidget22;
                            i17 = i38;
                        } else {
                            ConstraintWidget constraintWidget24 = constraintWidget23 == constraintWidget13 ? null : constraintWidget23;
                            ConstraintAnchor[] constraintAnchorArr7 = constraintWidget21.f14092G;
                            ConstraintAnchor constraintAnchor25 = constraintAnchorArr7[i12];
                            SolverVariable solverVariable19 = constraintAnchor25.f14084g;
                            int i40 = i12 + 1;
                            SolverVariable solverVariable20 = constraintWidget22.f14092G[i40].f14084g;
                            int iC2 = constraintAnchor25.c();
                            int iC3 = constraintAnchorArr7[i40].c();
                            if (constraintWidget24 != null) {
                                constraintAnchor4 = constraintWidget24.f14092G[i12];
                                solverVariable5 = constraintAnchor4.f14084g;
                                ConstraintAnchor constraintAnchor26 = constraintAnchor4.f14081d;
                                solverVariable4 = constraintAnchor26 != null ? constraintAnchor26.f14084g : null;
                            } else {
                                ConstraintAnchor constraintAnchor27 = constraintWidget13.f14092G[i12];
                                SolverVariable solverVariable21 = constraintAnchor27 != null ? constraintAnchor27.f14084g : null;
                                solverVariable4 = constraintAnchorArr7[i40].f14084g;
                                constraintAnchor4 = constraintAnchor27;
                                solverVariable5 = solverVariable21;
                            }
                            int iC4 = constraintAnchor4 != null ? constraintAnchor4.c() + iC3 : iC3;
                            int iC5 = constraintWidget22.f14092G[i40].c() + iC2;
                            int i41 = z26 ? 8 : 4;
                            if (solverVariable19 == null || solverVariable20 == null || solverVariable5 == null || solverVariable4 == null) {
                                i17 = 8;
                            } else {
                                i17 = 8;
                                cVar.b(solverVariable19, solverVariable20, iC5, 0.5f, solverVariable5, solverVariable4, iC4, i41);
                            }
                            constraintWidget23 = constraintWidget24;
                        }
                        if (constraintWidget21.f14109X == i17) {
                            constraintWidget21 = constraintWidget22;
                        }
                        i38 = i17;
                        constraintWidget22 = constraintWidget21;
                        constraintWidget21 = constraintWidget23;
                    }
                    ConstraintAnchor constraintAnchor28 = constraintWidget.f14092G[i12];
                    ConstraintAnchor constraintAnchor29 = constraintWidget17.f14092G[i12].f14081d;
                    int i42 = i12 + 1;
                    ConstraintAnchor constraintAnchor30 = constraintWidget13.f14092G[i42];
                    ConstraintAnchor constraintAnchor31 = constraintWidget11.f14092G[i42].f14081d;
                    if (constraintAnchor29 == null) {
                        i16 = 5;
                    } else {
                        if (constraintWidget != constraintWidget13) {
                            cVar.e(constraintAnchor28.f14084g, constraintAnchor29.f14084g, constraintAnchor28.c(), 5);
                        } else if (constraintAnchor31 != null) {
                            i16 = 5;
                            cVar.b(constraintAnchor28.f14084g, constraintAnchor29.f14084g, constraintAnchor28.c(), 0.5f, constraintAnchor30.f14084g, constraintAnchor31.f14084g, constraintAnchor30.c(), 5);
                        }
                        i16 = 5;
                    }
                    if (constraintAnchor31 != 0 && constraintWidget != constraintWidget13) {
                        cVar.e(constraintAnchor30.f14084g, constraintAnchor31.f14084g, -constraintAnchor30.c(), i16);
                    }
                }
            } else {
                int i43 = cVar3.f14210j;
                boolean z27 = i43 > 0 && cVar3.f14209i == i43;
                ConstraintWidget constraintWidget25 = constraintWidget;
                ConstraintWidget constraintWidget26 = constraintWidget25;
                while (constraintWidget25 != null) {
                    ConstraintWidget constraintWidget27 = constraintWidget25.f14119d0[i10];
                    while (constraintWidget27 != null && constraintWidget27.f14109X == 8) {
                        constraintWidget27 = constraintWidget27.f14119d0[i10];
                    }
                    if (constraintWidget27 != null || constraintWidget25 == constraintWidget13) {
                        ConstraintAnchor[] constraintAnchorArr8 = constraintWidget25.f14092G;
                        ConstraintAnchor constraintAnchor32 = constraintAnchorArr8[i12];
                        SolverVariable solverVariable22 = constraintAnchor32.f14084g;
                        ConstraintAnchor constraintAnchor33 = constraintAnchor32.f14081d;
                        SolverVariable solverVariable23 = constraintAnchor33 != null ? constraintAnchor33.f14084g : null;
                        if (constraintWidget26 != constraintWidget25) {
                            solverVariable23 = constraintWidget26.f14092G[i12 + 1].f14084g;
                        } else if (constraintWidget25 == constraintWidget && constraintWidget26 == constraintWidget25) {
                            ConstraintAnchor constraintAnchor34 = constraintWidget17.f14092G[i12].f14081d;
                            solverVariable23 = constraintAnchor34 != null ? constraintAnchor34.f14084g : null;
                        }
                        int iC6 = constraintAnchor32.c();
                        int i44 = i12 + 1;
                        int iC7 = constraintAnchorArr8[i44].c();
                        if (constraintWidget27 != null) {
                            constraintAnchor5 = constraintWidget27.f14092G[i12];
                            solverVariable6 = constraintAnchor5.f14084g;
                            solverVariable7 = constraintAnchorArr8[i44].f14084g;
                        } else {
                            constraintAnchor5 = constraintWidget11.f14092G[i44].f14081d;
                            solverVariable6 = constraintAnchor5 != null ? constraintAnchor5.f14084g : null;
                            solverVariable7 = constraintAnchorArr8[i44].f14084g;
                        }
                        SolverVariable solverVariable24 = solverVariable7;
                        if (constraintAnchor5 != null) {
                            iC7 = constraintAnchor5.c() + iC7;
                        }
                        if (constraintWidget26 != null) {
                            iC6 += constraintWidget26.f14092G[i44].c();
                        }
                        if (solverVariable22 != null && solverVariable23 != null && solverVariable6 != null && solverVariable24 != null) {
                            int iC8 = constraintWidget25 == constraintWidget ? constraintWidget.f14092G[i12].c() : iC6;
                            if (constraintWidget25 == constraintWidget13) {
                                iC7 = constraintWidget13.f14092G[i44].c();
                            }
                            cVar.b(solverVariable22, solverVariable23, iC8, 0.5f, solverVariable6, solverVariable24, iC7, z27 ? 8 : 5);
                        }
                    }
                    if (constraintWidget25.f14109X == 8) {
                        constraintWidget25 = constraintWidget26;
                    }
                    constraintWidget26 = constraintWidget25;
                    constraintWidget25 = constraintWidget27;
                    constraintWidget17 = constraintWidget17;
                }
            }
            if (z13) {
                constraintAnchorArr2 = constraintWidget.f14092G;
                ConstraintAnchor constraintAnchor210 = constraintAnchorArr2[i12];
                i15 = i12 + 1;
                constraintAnchor = constraintWidget13.f14092G[i15];
                constraintAnchor2 = constraintAnchor210.f14081d;
                if (constraintAnchor2 != null) {
                    solverVariable = constraintAnchor2.f14084g;
                } else {
                    solverVariable = null;
                }
                constraintAnchor3 = constraintAnchor.f14081d;
                if (constraintAnchor3 != null) {
                    solverVariable2 = constraintAnchor3.f14084g;
                } else {
                    solverVariable2 = null;
                }
                if (constraintWidget11 != constraintWidget13) {
                    ConstraintAnchor constraintAnchor211 = constraintWidget11.f14092G[i15].f14081d;
                    solverVariable3 = constraintAnchor211 != null ? constraintAnchor211.f14084g : null;
                } else {
                    solverVariable3 = solverVariable2;
                }
                if (constraintWidget == constraintWidget13) {
                    constraintAnchor = constraintAnchorArr2[i15];
                }
                if (solverVariable == null) {
                }
            } else {
                constraintAnchorArr2 = constraintWidget.f14092G;
                ConstraintAnchor constraintAnchor212 = constraintAnchorArr2[i12];
                i15 = i12 + 1;
                constraintAnchor = constraintWidget13.f14092G[i15];
                constraintAnchor2 = constraintAnchor212.f14081d;
                if (constraintAnchor2 != null) {
                    solverVariable = constraintAnchor2.f14084g;
                } else {
                    solverVariable = null;
                }
                constraintAnchor3 = constraintAnchor.f14081d;
                if (constraintAnchor3 != null) {
                    solverVariable2 = constraintAnchor3.f14084g;
                } else {
                    solverVariable2 = null;
                }
                if (constraintWidget11 != constraintWidget13) {
                    ConstraintAnchor constraintAnchor213 = constraintWidget11.f14092G[i15].f14081d;
                    solverVariable3 = constraintAnchor213 != null ? constraintAnchor213.f14084g : null;
                } else {
                    solverVariable3 = solverVariable2;
                }
                if (constraintWidget == constraintWidget13) {
                    constraintAnchor = constraintAnchorArr2[i15];
                }
                if (solverVariable == null) {
                }
            }
            i19 = i13 + 1;
            dVar3 = dVar;
            i11 = i14;
            cVarArr = cVarArr3;
        }
    }
}
