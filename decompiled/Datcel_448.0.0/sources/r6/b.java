package r6;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Z5.b f15736a;

    /* renamed from: c, reason: collision with root package name */
    public final int f15738c;

    /* renamed from: d, reason: collision with root package name */
    public final int f15739d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15740e;

    /* renamed from: f, reason: collision with root package name */
    public final int f15741f;

    /* renamed from: g, reason: collision with root package name */
    public final float f15742g;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f15737b = new ArrayList(5);

    /* renamed from: h, reason: collision with root package name */
    public final int[] f15743h = new int[3];

    public b(Z5.b bVar, int i9, int i10, int i11, int i12, float f9) {
        this.f15736a = bVar;
        this.f15738c = i9;
        this.f15739d = i10;
        this.f15740e = i11;
        this.f15741f = i12;
        this.f15742g = f9;
    }

    public final boolean a(int[] iArr) {
        float f9 = this.f15742g;
        float f10 = f9 / 2.0f;
        for (int i9 = 0; i9 < 3; i9++) {
            if (Math.abs(f9 - iArr[i9]) >= f10) {
                return false;
            }
        }
        return true;
    }

    public final C1211a b(int i9, int i10, int[] iArr) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = i11 + i12 + iArr[2];
        float f9 = (i10 - r5) - (i12 / 2.0f);
        int i14 = (int) f9;
        int i15 = i12 * 2;
        Z5.b bVar = this.f15736a;
        int i16 = bVar.f8178b;
        int[] iArr2 = this.f15743h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        int i17 = i9;
        while (i17 >= 0 && bVar.b(i14, i17)) {
            int i18 = iArr2[1];
            if (i18 > i15) {
                break;
            }
            iArr2[1] = i18 + 1;
            i17--;
        }
        float f10 = Float.NaN;
        if (i17 >= 0 && iArr2[1] <= i15) {
            while (i17 >= 0 && !bVar.b(i14, i17)) {
                int i19 = iArr2[0];
                if (i19 > i15) {
                    break;
                }
                iArr2[0] = i19 + 1;
                i17--;
            }
            if (iArr2[0] <= i15) {
                int i20 = i9 + 1;
                while (i20 < i16 && bVar.b(i14, i20)) {
                    int i21 = iArr2[1];
                    if (i21 > i15) {
                        break;
                    }
                    iArr2[1] = i21 + 1;
                    i20++;
                }
                if (i20 != i16 && iArr2[1] <= i15) {
                    while (i20 < i16 && !bVar.b(i14, i20)) {
                        int i22 = iArr2[2];
                        if (i22 > i15) {
                            break;
                        }
                        iArr2[2] = i22 + 1;
                        i20++;
                    }
                    int i23 = iArr2[2];
                    if (i23 <= i15 && Math.abs(((iArr2[0] + iArr2[1]) + i23) - i13) * 5 < i13 * 2 && a(iArr2)) {
                        f10 = (i20 - iArr2[2]) - (iArr2[1] / 2.0f);
                    }
                }
            }
        }
        if (Float.isNaN(f10)) {
            return null;
        }
        float f11 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        ArrayList arrayList = this.f15737b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1211a c1211a = (C1211a) it.next();
            if (Math.abs(f10 - c1211a.f7105b) <= f11) {
                float f12 = c1211a.f7104a;
                if (Math.abs(f9 - f12) <= f11) {
                    float f13 = c1211a.f15735c;
                    float abs = Math.abs(f11 - f13);
                    if (abs <= 1.0f || abs <= f13) {
                        return new C1211a((f12 + f9) / 2.0f, (c1211a.f7105b + f10) / 2.0f, (f13 + f11) / 2.0f);
                    }
                } else {
                    continue;
                }
            }
        }
        arrayList.add(new C1211a(f9, f10, f11));
        return null;
    }
}
