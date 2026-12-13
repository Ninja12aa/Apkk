package androidx.constraintlayout.helper.widget;

import C.c;
import C.d;
import C.e;
import C.f;
import C.g;
import C.h;
import D.b;
import E.r;
import E.s;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class Flow extends s {

    /* renamed from: v, reason: collision with root package name */
    public final g f8767v;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1608a = new int[32];
        this.f1613f = new HashMap();
        this.f1610c = context;
        super.e(attributeSet);
        g gVar = new g();
        gVar.f583f0 = 0;
        gVar.f584g0 = 0;
        gVar.f585h0 = 0;
        gVar.f586i0 = 0;
        gVar.f587j0 = 0;
        gVar.f588k0 = 0;
        gVar.f589l0 = false;
        gVar.f590m0 = 0;
        gVar.f591n0 = 0;
        gVar.f592o0 = new b();
        gVar.f593p0 = null;
        gVar.f594q0 = -1;
        gVar.f595r0 = -1;
        gVar.f596s0 = -1;
        gVar.f597t0 = -1;
        gVar.f598u0 = -1;
        gVar.f599v0 = -1;
        gVar.f600w0 = 0.5f;
        gVar.f601x0 = 0.5f;
        gVar.f602y0 = 0.5f;
        gVar.f603z0 = 0.5f;
        gVar.f568A0 = 0.5f;
        gVar.f569B0 = 0.5f;
        gVar.f570C0 = 0;
        gVar.f571D0 = 0;
        gVar.f572E0 = 2;
        gVar.f573F0 = 2;
        gVar.f574G0 = 0;
        gVar.f575H0 = -1;
        gVar.f576I0 = 0;
        gVar.f577J0 = new ArrayList();
        gVar.f578K0 = null;
        gVar.f579L0 = null;
        gVar.f580M0 = null;
        gVar.f582O0 = 0;
        this.f8767v = gVar;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.f1780b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = obtainStyledAttributes.getIndex(i9);
                if (index == 0) {
                    this.f8767v.f576I0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    g gVar2 = this.f8767v;
                    int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar2.f583f0 = dimensionPixelSize;
                    gVar2.f584g0 = dimensionPixelSize;
                    gVar2.f585h0 = dimensionPixelSize;
                    gVar2.f586i0 = dimensionPixelSize;
                } else if (index == 11) {
                    g gVar3 = this.f8767v;
                    int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar3.f585h0 = dimensionPixelSize2;
                    gVar3.f587j0 = dimensionPixelSize2;
                    gVar3.f588k0 = dimensionPixelSize2;
                } else if (index == 12) {
                    this.f8767v.f586i0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f8767v.f587j0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f8767v.f583f0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f8767v.f588k0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f8767v.f584g0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 37) {
                    this.f8767v.f574G0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 27) {
                    this.f8767v.f594q0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 36) {
                    this.f8767v.f595r0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 21) {
                    this.f8767v.f596s0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 29) {
                    this.f8767v.f598u0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 23) {
                    this.f8767v.f597t0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 31) {
                    this.f8767v.f599v0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 25) {
                    this.f8767v.f600w0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 20) {
                    this.f8767v.f602y0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 28) {
                    this.f8767v.f568A0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 22) {
                    this.f8767v.f603z0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 30) {
                    this.f8767v.f569B0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 34) {
                    this.f8767v.f601x0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 24) {
                    this.f8767v.f572E0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 33) {
                    this.f8767v.f573F0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 26) {
                    this.f8767v.f570C0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 35) {
                    this.f8767v.f571D0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 32) {
                    this.f8767v.f575H0 = obtainStyledAttributes.getInt(index, -1);
                }
            }
        }
        this.f1611d = this.f8767v;
        g();
    }

    @Override // E.c
    public final void f(d dVar, boolean z8) {
        g gVar = this.f8767v;
        int i9 = gVar.f585h0;
        if (i9 > 0 || gVar.f586i0 > 0) {
            if (z8) {
                gVar.f587j0 = gVar.f586i0;
                gVar.f588k0 = i9;
            } else {
                gVar.f587j0 = i9;
                gVar.f588k0 = gVar.f586i0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x055a  */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    @Override // E.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(g gVar, int i9, int i10) {
        int i11;
        int i12;
        d[] dVarArr;
        int i13;
        int i14;
        int i15;
        int[] iArr;
        int i16;
        f fVar;
        ?? r28;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        d dVar;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        boolean z8;
        int i29;
        d dVar2;
        int i30;
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        if (gVar == null) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (gVar.f608e0 > 0) {
            d dVar3 = gVar.f494I;
            E.f fVar2 = dVar3 != null ? ((e) dVar3).f540g0 : null;
            if (fVar2 == null) {
                gVar.f590m0 = 0;
                gVar.f591n0 = 0;
                gVar.f589l0 = false;
                setMeasuredDimension(gVar.f590m0, gVar.f591n0);
            }
            for (int i31 = 0; i31 < gVar.f608e0; i31++) {
                d dVar4 = gVar.d0[i31];
                if (dVar4 != null && !(dVar4 instanceof h)) {
                    int h9 = dVar4.h(0);
                    int h10 = dVar4.h(1);
                    if (h9 != 3 || dVar4.f523j == 1 || h10 != 3 || dVar4.f524k == 1) {
                        if (h9 == 3) {
                            h9 = 2;
                        }
                        if (h10 == 3) {
                            h10 = 2;
                        }
                        b bVar = gVar.f592o0;
                        bVar.f1194a = h9;
                        bVar.f1195b = h10;
                        bVar.f1196c = dVar4.l();
                        bVar.f1197d = dVar4.i();
                        fVar2.d(dVar4, bVar);
                        dVar4.y(bVar.f1198e);
                        dVar4.v(bVar.f1199f);
                        int i32 = bVar.f1200g;
                        dVar4.P = i32;
                        dVar4.f534w = i32 > 0;
                    }
                }
            }
        }
        int i33 = gVar.f587j0;
        int i34 = gVar.f588k0;
        int i35 = gVar.f583f0;
        int i36 = gVar.f584g0;
        int[] iArr2 = new int[2];
        int i37 = (size - i33) - i34;
        int i38 = gVar.f576I0;
        if (i38 == 1) {
            i37 = (size2 - i35) - i36;
        }
        if (i38 == 0) {
            if (gVar.f594q0 == -1) {
                gVar.f594q0 = 0;
            }
            if (gVar.f595r0 == -1) {
                gVar.f595r0 = 0;
            }
        } else {
            if (gVar.f594q0 == -1) {
                gVar.f594q0 = 0;
            }
            if (gVar.f595r0 == -1) {
                gVar.f595r0 = 0;
            }
        }
        d[] dVarArr2 = gVar.d0;
        int i39 = 0;
        int i40 = 0;
        char c3 = 0;
        while (true) {
            i11 = gVar.f608e0;
            if (i39 >= i11) {
                break;
            }
            if (gVar.d0[i39].f506V == 8) {
                i40++;
            }
            i39++;
        }
        if (i40 > 0) {
            d[] dVarArr3 = new d[i11 - i40];
            int i41 = 0;
            i12 = 0;
            while (i41 < gVar.f608e0) {
                d dVar5 = gVar.d0[i41];
                int i42 = i33;
                d[] dVarArr4 = dVarArr3;
                if (dVar5.f506V != 8) {
                    dVarArr4[i12] = dVar5;
                    i12++;
                }
                i41++;
                i33 = i42;
                dVarArr3 = dVarArr4;
            }
            dVarArr = dVarArr3;
        } else {
            i12 = i11;
            dVarArr = dVarArr2;
        }
        int i43 = i33;
        gVar.f581N0 = dVarArr;
        gVar.f582O0 = i12;
        int i44 = gVar.f574G0;
        ArrayList arrayList = gVar.f577J0;
        if (i44 != 0) {
            if (i44 == 1) {
                i17 = i34;
                i18 = i35;
                i19 = i36;
                int i45 = gVar.f576I0;
                if (i12 != 0) {
                    arrayList.clear();
                    d[] dVarArr5 = dVarArr;
                    i13 = i17;
                    i16 = i43;
                    iArr = iArr2;
                    i14 = i18;
                    i15 = i19;
                    f fVar3 = new f(gVar, i45, gVar.f535x, gVar.f536y, gVar.f537z, gVar.f486A, i37);
                    arrayList.add(fVar3);
                    if (i45 == 0) {
                        int i46 = 0;
                        i20 = 0;
                        int i47 = 0;
                        while (i46 < i12) {
                            d dVar6 = dVarArr5[i46];
                            int D8 = gVar.D(dVar6, i37);
                            int i48 = i45;
                            if (dVar6.f516c0[0] == 3) {
                                i20++;
                            }
                            int i49 = i20;
                            boolean z9 = (i47 == i37 || (gVar.f570C0 + i47) + D8 > i37) && fVar3.f553b != null;
                            if (!z9 && i46 > 0 && (i25 = gVar.f575H0) > 0 && i46 % i25 == 0) {
                                z9 = true;
                            }
                            if (z9) {
                                dVar = dVar6;
                                i23 = i49;
                                i24 = i46;
                                i45 = i48;
                                fVar3 = new f(gVar, i45, gVar.f535x, gVar.f536y, gVar.f537z, gVar.f486A, i37);
                                fVar3.f563n = i24;
                                arrayList.add(fVar3);
                            } else {
                                i45 = i48;
                                dVar = dVar6;
                                i23 = i49;
                                i24 = i46;
                                if (i24 > 0) {
                                    i47 = gVar.f570C0 + D8 + i47;
                                    fVar3.a(dVar);
                                    i46 = i24 + 1;
                                    i20 = i23;
                                }
                            }
                            i47 = D8;
                            fVar3.a(dVar);
                            i46 = i24 + 1;
                            i20 = i23;
                        }
                    } else {
                        int i50 = 0;
                        int i51 = 0;
                        int i52 = 0;
                        while (i50 < i12) {
                            d dVar7 = dVarArr5[i50];
                            int C8 = gVar.C(dVar7, i37);
                            if (dVar7.f516c0[1] == 3) {
                                i51++;
                            }
                            int i53 = i51;
                            boolean z10 = (i52 == i37 || (gVar.f571D0 + i52) + C8 > i37) && fVar3.f553b != null;
                            if (!z10 && i50 > 0 && (i21 = gVar.f575H0) > 0 && i50 % i21 == 0) {
                                z10 = true;
                            }
                            if (z10) {
                                fVar3 = new f(gVar, i45, gVar.f535x, gVar.f536y, gVar.f537z, gVar.f486A, i37);
                                fVar3.f563n = i50;
                                arrayList.add(fVar3);
                            } else if (i50 > 0) {
                                i52 = gVar.f571D0 + C8 + i52;
                                fVar3.a(dVar7);
                                i50++;
                                i51 = i53;
                            }
                            i52 = C8;
                            fVar3.a(dVar7);
                            i50++;
                            i51 = i53;
                        }
                        i20 = i51;
                    }
                    int size3 = arrayList.size();
                    int i54 = gVar.f587j0;
                    int i55 = gVar.f583f0;
                    int i56 = gVar.f588k0;
                    int i57 = gVar.f584g0;
                    int[] iArr3 = gVar.f516c0;
                    boolean z11 = iArr3[0] == 2 || iArr3[1] == 2;
                    if (i20 > 0 && z11) {
                        for (int i58 = 0; i58 < size3; i58++) {
                            f fVar4 = (f) arrayList.get(i58);
                            if (i45 == 0) {
                                fVar4.e(i37 - fVar4.d());
                            } else {
                                fVar4.e(i37 - fVar4.c());
                            }
                        }
                    }
                    c cVar = gVar.f486A;
                    c cVar2 = gVar.f537z;
                    c cVar3 = cVar;
                    int i59 = i55;
                    c cVar4 = cVar2;
                    int i60 = i56;
                    int i61 = i57;
                    c cVar5 = gVar.f535x;
                    c cVar6 = gVar.f536y;
                    int i62 = i54;
                    int i63 = 0;
                    int i64 = 0;
                    int i65 = 0;
                    while (i63 < size3) {
                        f fVar5 = (f) arrayList.get(i63);
                        if (i45 == 0) {
                            if (i63 < size3 - 1) {
                                cVar3 = ((f) arrayList.get(i63 + 1)).f553b.f536y;
                                i61 = 0;
                            } else {
                                cVar3 = cVar;
                                i61 = gVar.f584g0;
                            }
                            c cVar7 = fVar5.f553b.f486A;
                            fVar5.f(i45, cVar5, cVar6, cVar4, cVar3, i62, i59, i60, i61, i37);
                            i22 = size3;
                            int max = Math.max(i64, fVar5.d());
                            int c9 = fVar5.c() + i65;
                            if (i63 > 0) {
                                c9 += gVar.f571D0;
                            }
                            i65 = c9;
                            cVar6 = cVar7;
                            i59 = 0;
                            i64 = max;
                        } else {
                            i22 = size3;
                            if (i63 < i22 - 1) {
                                cVar4 = ((f) arrayList.get(i63 + 1)).f553b.f535x;
                                i60 = 0;
                            } else {
                                i60 = gVar.f588k0;
                                cVar4 = cVar2;
                            }
                            c cVar8 = fVar5.f553b.f537z;
                            fVar5.f(i45, cVar5, cVar6, cVar4, cVar3, i62, i59, i60, i61, i37);
                            int d4 = fVar5.d() + i64;
                            int max2 = Math.max(i65, fVar5.c());
                            if (i63 > 0) {
                                d4 += gVar.f570C0;
                            }
                            cVar5 = cVar8;
                            i65 = max2;
                            i64 = d4;
                            i62 = 0;
                        }
                        i63++;
                        size3 = i22;
                    }
                    iArr[0] = i64;
                    iArr[1] = i65;
                }
                iArr = iArr2;
                i13 = i17;
                i16 = i43;
                i14 = i18;
                i15 = i19;
            } else if (i44 != 2) {
                i13 = i34;
                i14 = i35;
                i15 = i36;
                iArr = iArr2;
                i16 = i43;
            } else {
                int i66 = gVar.f576I0;
                if (i66 == 0) {
                    i27 = gVar.f575H0;
                    if (i27 <= 0) {
                        int i67 = 0;
                        int i68 = 0;
                        int i69 = 0;
                        while (i67 < i12) {
                            int i70 = i67;
                            if (i67 > 0) {
                                i68 += gVar.f570C0;
                            }
                            d dVar8 = dVarArr[i70];
                            if (dVar8 != null) {
                                int D9 = gVar.D(dVar8, i37) + i68;
                                if (D9 > i37) {
                                    break;
                                }
                                i69++;
                                i68 = D9;
                            }
                            i67 = i70 + 1;
                        }
                        i27 = i69;
                    }
                    i26 = 0;
                } else {
                    int i71 = gVar.f575H0;
                    if (i71 <= 0) {
                        int i72 = 0;
                        int i73 = 0;
                        i26 = 0;
                        while (i72 < i12) {
                            int i74 = i72;
                            if (i72 > 0) {
                                i73 += gVar.f571D0;
                            }
                            d dVar9 = dVarArr[i74];
                            if (dVar9 != null) {
                                int C9 = gVar.C(dVar9, i37) + i73;
                                if (C9 > i37) {
                                    break;
                                }
                                i26++;
                                i73 = C9;
                            }
                            i72 = i74 + 1;
                        }
                    } else {
                        i26 = i71;
                    }
                    i27 = 0;
                }
                if (gVar.f580M0 == null) {
                    gVar.f580M0 = new int[2];
                }
                if ((i26 == 0 && i66 == 1) || (i27 == 0 && i66 == 0)) {
                    i28 = i26;
                    z8 = true;
                } else {
                    i28 = i26;
                    z8 = false;
                }
                while (!z8) {
                    if (i66 == 0) {
                        i29 = i34;
                        i28 = (int) Math.ceil(i12 / i27);
                        i27 = i27;
                    } else {
                        i29 = i34;
                        i27 = (int) Math.ceil(i12 / i28);
                    }
                    d[] dVarArr6 = gVar.f579L0;
                    int i75 = i35;
                    if (dVarArr6 == null || dVarArr6.length < i27) {
                        gVar.f579L0 = new d[i27];
                    } else {
                        Arrays.fill(dVarArr6, (Object) null);
                    }
                    d[] dVarArr7 = gVar.f578K0;
                    if (dVarArr7 == null || dVarArr7.length < i28) {
                        gVar.f578K0 = new d[i28];
                    } else {
                        Arrays.fill(dVarArr7, (Object) null);
                    }
                    int i76 = 0;
                    while (i76 < i27) {
                        int i77 = 0;
                        while (i77 < i28) {
                            int i78 = (i77 * i27) + i76;
                            int i79 = i76;
                            if (i66 == 1) {
                                i78 = (i79 * i28) + i77;
                            }
                            int i80 = i66;
                            int i81 = i78;
                            if (i81 < dVarArr.length && (dVar2 = dVarArr[i81]) != null) {
                                int D10 = gVar.D(dVar2, i37);
                                i30 = i77;
                                d dVar10 = gVar.f579L0[i79];
                                if (dVar10 == null || dVar10.l() < D10) {
                                    gVar.f579L0[i79] = dVar2;
                                }
                                int C10 = gVar.C(dVar2, i37);
                                d dVar11 = gVar.f578K0[i30];
                                if (dVar11 == null || dVar11.i() < C10) {
                                    gVar.f578K0[i30] = dVar2;
                                }
                            } else {
                                i30 = i77;
                            }
                            i77 = i30 + 1;
                            i76 = i79;
                            i66 = i80;
                        }
                        i76++;
                    }
                    int i82 = i66;
                    int i83 = 0;
                    int i84 = 0;
                    while (i83 < i27) {
                        d dVar12 = gVar.f579L0[i83];
                        int i85 = i83;
                        if (dVar12 != null) {
                            if (i83 > 0) {
                                i84 += gVar.f570C0;
                            }
                            i84 = gVar.D(dVar12, i37) + i84;
                        }
                        i83 = i85 + 1;
                    }
                    int i86 = 0;
                    int i87 = 0;
                    while (i86 < i28) {
                        int i88 = i86;
                        d dVar13 = gVar.f578K0[i88];
                        int i89 = i36;
                        if (dVar13 != null) {
                            if (i88 > 0) {
                                i87 += gVar.f571D0;
                            }
                            i87 = gVar.C(dVar13, i37) + i87;
                        }
                        i86 = i88 + 1;
                        i36 = i89;
                    }
                    int i90 = i36;
                    iArr2[0] = i84;
                    iArr2[1] = i87;
                    if (i82 == 0) {
                        if (i84 > i37 && i27 > 1) {
                            i27--;
                        }
                        z8 = true;
                    } else {
                        if (i87 > i37 && i28 > 1) {
                            i28--;
                        }
                        z8 = true;
                    }
                    i34 = i29;
                    i35 = i75;
                    i36 = i90;
                    i66 = i82;
                }
                int i91 = i27;
                i17 = i34;
                i18 = i35;
                i19 = i36;
                int[] iArr4 = gVar.f580M0;
                iArr4[0] = i91;
                iArr4[1] = i28;
                iArr = iArr2;
                i13 = i17;
                i16 = i43;
                i14 = i18;
                i15 = i19;
            }
            setMeasuredDimension(gVar.f590m0, gVar.f591n0);
        }
        i13 = i34;
        i14 = i35;
        i15 = i36;
        iArr = iArr2;
        d[] dVarArr8 = dVarArr;
        i16 = i43;
        int i92 = gVar.f576I0;
        if (i12 != 0) {
            if (arrayList.size() == 0) {
                fVar = new f(gVar, i92, gVar.f535x, gVar.f536y, gVar.f537z, gVar.f486A, i37);
                arrayList.add(fVar);
            } else {
                fVar = (f) arrayList.get(0);
                fVar.f554c = 0;
                fVar.f553b = null;
                fVar.l = 0;
                fVar.m = 0;
                fVar.f563n = 0;
                fVar.f564o = 0;
                fVar.f565p = 0;
                fVar.f(i92, gVar.f535x, gVar.f536y, gVar.f537z, gVar.f486A, gVar.f587j0, gVar.f583f0, gVar.f588k0, gVar.f584g0, i37);
            }
            for (int i93 = 0; i93 < i12; i93++) {
                fVar.a(dVarArr8[i93]);
            }
            c3 = 0;
            iArr[0] = fVar.d();
            r28 = 1;
            iArr[1] = fVar.c();
            int i94 = iArr[c3] + i16 + i13;
            int i95 = iArr[r28] + i14 + i15;
            if (mode != 1073741824) {
                size = mode == Integer.MIN_VALUE ? Math.min(i94, size) : mode == 0 ? i94 : 0;
            }
            if (mode2 != 1073741824) {
                size2 = mode2 == Integer.MIN_VALUE ? Math.min(i95, size2) : mode2 == 0 ? i95 : 0;
            }
            gVar.f590m0 = size;
            gVar.f591n0 = size2;
            gVar.y(size);
            gVar.v(size2);
            gVar.f589l0 = gVar.f608e0 <= 0 ? r28 : false;
            setMeasuredDimension(gVar.f590m0, gVar.f591n0);
        }
        r28 = 1;
        int i942 = iArr[c3] + i16 + i13;
        int i952 = iArr[r28] + i14 + i15;
        if (mode != 1073741824) {
        }
        if (mode2 != 1073741824) {
        }
        gVar.f590m0 = size;
        gVar.f591n0 = size2;
        gVar.y(size);
        gVar.v(size2);
        gVar.f589l0 = gVar.f608e0 <= 0 ? r28 : false;
        setMeasuredDimension(gVar.f590m0, gVar.f591n0);
    }

    @Override // E.c, android.view.View
    public final void onMeasure(int i9, int i10) {
        h(this.f8767v, i9, i10);
    }

    public void setFirstHorizontalBias(float f9) {
        this.f8767v.f602y0 = f9;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i9) {
        this.f8767v.f596s0 = i9;
        requestLayout();
    }

    public void setFirstVerticalBias(float f9) {
        this.f8767v.f603z0 = f9;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i9) {
        this.f8767v.f597t0 = i9;
        requestLayout();
    }

    public void setHorizontalAlign(int i9) {
        this.f8767v.f572E0 = i9;
        requestLayout();
    }

    public void setHorizontalBias(float f9) {
        this.f8767v.f600w0 = f9;
        requestLayout();
    }

    public void setHorizontalGap(int i9) {
        this.f8767v.f570C0 = i9;
        requestLayout();
    }

    public void setHorizontalStyle(int i9) {
        this.f8767v.f594q0 = i9;
        requestLayout();
    }

    public void setMaxElementsWrap(int i9) {
        this.f8767v.f575H0 = i9;
        requestLayout();
    }

    public void setOrientation(int i9) {
        this.f8767v.f576I0 = i9;
        requestLayout();
    }

    public void setPadding(int i9) {
        g gVar = this.f8767v;
        gVar.f583f0 = i9;
        gVar.f584g0 = i9;
        gVar.f585h0 = i9;
        gVar.f586i0 = i9;
        requestLayout();
    }

    public void setPaddingBottom(int i9) {
        this.f8767v.f584g0 = i9;
        requestLayout();
    }

    public void setPaddingLeft(int i9) {
        this.f8767v.f587j0 = i9;
        requestLayout();
    }

    public void setPaddingRight(int i9) {
        this.f8767v.f588k0 = i9;
        requestLayout();
    }

    public void setPaddingTop(int i9) {
        this.f8767v.f583f0 = i9;
        requestLayout();
    }

    public void setVerticalAlign(int i9) {
        this.f8767v.f573F0 = i9;
        requestLayout();
    }

    public void setVerticalBias(float f9) {
        this.f8767v.f601x0 = f9;
        requestLayout();
    }

    public void setVerticalGap(int i9) {
        this.f8767v.f571D0 = i9;
        requestLayout();
    }

    public void setVerticalStyle(int i9) {
        this.f8767v.f595r0 = i9;
        requestLayout();
    }

    public void setWrapMode(int i9) {
        this.f8767v.f574G0 = i9;
        requestLayout();
    }
}
