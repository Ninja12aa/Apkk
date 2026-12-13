package i6;

import com.google.android.gms.common.api.f;
import h6.h;

/* renamed from: i6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0815a extends h {

    /* renamed from: b, reason: collision with root package name */
    public final int[] f12578b;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f12581e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f12582f;

    /* renamed from: a, reason: collision with root package name */
    public final int[] f12577a = new int[4];

    /* renamed from: c, reason: collision with root package name */
    public final float[] f12579c = new float[4];

    /* renamed from: d, reason: collision with root package name */
    public final float[] f12580d = new float[4];

    public AbstractC0815a() {
        int[] iArr = new int[8];
        this.f12578b = iArr;
        this.f12581e = new int[iArr.length / 2];
        this.f12582f = new int[iArr.length / 2];
    }

    public static void h(int[] iArr, float[] fArr) {
        int i9 = 0;
        float f9 = fArr[0];
        for (int i10 = 1; i10 < iArr.length; i10++) {
            float f10 = fArr[i10];
            if (f10 < f9) {
                i9 = i10;
                f9 = f10;
            }
        }
        iArr[i9] = iArr[i9] - 1;
    }

    public static void i(int[] iArr, float[] fArr) {
        int i9 = 0;
        float f9 = fArr[0];
        for (int i10 = 1; i10 < iArr.length; i10++) {
            float f10 = fArr[i10];
            if (f10 > f9) {
                i9 = i10;
                f9 = f10;
            }
        }
        iArr[i9] = iArr[i9] + 1;
    }

    public static boolean j(int[] iArr) {
        float f9 = (iArr[0] + iArr[1]) / ((iArr[2] + r1) + iArr[3]);
        if (f9 >= 0.7916667f && f9 <= 0.89285713f) {
            int i9 = f.API_PRIORITY_OTHER;
            int i10 = Integer.MIN_VALUE;
            for (int i11 : iArr) {
                if (i11 > i10) {
                    i10 = i11;
                }
                if (i11 < i9) {
                    i9 = i11;
                }
            }
            if (i10 < i9 * 10) {
                return true;
            }
        }
        return false;
    }
}
