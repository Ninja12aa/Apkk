package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class Chain {
    public static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ArrayList<ConstraintWidget> arrayList, int i) {
        int i2;
        ChainHead[] chainHeadArr;
        int i3;
        if (i == 0) {
            i2 = constraintWidgetContainer.mHorizontalChainsSize;
            chainHeadArr = constraintWidgetContainer.mHorizontalChainsArray;
            i3 = 0;
        } else {
            i2 = constraintWidgetContainer.mVerticalChainsSize;
            chainHeadArr = constraintWidgetContainer.mVerticalChainsArray;
            i3 = 2;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            ChainHead chainHead = chainHeadArr[i4];
            chainHead.define();
            if (arrayList == null || arrayList.contains(chainHead.mFirst)) {
                applyChainConstraints(constraintWidgetContainer, linearSystem, i, i3, chainHead);
            }
        }
    }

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
    /* JADX WARN: Type inference failed for: r14v2, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r4v44, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i, int i2, ChainHead chainHead) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        ArrayList arrayList;
        ConstraintWidget constraintWidget;
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        LinearSystem linearSystem2;
        ConstraintAnchor constraintAnchor3;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        ConstraintWidget constraintWidget2;
        int i3;
        ConstraintAnchor constraintAnchor4;
        SolverVariable solverVariable3;
        ConstraintWidget constraintWidget3;
        int i4;
        SolverVariable solverVariable4;
        float f2;
        int size;
        int i5;
        float f3;
        ArrayList arrayList2;
        boolean z4;
        boolean z5;
        int i6;
        int i7 = i;
        ConstraintWidget constraintWidget4 = chainHead.mFirst;
        ConstraintWidget constraintWidget5 = chainHead.mLast;
        ConstraintWidget constraintWidget6 = chainHead.mFirstVisibleWidget;
        ConstraintWidget constraintWidget7 = chainHead.mLastVisibleWidget;
        ConstraintWidget constraintWidget8 = chainHead.mHead;
        float f4 = chainHead.mTotalWeight;
        boolean z6 = constraintWidgetContainer.mListDimensionBehaviors[i7] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (i7 == 0) {
            int i8 = constraintWidget8.mHorizontalChainStyle;
            z = i8 == 0;
            z2 = i8 == 1;
        } else {
            int i9 = constraintWidget8.mVerticalChainStyle;
            z = i9 == 0;
            z2 = i9 == 1;
        }
        ?? r14 = constraintWidget4;
        boolean z7 = false;
        while (true) {
            f = f4;
            if (z7) {
                break;
            }
            ConstraintAnchor constraintAnchor5 = r14.mListAnchors[i2];
            int i10 = z3 ? 1 : 4;
            int margin = constraintAnchor5.getMargin();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = r14.mListDimensionBehaviors[i7];
            boolean z8 = z6;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z9 = dimensionBehaviour == dimensionBehaviour2 && r14.mResolvedMatchConstraintDefault[i7] == 0;
            boolean z10 = z3;
            ConstraintAnchor constraintAnchor6 = constraintAnchor5.mTarget;
            if (constraintAnchor6 != null && r14 != constraintWidget4) {
                margin += constraintAnchor6.getMargin();
            }
            int i11 = margin;
            if (z10 && r14 != constraintWidget4 && r14 != constraintWidget6) {
                i10 = 8;
            }
            boolean z11 = z9;
            ConstraintAnchor constraintAnchor7 = constraintAnchor5.mTarget;
            if (constraintAnchor7 != null) {
                if (r14 == constraintWidget6) {
                    z4 = z7;
                    z5 = z;
                    linearSystem.addGreaterThan(constraintAnchor5.mSolverVariable, constraintAnchor7.mSolverVariable, i11, 6);
                } else {
                    z4 = z7;
                    z5 = z;
                    linearSystem.addGreaterThan(constraintAnchor5.mSolverVariable, constraintAnchor7.mSolverVariable, i11, 8);
                }
                if (z11 && !z10) {
                    i10 = 5;
                }
                linearSystem.addEquality(constraintAnchor5.mSolverVariable, constraintAnchor5.mTarget.mSolverVariable, i11, (r14 == constraintWidget6 && z10 && r14.isInBarrier(i7)) ? 5 : i10);
            } else {
                z4 = z7;
                z5 = z;
            }
            if (z8) {
                if (r14.getVisibility() == 8 || r14.mListDimensionBehaviors[i7] != dimensionBehaviour2) {
                    i6 = 0;
                } else {
                    ConstraintAnchor[] constraintAnchorArr = r14.mListAnchors;
                    i6 = 0;
                    linearSystem.addGreaterThan(constraintAnchorArr[i2 + 1].mSolverVariable, constraintAnchorArr[i2].mSolverVariable, 0, 5);
                }
                linearSystem.addGreaterThan(r14.mListAnchors[i2].mSolverVariable, constraintWidgetContainer.mListAnchors[i2].mSolverVariable, i6, 8);
            }
            ConstraintAnchor constraintAnchor8 = r14.mListAnchors[i2 + 1].mTarget;
            if (constraintAnchor8 != null) {
                ?? r4 = constraintAnchor8.mOwner;
                ConstraintAnchor constraintAnchor9 = r4.mListAnchors[i2].mTarget;
                if (constraintAnchor9 != null && constraintAnchor9.mOwner == r14) {
                    r22 = r4;
                }
            }
            if (r22 != null) {
                r14 = r22;
                z7 = z4;
            } else {
                z7 = true;
            }
            f4 = f;
            z6 = z8;
            z3 = z10;
            z = z5;
            r14 = r14;
        }
        boolean z12 = z6;
        boolean z13 = z3;
        boolean z14 = z;
        if (constraintWidget7 != null) {
            int i12 = i2 + 1;
            if (constraintWidget5.mListAnchors[i12].mTarget != null) {
                ConstraintAnchor constraintAnchor10 = constraintWidget7.mListAnchors[i12];
                if (constraintWidget7.mListDimensionBehaviors[i7] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget7.mResolvedMatchConstraintDefault[i7] == 0 && !z13) {
                    ConstraintAnchor constraintAnchor11 = constraintAnchor10.mTarget;
                    if (constraintAnchor11.mOwner == constraintWidgetContainer) {
                        linearSystem.addEquality(constraintAnchor10.mSolverVariable, constraintAnchor11.mSolverVariable, -constraintAnchor10.getMargin(), 5);
                        linearSystem.addLowerThan(constraintAnchor10.mSolverVariable, constraintWidget5.mListAnchors[i12].mTarget.mSolverVariable, -constraintAnchor10.getMargin(), 6);
                        if (z12) {
                            int i13 = i2 + 1;
                            SolverVariable solverVariable5 = constraintWidgetContainer.mListAnchors[i13].mSolverVariable;
                            ConstraintAnchor constraintAnchor12 = constraintWidget5.mListAnchors[i13];
                            linearSystem.addGreaterThan(solverVariable5, constraintAnchor12.mSolverVariable, constraintAnchor12.getMargin(), 8);
                        }
                        arrayList = chainHead.mWeightedMatchConstraintsWidgets;
                        if (arrayList != null && (size = arrayList.size()) > 1) {
                            float f5 = (chainHead.mHasUndefinedWeights || chainHead.mHasComplexMatchWeights) ? f : chainHead.mWidgetsMatchCount;
                            float f6 = 0.0f;
                            float f7 = 0.0f;
                            ConstraintWidget constraintWidget9 = null;
                            i5 = 0;
                            while (i5 < size) {
                                ConstraintWidget constraintWidget10 = (ConstraintWidget) arrayList.get(i5);
                                float f8 = constraintWidget10.mWeight[i7];
                                if (f8 >= f6) {
                                    f3 = f6;
                                } else if (chainHead.mHasComplexMatchWeights) {
                                    ConstraintAnchor[] constraintAnchorArr2 = constraintWidget10.mListAnchors;
                                    f3 = f6;
                                    linearSystem.addEquality(constraintAnchorArr2[i2 + 1].mSolverVariable, constraintAnchorArr2[i2].mSolverVariable, 0, 4);
                                    arrayList2 = arrayList;
                                    i5++;
                                    f6 = f3;
                                    arrayList = arrayList2;
                                } else {
                                    f3 = f6;
                                    f8 = 1.0f;
                                }
                                float f9 = f8;
                                if (f9 == f3) {
                                    ConstraintAnchor[] constraintAnchorArr3 = constraintWidget10.mListAnchors;
                                    linearSystem.addEquality(constraintAnchorArr3[i2 + 1].mSolverVariable, constraintAnchorArr3[i2].mSolverVariable, 0, 8);
                                    arrayList2 = arrayList;
                                    i5++;
                                    f6 = f3;
                                    arrayList = arrayList2;
                                } else {
                                    if (constraintWidget9 != null) {
                                        ConstraintAnchor[] constraintAnchorArr4 = constraintWidget9.mListAnchors;
                                        SolverVariable solverVariable6 = constraintAnchorArr4[i2].mSolverVariable;
                                        int i14 = i2 + 1;
                                        SolverVariable solverVariable7 = constraintAnchorArr4[i14].mSolverVariable;
                                        ConstraintAnchor[] constraintAnchorArr5 = constraintWidget10.mListAnchors;
                                        arrayList2 = arrayList;
                                        SolverVariable solverVariable8 = constraintAnchorArr5[i2].mSolverVariable;
                                        SolverVariable solverVariable9 = constraintAnchorArr5[i14].mSolverVariable;
                                        ArrayRow createRow = linearSystem.createRow();
                                        createRow.createRowEqualMatchDimensions(f7, f5, f9, solverVariable6, solverVariable7, solverVariable8, solverVariable9);
                                        linearSystem.addConstraint(createRow);
                                    } else {
                                        arrayList2 = arrayList;
                                    }
                                    constraintWidget9 = constraintWidget10;
                                    f7 = f9;
                                    i5++;
                                    f6 = f3;
                                    arrayList = arrayList2;
                                }
                            }
                        }
                        if (constraintWidget6 == null && (constraintWidget6 == constraintWidget7 || z13)) {
                            ConstraintAnchor constraintAnchor13 = constraintWidget4.mListAnchors[i2];
                            int i15 = i2 + 1;
                            ConstraintAnchor constraintAnchor14 = constraintWidget5.mListAnchors[i15];
                            ConstraintAnchor constraintAnchor15 = constraintAnchor13.mTarget;
                            SolverVariable solverVariable10 = constraintAnchor15 != null ? constraintAnchor15.mSolverVariable : null;
                            ConstraintAnchor constraintAnchor16 = constraintAnchor14.mTarget;
                            SolverVariable solverVariable11 = constraintAnchor16 != null ? constraintAnchor16.mSolverVariable : null;
                            ConstraintAnchor constraintAnchor17 = constraintWidget6.mListAnchors[i2];
                            if (constraintWidget7 != null) {
                                constraintAnchor14 = constraintWidget7.mListAnchors[i15];
                            }
                            if (solverVariable10 != null && solverVariable11 != null) {
                                if (i7 == 0) {
                                    f2 = constraintWidget8.mHorizontalBiasPercent;
                                } else {
                                    f2 = constraintWidget8.mVerticalBiasPercent;
                                }
                                linearSystem.addCentering(constraintAnchor17.mSolverVariable, solverVariable10, constraintAnchor17.getMargin(), f2, solverVariable11, constraintAnchor14.mSolverVariable, constraintAnchor14.getMargin(), 7);
                            }
                        } else if (!z14 && constraintWidget6 != null) {
                            int i16 = chainHead.mWidgetsMatchCount;
                            boolean z15 = i16 > 0 && chainHead.mWidgetsCount == i16;
                            ConstraintWidget constraintWidget11 = constraintWidget6;
                            ConstraintWidget constraintWidget12 = constraintWidget11;
                            while (constraintWidget11 != null) {
                                ConstraintWidget constraintWidget13 = constraintWidget11.mNextChainWidget[i7];
                                while (true) {
                                    if (constraintWidget13 == null) {
                                        i3 = 8;
                                        break;
                                    }
                                    i3 = 8;
                                    if (constraintWidget13.getVisibility() != 8) {
                                        break;
                                    } else {
                                        constraintWidget13 = constraintWidget13.mNextChainWidget[i7];
                                    }
                                }
                                if (constraintWidget13 != null || constraintWidget11 == constraintWidget7) {
                                    ConstraintAnchor constraintAnchor18 = constraintWidget11.mListAnchors[i2];
                                    SolverVariable solverVariable12 = constraintAnchor18.mSolverVariable;
                                    ConstraintAnchor constraintAnchor19 = constraintAnchor18.mTarget;
                                    SolverVariable solverVariable13 = constraintAnchor19 != null ? constraintAnchor19.mSolverVariable : null;
                                    if (constraintWidget12 != constraintWidget11) {
                                        solverVariable13 = constraintWidget12.mListAnchors[i2 + 1].mSolverVariable;
                                    } else if (constraintWidget11 == constraintWidget6) {
                                        ConstraintAnchor constraintAnchor20 = constraintWidget4.mListAnchors[i2].mTarget;
                                        solverVariable13 = constraintAnchor20 != null ? constraintAnchor20.mSolverVariable : null;
                                    }
                                    int margin2 = constraintAnchor18.getMargin();
                                    int i17 = i2 + 1;
                                    int margin3 = constraintWidget11.mListAnchors[i17].getMargin();
                                    if (constraintWidget13 != null) {
                                        constraintAnchor4 = constraintWidget13.mListAnchors[i2];
                                        solverVariable3 = constraintAnchor4.mSolverVariable;
                                    } else {
                                        constraintAnchor4 = constraintWidget5.mListAnchors[i17].mTarget;
                                        solverVariable3 = constraintAnchor4 != null ? constraintAnchor4.mSolverVariable : null;
                                    }
                                    SolverVariable solverVariable14 = constraintWidget11.mListAnchors[i17].mSolverVariable;
                                    if (constraintAnchor4 != null) {
                                        margin3 += constraintAnchor4.getMargin();
                                    }
                                    int margin4 = margin2 + constraintWidget12.mListAnchors[i17].getMargin();
                                    if (solverVariable12 == null || solverVariable13 == null || solverVariable3 == null || solverVariable14 == null) {
                                        constraintWidget3 = constraintWidget13;
                                        i4 = 8;
                                    } else {
                                        if (constraintWidget11 == constraintWidget6) {
                                            margin4 = constraintWidget6.mListAnchors[i2].getMargin();
                                        }
                                        if (constraintWidget11 == constraintWidget7) {
                                            margin3 = constraintWidget7.mListAnchors[i17].getMargin();
                                        }
                                        constraintWidget3 = constraintWidget13;
                                        i4 = 8;
                                        linearSystem.addCentering(solverVariable12, solverVariable13, margin4, 0.5f, solverVariable3, solverVariable14, margin3, z15 ? 8 : 5);
                                        if (constraintWidget11.getVisibility() == i4) {
                                            constraintWidget12 = constraintWidget11;
                                        }
                                        i7 = i;
                                        constraintWidget11 = constraintWidget3;
                                    }
                                } else {
                                    constraintWidget3 = constraintWidget13;
                                    i4 = i3;
                                }
                                if (constraintWidget11.getVisibility() == i4) {
                                }
                                i7 = i;
                                constraintWidget11 = constraintWidget3;
                            }
                        } else if (z2 && constraintWidget6 != null) {
                            int i18 = chainHead.mWidgetsMatchCount;
                            boolean z16 = i18 <= 0 && chainHead.mWidgetsCount == i18;
                            constraintWidget = constraintWidget6;
                            ConstraintWidget constraintWidget14 = constraintWidget;
                            while (constraintWidget != null) {
                                ConstraintWidget constraintWidget15 = constraintWidget.mNextChainWidget[i];
                                while (constraintWidget15 != null && constraintWidget15.getVisibility() == 8) {
                                    constraintWidget15 = constraintWidget15.mNextChainWidget[i];
                                }
                                if (constraintWidget != constraintWidget6 && constraintWidget != constraintWidget7 && constraintWidget15 != null) {
                                    if (constraintWidget15 == constraintWidget7) {
                                        constraintWidget15 = null;
                                    }
                                    ConstraintAnchor constraintAnchor21 = constraintWidget.mListAnchors[i2];
                                    SolverVariable solverVariable15 = constraintAnchor21.mSolverVariable;
                                    ConstraintAnchor constraintAnchor22 = constraintAnchor21.mTarget;
                                    if (constraintAnchor22 != null) {
                                        SolverVariable solverVariable16 = constraintAnchor22.mSolverVariable;
                                    }
                                    int i19 = i2 + 1;
                                    SolverVariable solverVariable17 = constraintWidget14.mListAnchors[i19].mSolverVariable;
                                    int margin5 = constraintAnchor21.getMargin();
                                    int margin6 = constraintWidget.mListAnchors[i19].getMargin();
                                    if (constraintWidget15 != null) {
                                        constraintAnchor3 = constraintWidget15.mListAnchors[i2];
                                        solverVariable = constraintAnchor3.mSolverVariable;
                                        ConstraintAnchor constraintAnchor23 = constraintAnchor3.mTarget;
                                        solverVariable2 = constraintAnchor23 != null ? constraintAnchor23.mSolverVariable : null;
                                    } else {
                                        constraintAnchor3 = constraintWidget7.mListAnchors[i2];
                                        solverVariable = constraintAnchor3 != null ? constraintAnchor3.mSolverVariable : null;
                                        solverVariable2 = constraintWidget.mListAnchors[i19].mSolverVariable;
                                    }
                                    if (constraintAnchor3 != null) {
                                        margin6 += constraintAnchor3.getMargin();
                                    }
                                    int margin7 = margin5 + constraintWidget14.mListAnchors[i19].getMargin();
                                    int i20 = z16 ? 8 : 4;
                                    if (solverVariable15 == null || solverVariable17 == null || solverVariable == null || solverVariable2 == null) {
                                        constraintWidget2 = constraintWidget15;
                                    } else {
                                        constraintWidget2 = constraintWidget15;
                                        linearSystem.addCentering(solverVariable15, solverVariable17, margin7, 0.5f, solverVariable, solverVariable2, margin6, i20);
                                    }
                                    constraintWidget15 = constraintWidget2;
                                }
                                if (constraintWidget.getVisibility() != 8) {
                                    constraintWidget14 = constraintWidget;
                                }
                                constraintWidget = constraintWidget15;
                            }
                            ConstraintAnchor constraintAnchor24 = constraintWidget6.mListAnchors[i2];
                            constraintAnchor = constraintWidget4.mListAnchors[i2].mTarget;
                            int i21 = i2 + 1;
                            ConstraintAnchor constraintAnchor25 = constraintWidget7.mListAnchors[i21];
                            constraintAnchor2 = constraintWidget5.mListAnchors[i21].mTarget;
                            if (constraintAnchor != null) {
                                if (constraintWidget6 != constraintWidget7) {
                                    linearSystem.addEquality(constraintAnchor24.mSolverVariable, constraintAnchor.mSolverVariable, constraintAnchor24.getMargin(), 5);
                                } else if (constraintAnchor2 != null) {
                                    linearSystem2 = linearSystem;
                                    linearSystem2.addCentering(constraintAnchor24.mSolverVariable, constraintAnchor.mSolverVariable, constraintAnchor24.getMargin(), 0.5f, constraintAnchor25.mSolverVariable, constraintAnchor2.mSolverVariable, constraintAnchor25.getMargin(), 5);
                                    if (constraintAnchor2 != null && constraintWidget6 != constraintWidget7) {
                                        linearSystem2.addEquality(constraintAnchor25.mSolverVariable, constraintAnchor2.mSolverVariable, -constraintAnchor25.getMargin(), 5);
                                    }
                                    if ((z14 && !z2) || constraintWidget6 == null || constraintWidget6 == constraintWidget7) {
                                        return;
                                    }
                                    ConstraintAnchor[] constraintAnchorArr6 = constraintWidget6.mListAnchors;
                                    ConstraintAnchor constraintAnchor26 = constraintAnchorArr6[i2];
                                    if (constraintWidget7 == null) {
                                        constraintWidget7 = constraintWidget6;
                                    }
                                    int i22 = i2 + 1;
                                    ConstraintAnchor constraintAnchor27 = constraintWidget7.mListAnchors[i22];
                                    ConstraintAnchor constraintAnchor28 = constraintAnchor26.mTarget;
                                    solverVariable4 = constraintAnchor28 == null ? constraintAnchor28.mSolverVariable : null;
                                    ConstraintAnchor constraintAnchor29 = constraintAnchor27.mTarget;
                                    SolverVariable solverVariable18 = constraintAnchor29 == null ? constraintAnchor29.mSolverVariable : null;
                                    if (constraintWidget5 != constraintWidget7) {
                                        ConstraintAnchor constraintAnchor30 = constraintWidget5.mListAnchors[i22].mTarget;
                                        solverVariable18 = constraintAnchor30 != null ? constraintAnchor30.mSolverVariable : null;
                                    }
                                    if (constraintWidget6 == constraintWidget7) {
                                        constraintAnchor27 = constraintAnchorArr6[i22];
                                    }
                                    if (solverVariable4 != null || solverVariable18 == null) {
                                        return;
                                    }
                                    linearSystem2.addCentering(constraintAnchor26.mSolverVariable, solverVariable4, constraintAnchor26.getMargin(), 0.5f, solverVariable18, constraintAnchor27.mSolverVariable, constraintWidget7.mListAnchors[i22].getMargin(), 5);
                                    return;
                                }
                            }
                            linearSystem2 = linearSystem;
                            if (constraintAnchor2 != null) {
                                linearSystem2.addEquality(constraintAnchor25.mSolverVariable, constraintAnchor2.mSolverVariable, -constraintAnchor25.getMargin(), 5);
                            }
                            if (z14) {
                            }
                            ConstraintAnchor[] constraintAnchorArr62 = constraintWidget6.mListAnchors;
                            ConstraintAnchor constraintAnchor262 = constraintAnchorArr62[i2];
                            if (constraintWidget7 == null) {
                            }
                            int i222 = i2 + 1;
                            ConstraintAnchor constraintAnchor272 = constraintWidget7.mListAnchors[i222];
                            ConstraintAnchor constraintAnchor282 = constraintAnchor262.mTarget;
                            if (constraintAnchor282 == null) {
                            }
                            ConstraintAnchor constraintAnchor292 = constraintAnchor272.mTarget;
                            if (constraintAnchor292 == null) {
                            }
                            if (constraintWidget5 != constraintWidget7) {
                            }
                            if (constraintWidget6 == constraintWidget7) {
                            }
                            if (solverVariable4 != null) {
                                return;
                            } else {
                                return;
                            }
                        }
                        linearSystem2 = linearSystem;
                        if (z14) {
                        }
                        ConstraintAnchor[] constraintAnchorArr622 = constraintWidget6.mListAnchors;
                        ConstraintAnchor constraintAnchor2622 = constraintAnchorArr622[i2];
                        if (constraintWidget7 == null) {
                        }
                        int i2222 = i2 + 1;
                        ConstraintAnchor constraintAnchor2722 = constraintWidget7.mListAnchors[i2222];
                        ConstraintAnchor constraintAnchor2822 = constraintAnchor2622.mTarget;
                        if (constraintAnchor2822 == null) {
                        }
                        ConstraintAnchor constraintAnchor2922 = constraintAnchor2722.mTarget;
                        if (constraintAnchor2922 == null) {
                        }
                        if (constraintWidget5 != constraintWidget7) {
                        }
                        if (constraintWidget6 == constraintWidget7) {
                        }
                        if (solverVariable4 != null) {
                        }
                    }
                }
                if (z13) {
                    ConstraintAnchor constraintAnchor31 = constraintAnchor10.mTarget;
                    if (constraintAnchor31.mOwner == constraintWidgetContainer) {
                        linearSystem.addEquality(constraintAnchor10.mSolverVariable, constraintAnchor31.mSolverVariable, -constraintAnchor10.getMargin(), 4);
                    }
                }
                linearSystem.addLowerThan(constraintAnchor10.mSolverVariable, constraintWidget5.mListAnchors[i12].mTarget.mSolverVariable, -constraintAnchor10.getMargin(), 6);
                if (z12) {
                }
                arrayList = chainHead.mWeightedMatchConstraintsWidgets;
                if (arrayList != null) {
                    if (chainHead.mHasUndefinedWeights) {
                    }
                    float f62 = 0.0f;
                    float f72 = 0.0f;
                    ConstraintWidget constraintWidget92 = null;
                    i5 = 0;
                    while (i5 < size) {
                    }
                }
                if (constraintWidget6 == null) {
                }
                if (!z14) {
                }
                if (z2) {
                    int i182 = chainHead.mWidgetsMatchCount;
                    if (i182 <= 0) {
                    }
                    constraintWidget = constraintWidget6;
                    ConstraintWidget constraintWidget142 = constraintWidget;
                    while (constraintWidget != null) {
                    }
                    ConstraintAnchor constraintAnchor242 = constraintWidget6.mListAnchors[i2];
                    constraintAnchor = constraintWidget4.mListAnchors[i2].mTarget;
                    int i212 = i2 + 1;
                    ConstraintAnchor constraintAnchor252 = constraintWidget7.mListAnchors[i212];
                    constraintAnchor2 = constraintWidget5.mListAnchors[i212].mTarget;
                    if (constraintAnchor != null) {
                    }
                    linearSystem2 = linearSystem;
                    if (constraintAnchor2 != null) {
                    }
                    if (z14) {
                    }
                    ConstraintAnchor[] constraintAnchorArr6222 = constraintWidget6.mListAnchors;
                    ConstraintAnchor constraintAnchor26222 = constraintAnchorArr6222[i2];
                    if (constraintWidget7 == null) {
                    }
                    int i22222 = i2 + 1;
                    ConstraintAnchor constraintAnchor27222 = constraintWidget7.mListAnchors[i22222];
                    ConstraintAnchor constraintAnchor28222 = constraintAnchor26222.mTarget;
                    if (constraintAnchor28222 == null) {
                    }
                    ConstraintAnchor constraintAnchor29222 = constraintAnchor27222.mTarget;
                    if (constraintAnchor29222 == null) {
                    }
                    if (constraintWidget5 != constraintWidget7) {
                    }
                    if (constraintWidget6 == constraintWidget7) {
                    }
                    if (solverVariable4 != null) {
                    }
                }
                linearSystem2 = linearSystem;
                if (z14) {
                }
                ConstraintAnchor[] constraintAnchorArr62222 = constraintWidget6.mListAnchors;
                ConstraintAnchor constraintAnchor262222 = constraintAnchorArr62222[i2];
                if (constraintWidget7 == null) {
                }
                int i222222 = i2 + 1;
                ConstraintAnchor constraintAnchor272222 = constraintWidget7.mListAnchors[i222222];
                ConstraintAnchor constraintAnchor282222 = constraintAnchor262222.mTarget;
                if (constraintAnchor282222 == null) {
                }
                ConstraintAnchor constraintAnchor292222 = constraintAnchor272222.mTarget;
                if (constraintAnchor292222 == null) {
                }
                if (constraintWidget5 != constraintWidget7) {
                }
                if (constraintWidget6 == constraintWidget7) {
                }
                if (solverVariable4 != null) {
                }
            }
        }
        if (z12) {
        }
        arrayList = chainHead.mWeightedMatchConstraintsWidgets;
        if (arrayList != null) {
        }
        if (constraintWidget6 == null) {
        }
        if (!z14) {
        }
        if (z2) {
        }
        linearSystem2 = linearSystem;
        if (z14) {
        }
        ConstraintAnchor[] constraintAnchorArr622222 = constraintWidget6.mListAnchors;
        ConstraintAnchor constraintAnchor2622222 = constraintAnchorArr622222[i2];
        if (constraintWidget7 == null) {
        }
        int i2222222 = i2 + 1;
        ConstraintAnchor constraintAnchor2722222 = constraintWidget7.mListAnchors[i2222222];
        ConstraintAnchor constraintAnchor2822222 = constraintAnchor2622222.mTarget;
        if (constraintAnchor2822222 == null) {
        }
        ConstraintAnchor constraintAnchor2922222 = constraintAnchor2722222.mTarget;
        if (constraintAnchor2922222 == null) {
        }
        if (constraintWidget5 != constraintWidget7) {
        }
        if (constraintWidget6 == constraintWidget7) {
        }
        if (solverVariable4 != null) {
        }
    }
}
