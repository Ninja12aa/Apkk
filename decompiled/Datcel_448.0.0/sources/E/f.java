package E;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public int f1674a;

    /* renamed from: b, reason: collision with root package name */
    public int f1675b;

    /* renamed from: c, reason: collision with root package name */
    public int f1676c;

    /* renamed from: d, reason: collision with root package name */
    public int f1677d;

    /* renamed from: e, reason: collision with root package name */
    public int f1678e;

    /* renamed from: f, reason: collision with root package name */
    public int f1679f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f1680g;

    public f(Z5.b bVar, int i9, int i10, int i11) {
        this.f1680g = bVar;
        int i12 = bVar.f8178b;
        this.f1674a = i12;
        int i13 = bVar.f8177a;
        this.f1675b = i13;
        int i14 = i9 / 2;
        int i15 = i10 - i14;
        this.f1676c = i15;
        int i16 = i10 + i14;
        this.f1677d = i16;
        int i17 = i11 - i14;
        this.f1679f = i17;
        int i18 = i11 + i14;
        this.f1678e = i18;
        if (i17 < 0 || i15 < 0 || i18 >= i12 || i16 >= i13) {
            throw V5.i.f7080c;
        }
    }

    public boolean a(int i9, int i10, int i11, boolean z8) {
        Z5.b bVar = (Z5.b) this.f1680g;
        if (z8) {
            while (i9 <= i10) {
                if (bVar.b(i9, i11)) {
                    return true;
                }
                i9++;
            }
            return false;
        }
        while (i9 <= i10) {
            if (bVar.b(i11, i9)) {
                return true;
            }
            i9++;
        }
        return false;
    }

    public V5.o[] b() {
        int i9;
        int i10;
        int i11 = this.f1676c;
        int i12 = this.f1677d;
        int i13 = this.f1679f;
        int i14 = this.f1678e;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = true;
        while (true) {
            i9 = this.f1675b;
            if (!z14) {
                break;
            }
            boolean z15 = false;
            boolean z16 = true;
            while (true) {
                if ((z16 || !z9) && i12 < i9) {
                    z16 = a(i13, i14, i12, false);
                    if (z16) {
                        i12++;
                        z9 = true;
                        z15 = true;
                    } else if (!z9) {
                        i12++;
                    }
                }
            }
            if (i12 >= i9) {
                break;
            }
            boolean z17 = true;
            while (true) {
                i10 = this.f1674a;
                if ((z17 || !z10) && i14 < i10) {
                    z17 = a(i11, i12, i14, true);
                    if (z17) {
                        i14++;
                        z10 = true;
                        z15 = true;
                    } else if (!z10) {
                        i14++;
                    }
                }
            }
            if (i14 >= i10) {
                break;
            }
            boolean z18 = true;
            while (true) {
                if ((z18 || !z11) && i11 >= 0) {
                    z18 = a(i13, i14, i11, false);
                    if (z18) {
                        i11--;
                        z11 = true;
                        z15 = true;
                    } else if (!z11) {
                        i11--;
                    }
                }
            }
            if (i11 < 0) {
                break;
            }
            z14 = z15;
            boolean z19 = true;
            while (true) {
                if ((z19 || !z13) && i13 >= 0) {
                    z19 = a(i11, i12, i13, true);
                    if (z19) {
                        i13--;
                        z14 = true;
                        z13 = true;
                    } else if (!z13) {
                        i13--;
                    }
                }
            }
            if (i13 < 0) {
                break;
            }
            if (z14) {
                z12 = true;
            }
        }
        z8 = true;
        if (z8 || !z12) {
            throw V5.i.f7080c;
        }
        int i15 = i12 - i11;
        V5.o oVar = null;
        V5.o oVar2 = null;
        for (int i16 = 1; oVar2 == null && i16 < i15; i16++) {
            oVar2 = c(i11, i14 - i16, i11 + i16, i14);
        }
        if (oVar2 == null) {
            throw V5.i.f7080c;
        }
        V5.o oVar3 = null;
        for (int i17 = 1; oVar3 == null && i17 < i15; i17++) {
            oVar3 = c(i11, i13 + i17, i11 + i17, i13);
        }
        if (oVar3 == null) {
            throw V5.i.f7080c;
        }
        V5.o oVar4 = null;
        for (int i18 = 1; oVar4 == null && i18 < i15; i18++) {
            oVar4 = c(i12, i13 + i18, i12 - i18, i13);
        }
        if (oVar4 == null) {
            throw V5.i.f7080c;
        }
        for (int i19 = 1; oVar == null && i19 < i15; i19++) {
            oVar = c(i12, i14 - i19, i12 - i19, i14);
        }
        if (oVar == null) {
            throw V5.i.f7080c;
        }
        float f9 = i9 / 2.0f;
        float f10 = oVar.f7104a;
        float f11 = oVar2.f7104a;
        float f12 = oVar4.f7104a;
        float f13 = oVar3.f7104a;
        float f14 = oVar.f7105b;
        float f15 = oVar2.f7105b;
        float f16 = oVar4.f7105b;
        float f17 = oVar3.f7105b;
        return f10 < f9 ? new V5.o[]{new V5.o(f13 - 1.0f, f17 + 1.0f), new V5.o(f11 + 1.0f, f15 + 1.0f), new V5.o(f12 - 1.0f, f16 - 1.0f), new V5.o(f10 + 1.0f, f14 - 1.0f)} : new V5.o[]{new V5.o(f13 + 1.0f, f17 + 1.0f), new V5.o(f11 + 1.0f, f15 - 1.0f), new V5.o(f12 - 1.0f, f16 + 1.0f), new V5.o(f10 - 1.0f, f14 - 1.0f)};
    }

    public V5.o c(float f9, float f10, float f11, float f12) {
        float f13 = f9 - f11;
        float f14 = f10 - f12;
        int H8 = E2.e.H((float) Math.sqrt((f14 * f14) + (f13 * f13)));
        float f15 = H8;
        float f16 = (f11 - f9) / f15;
        float f17 = (f12 - f10) / f15;
        for (int i9 = 0; i9 < H8; i9++) {
            float f18 = i9;
            int H9 = E2.e.H((f18 * f16) + f9);
            int H10 = E2.e.H((f18 * f17) + f10);
            if (((Z5.b) this.f1680g).b(H9, H10)) {
                return new V5.o(H9, H10);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x022e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0224 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x016e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0219 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(C.d dVar, D.b bVar) {
        int i9;
        int i10;
        boolean z8;
        int d4;
        int i11;
        int i12;
        boolean z9;
        boolean z10;
        boolean z11;
        e eVar;
        int measuredWidth;
        int measuredHeight;
        int baseline;
        int max;
        int i13;
        int max2;
        int i14;
        boolean z12;
        int childMeasureSpec;
        if (dVar == null) {
            return;
        }
        if (dVar.f506V == 8) {
            bVar.f1198e = 0;
            bVar.f1199f = 0;
            bVar.f1200g = 0;
            return;
        }
        int i15 = bVar.f1194a;
        int i16 = bVar.f1195b;
        int i17 = bVar.f1196c;
        int i18 = bVar.f1197d;
        int i19 = this.f1674a + this.f1675b;
        int i20 = this.f1676c;
        View view = dVar.f505U;
        int d7 = B.j.d(i15);
        C.c cVar = dVar.f537z;
        C.c cVar2 = dVar.f535x;
        int[] iArr = dVar.f520g;
        if (d7 != 0) {
            if (d7 == 1) {
                i9 = 2;
                childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1678e, i20, -2);
                iArr[2] = -2;
            } else if (d7 == 2) {
                i9 = 2;
                childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1678e, i20, -2);
                boolean z13 = dVar.f523j == 1;
                iArr[2] = 0;
                if (bVar.f1203j) {
                    boolean z14 = (!z13 || iArr[3] == 0 || iArr[0] == dVar.l()) ? false : true;
                    if (!z13 || z14) {
                        i10 = View.MeasureSpec.makeMeasureSpec(dVar.l(), 1073741824);
                    }
                }
            } else {
                if (d7 != 3) {
                    i9 = 2;
                    z8 = false;
                    i10 = 0;
                    d4 = B.j.d(i16);
                    if (d4 == 0) {
                        i11 = 3;
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
                        iArr[3] = i18;
                        i12 = makeMeasureSpec;
                        z9 = false;
                    } else if (d4 == 1) {
                        i12 = ViewGroup.getChildMeasureSpec(this.f1679f, i19, -2);
                        i11 = 3;
                        iArr[3] = -2;
                        z9 = true;
                    } else if (d4 == i9) {
                        i12 = ViewGroup.getChildMeasureSpec(this.f1679f, i19, -2);
                        boolean z15 = dVar.f524k == 1;
                        iArr[3] = 0;
                        if (bVar.f1203j) {
                            boolean z16 = (!z15 || iArr[2] == 0 || iArr[1] == dVar.i()) ? false : true;
                            if (!z15 || z16) {
                                i12 = View.MeasureSpec.makeMeasureSpec(dVar.i(), 1073741824);
                                z9 = false;
                                i11 = 3;
                            }
                        }
                        z9 = true;
                        i11 = 3;
                    } else if (d4 != 3) {
                        i11 = 3;
                        i12 = 0;
                        z9 = false;
                    } else {
                        int i21 = this.f1679f;
                        int i22 = cVar2 != null ? dVar.f536y.f483e : 0;
                        if (cVar != null) {
                            i22 += dVar.f486A.f483e;
                        }
                        i12 = ViewGroup.getChildMeasureSpec(i21, i19 + i22, -1);
                        iArr[3] = -1;
                        z9 = false;
                        i11 = 3;
                    }
                    boolean z17 = i15 == i11;
                    boolean z18 = i16 == i11;
                    boolean z19 = i16 != 4 || i16 == 1;
                    boolean z20 = i15 != 4 || i15 == 1;
                    z10 = !z17 && dVar.f497L > 0.0f;
                    z11 = !z18 && dVar.f497L > 0.0f;
                    eVar = (e) view.getLayoutParams();
                    if (bVar.f1203j && z17 && dVar.f523j == 0 && z18 && dVar.f524k == 0) {
                        max = 0;
                        max2 = 0;
                        baseline = 0;
                    } else {
                        if ((view instanceof s) || !(dVar instanceof C.g)) {
                            view.measure(i10, i12);
                        } else {
                            ((s) view).h((C.g) dVar, i10, i12);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (z8) {
                            iArr[0] = measuredWidth;
                            iArr[2] = measuredHeight;
                        } else {
                            iArr[0] = 0;
                            iArr[2] = 0;
                        }
                        if (z9) {
                            iArr[1] = measuredHeight;
                            iArr[3] = measuredWidth;
                        } else {
                            iArr[1] = 0;
                            iArr[3] = 0;
                        }
                        int i23 = dVar.m;
                        max = i23 > 0 ? Math.max(i23, measuredWidth) : measuredWidth;
                        i13 = dVar.f525n;
                        if (i13 > 0) {
                            max = Math.min(i13, max);
                        }
                        int i24 = dVar.f527p;
                        max2 = i24 > 0 ? Math.max(i24, measuredHeight) : measuredHeight;
                        i14 = dVar.f528q;
                        if (i14 > 0) {
                            max2 = Math.min(i14, max2);
                        }
                        if (!z10 && z19) {
                            max = (int) ((max2 * dVar.f497L) + 0.5f);
                        } else if (z11 && z20) {
                            max2 = (int) ((max / dVar.f497L) + 0.5f);
                        }
                        if (measuredWidth == max || measuredHeight != max2) {
                            if (measuredWidth != max) {
                                i10 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
                            }
                            if (measuredHeight != max2) {
                                i12 = View.MeasureSpec.makeMeasureSpec(max2, 1073741824);
                            }
                            view.measure(i10, i12);
                            max = view.getMeasuredWidth();
                            max2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                    }
                    z12 = baseline != -1;
                    bVar.f1202i = max == bVar.f1196c || max2 != bVar.f1197d;
                    if (eVar.f1637X) {
                        z12 = true;
                    }
                    if (z12 && baseline != -1 && dVar.P != baseline) {
                        bVar.f1202i = true;
                    }
                    bVar.f1198e = max;
                    bVar.f1199f = max2;
                    bVar.f1201h = z12;
                    bVar.f1200g = baseline;
                }
                int i25 = this.f1678e;
                int i26 = cVar2 != null ? cVar2.f483e : 0;
                if (cVar != null) {
                    i9 = 2;
                    i26 += cVar.f483e;
                } else {
                    i9 = 2;
                }
                i10 = ViewGroup.getChildMeasureSpec(i25, i20 + i26, -1);
                iArr[i9] = -1;
            }
            i10 = childMeasureSpec;
            z8 = true;
            d4 = B.j.d(i16);
            if (d4 == 0) {
            }
            if (i15 == i11) {
            }
            if (i16 == i11) {
            }
            if (i16 != 4) {
            }
            if (i15 != 4) {
            }
            if (z17) {
            }
            if (z18) {
            }
            eVar = (e) view.getLayoutParams();
            if (bVar.f1203j) {
            }
            if (view instanceof s) {
            }
            view.measure(i10, i12);
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            baseline = view.getBaseline();
            if (z8) {
            }
            if (z9) {
            }
            int i232 = dVar.m;
            if (i232 > 0) {
            }
            i13 = dVar.f525n;
            if (i13 > 0) {
            }
            int i242 = dVar.f527p;
            if (i242 > 0) {
            }
            i14 = dVar.f528q;
            if (i14 > 0) {
            }
            if (!z10) {
            }
            if (z11) {
                max2 = (int) ((max / dVar.f497L) + 0.5f);
            }
            if (measuredWidth == max) {
            }
            if (measuredWidth != max) {
            }
            if (measuredHeight != max2) {
            }
            view.measure(i10, i12);
            max = view.getMeasuredWidth();
            max2 = view.getMeasuredHeight();
            baseline = view.getBaseline();
            if (baseline != -1) {
            }
            bVar.f1202i = max == bVar.f1196c || max2 != bVar.f1197d;
            if (eVar.f1637X) {
            }
            if (z12) {
                bVar.f1202i = true;
            }
            bVar.f1198e = max;
            bVar.f1199f = max2;
            bVar.f1201h = z12;
            bVar.f1200g = baseline;
        }
        i9 = 2;
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i17, 1073741824);
        iArr[2] = i17;
        i10 = makeMeasureSpec2;
        z8 = false;
        d4 = B.j.d(i16);
        if (d4 == 0) {
        }
        if (i15 == i11) {
        }
        if (i16 == i11) {
        }
        if (i16 != 4) {
        }
        if (i15 != 4) {
        }
        if (z17) {
        }
        if (z18) {
        }
        eVar = (e) view.getLayoutParams();
        if (bVar.f1203j) {
        }
        if (view instanceof s) {
        }
        view.measure(i10, i12);
        measuredWidth = view.getMeasuredWidth();
        measuredHeight = view.getMeasuredHeight();
        baseline = view.getBaseline();
        if (z8) {
        }
        if (z9) {
        }
        int i2322 = dVar.m;
        if (i2322 > 0) {
        }
        i13 = dVar.f525n;
        if (i13 > 0) {
        }
        int i2422 = dVar.f527p;
        if (i2422 > 0) {
        }
        i14 = dVar.f528q;
        if (i14 > 0) {
        }
        if (!z10) {
        }
        if (z11) {
        }
        if (measuredWidth == max) {
        }
        if (measuredWidth != max) {
        }
        if (measuredHeight != max2) {
        }
        view.measure(i10, i12);
        max = view.getMeasuredWidth();
        max2 = view.getMeasuredHeight();
        baseline = view.getBaseline();
        if (baseline != -1) {
        }
        bVar.f1202i = max == bVar.f1196c || max2 != bVar.f1197d;
        if (eVar.f1637X) {
        }
        if (z12) {
        }
        bVar.f1198e = max;
        bVar.f1199f = max2;
        bVar.f1201h = z12;
        bVar.f1200g = baseline;
    }

    public f(int i9, int i10, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f1674a = i9;
        this.f1675b = i10;
        this.f1676c = i11;
        this.f1677d = i12;
        this.f1678e = i13;
        this.f1679f = i14;
        this.f1680g = bArr;
    }

    public f(Z5.b bVar) {
        this(bVar, 10, bVar.f8177a / 2, bVar.f8178b / 2);
    }

    public f(ConstraintLayout constraintLayout) {
        this.f1680g = constraintLayout;
    }
}
