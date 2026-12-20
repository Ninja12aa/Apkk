package r1;

import java.util.Arrays;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final float[] f33197a;

    /* renamed from: b, reason: collision with root package name */
    private final int[] f33198b;

    public d(float[] fArr, int[] iArr) {
        this.f33197a = fArr;
        this.f33198b = iArr;
    }

    private int b(float f10) {
        int binarySearch = Arrays.binarySearch(this.f33197a, f10);
        if (binarySearch >= 0) {
            return this.f33198b[binarySearch];
        }
        int i10 = -(binarySearch + 1);
        if (i10 == 0) {
            return this.f33198b[0];
        }
        int[] iArr = this.f33198b;
        if (i10 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.f33197a;
        int i11 = i10 - 1;
        float f11 = fArr[i11];
        return w1.d.c((f10 - f11) / (fArr[i10] - f11), iArr[i11], iArr[i10]);
    }

    public d a(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            iArr[i10] = b(fArr[i10]);
        }
        return new d(fArr, iArr);
    }

    public int[] c() {
        return this.f33198b;
    }

    public float[] d() {
        return this.f33197a;
    }

    public int e() {
        return this.f33198b.length;
    }

    public void f(d dVar, d dVar2, float f10) {
        if (dVar.f33198b.length == dVar2.f33198b.length) {
            for (int i10 = 0; i10 < dVar.f33198b.length; i10++) {
                this.f33197a[i10] = w1.k.i(dVar.f33197a[i10], dVar2.f33197a[i10], f10);
                this.f33198b[i10] = w1.d.c(f10, dVar.f33198b[i10], dVar2.f33198b[i10]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + dVar.f33198b.length + " vs " + dVar2.f33198b.length + ")");
    }
}
