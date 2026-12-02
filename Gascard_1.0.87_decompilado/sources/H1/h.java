package H1;

import O2.H7;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.Closeable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class h {
    public static final void a(a aVar, a aVar2) {
        if (!R1.a.b(h.class)) {
            try {
                G5.i.f("x", aVar);
                G5.i.f("b", aVar2);
                int[] iArr = aVar.f1384a;
                int i6 = iArr[0];
                int i7 = iArr[1];
                int i8 = iArr[2];
                float[] fArr = aVar.f1386c;
                float[] fArr2 = aVar2.f1386c;
                for (int i9 = 0; i9 < i6; i9++) {
                    for (int i10 = 0; i10 < i7; i10++) {
                        for (int i11 = 0; i11 < i8; i11++) {
                            int i12 = (i10 * i8) + (i9 * i7 * i8) + i11;
                            fArr[i12] = fArr[i12] + fArr2[i11];
                        }
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, h.class);
            }
        }
    }

    public static final void b(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                H7.a(th, th2);
            }
        }
    }

    public static final a c(a[] aVarArr) {
        if (R1.a.b(h.class)) {
            return null;
        }
        try {
            int i6 = aVarArr[0].f1384a[0];
            int i7 = 0;
            for (a aVar : aVarArr) {
                i7 += aVar.f1384a[1];
            }
            a aVar2 = new a(new int[]{i6, i7});
            float[] fArr = aVar2.f1386c;
            for (int i8 = 0; i8 < i6; i8++) {
                int i9 = i8 * i7;
                for (a aVar3 : aVarArr) {
                    float[] fArr2 = aVar3.f1386c;
                    int i10 = aVar3.f1384a[1];
                    System.arraycopy(fArr2, i8 * i10, fArr, i9, i10);
                    i9 += i10;
                }
            }
            return aVar2;
        } catch (Throwable th) {
            R1.a.a(th, h.class);
            return null;
        }
    }

    public static final a d(a aVar, a aVar2) {
        a aVar3;
        a aVar4 = null;
        if (R1.a.b(h.class)) {
            return null;
        }
        try {
            G5.i.f("x", aVar);
            G5.i.f("w", aVar2);
            int[] iArr = aVar.f1384a;
            int i6 = 0;
            int i7 = iArr[0];
            int i8 = iArr[1];
            int i9 = iArr[2];
            int[] iArr2 = aVar2.f1384a;
            int i10 = iArr2[0];
            int i11 = (i8 - i10) + 1;
            int i12 = iArr2[2];
            a aVar5 = new a(new int[]{i7, i11, i12});
            float[] fArr = aVar.f1386c;
            float[] fArr2 = aVar5.f1386c;
            float[] fArr3 = aVar2.f1386c;
            int i13 = 0;
            while (i13 < i7) {
                int i14 = i6;
                while (i14 < i12) {
                    int i15 = i6;
                    while (i15 < i11) {
                        float f2 = 0.0f;
                        aVar3 = aVar4;
                        int i16 = i6;
                        while (i16 < i10) {
                            while (i6 < i9) {
                                try {
                                    f2 = (fArr[((i16 + i15) * i9) + (i8 * i9 * i13) + i6] * fArr3[(((i16 * i9) + i6) * i12) + i14]) + f2;
                                    i6++;
                                } catch (Throwable th) {
                                    th = th;
                                    R1.a.a(th, h.class);
                                    return aVar3;
                                }
                            }
                            i16++;
                            i6 = 0;
                        }
                        fArr2[(i15 * i12) + (i11 * i12 * i13) + i14] = f2;
                        i15++;
                        aVar4 = aVar3;
                        i6 = 0;
                    }
                    i14++;
                    i6 = 0;
                }
                i13++;
                i6 = 0;
            }
            return aVar5;
        } catch (Throwable th2) {
            th = th2;
            aVar3 = null;
        }
    }

    public static final a e(a aVar, a aVar2, a aVar3) {
        if (R1.a.b(h.class)) {
            return null;
        }
        try {
            G5.i.f("x", aVar);
            G5.i.f("w", aVar2);
            G5.i.f("b", aVar3);
            int i6 = aVar.f1384a[0];
            int i7 = aVar3.f1384a[0];
            a i8 = i(aVar, aVar2);
            float[] fArr = aVar3.f1386c;
            float[] fArr2 = i8.f1386c;
            for (int i9 = 0; i9 < i6; i9++) {
                for (int i10 = 0; i10 < i7; i10++) {
                    int i11 = (i9 * i7) + i10;
                    fArr2[i11] = fArr2[i11] + fArr[i10];
                }
            }
            return i8;
        } catch (Throwable th) {
            R1.a.a(th, h.class);
            return null;
        }
    }

    public static final a f(String[] strArr, a aVar) {
        if (R1.a.b(h.class)) {
            return null;
        }
        try {
            G5.i.f("w", aVar);
            int length = strArr.length;
            int i6 = aVar.f1384a[1];
            a aVar2 = new a(new int[]{length, RecognitionOptions.ITF, i6});
            float[] fArr = aVar2.f1386c;
            float[] fArr2 = aVar.f1386c;
            for (int i7 = 0; i7 < length; i7++) {
                int[] d6 = i.f1413a.d(strArr[i7]);
                for (int i8 = 0; i8 < 128; i8++) {
                    System.arraycopy(fArr2, d6[i8] * i6, fArr, (i6 * i8) + (i6 * RecognitionOptions.ITF * i7), i6);
                }
            }
            return aVar2;
        } catch (Throwable th) {
            R1.a.a(th, h.class);
            return null;
        }
    }

    public static final void g(a aVar) {
        if (!R1.a.b(h.class)) {
            try {
                G5.i.f("x", aVar);
                int[] iArr = aVar.f1384a;
                if (1 >= iArr.length) {
                    return;
                }
                int length = iArr.length;
                int i6 = 1;
                for (int i7 = 1; i7 < length; i7++) {
                    i6 *= aVar.f1384a[i7];
                }
                int[] iArr2 = {aVar.f1384a[0], i6};
                aVar.f1384a = iArr2;
                int a6 = i.a(iArr2);
                float[] fArr = new float[a6];
                System.arraycopy(aVar.f1386c, 0, fArr, 0, Math.min(aVar.f1385b, a6));
                aVar.f1386c = fArr;
                aVar.f1385b = a6;
            } catch (Throwable th) {
                R1.a.a(th, h.class);
            }
        }
    }

    public static final a h(a aVar, int i6) {
        a aVar2;
        a aVar3 = null;
        if (R1.a.b(h.class)) {
            return null;
        }
        try {
            G5.i.f("x", aVar);
            int[] iArr = aVar.f1384a;
            int i7 = 0;
            int i8 = iArr[0];
            int i9 = iArr[1];
            int i10 = iArr[2];
            int i11 = (i9 - i6) + 1;
            a aVar4 = new a(new int[]{i8, i11, i10});
            float[] fArr = aVar.f1386c;
            float[] fArr2 = aVar4.f1386c;
            int i12 = 0;
            while (i12 < i8) {
                int i13 = i7;
                while (i13 < i10) {
                    int i14 = i7;
                    while (i14 < i11) {
                        int i15 = i14 * i10;
                        int i16 = (i12 * i11 * i10) + i15 + i13;
                        int i17 = (i12 * i9 * i10) + i15 + i13;
                        fArr2[i16] = Float.MIN_VALUE;
                        int i18 = i7;
                        while (i18 < i6) {
                            aVar2 = aVar3;
                            try {
                                fArr2[i16] = Math.max(fArr2[i16], fArr[(i18 * i10) + i17]);
                                i18++;
                                aVar3 = aVar2;
                            } catch (Throwable th) {
                                th = th;
                                R1.a.a(th, h.class);
                                return aVar2;
                            }
                        }
                        i14++;
                        i7 = 0;
                    }
                    i13++;
                    i7 = 0;
                }
                i12++;
                i7 = 0;
            }
            return aVar4;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar3;
        }
    }

    public static final a i(a aVar, a aVar2) {
        if (R1.a.b(h.class)) {
            return null;
        }
        try {
            G5.i.f("x", aVar);
            G5.i.f("w", aVar2);
            int i6 = aVar.f1384a[0];
            int[] iArr = aVar2.f1384a;
            int i7 = iArr[0];
            int i8 = iArr[1];
            a aVar3 = new a(new int[]{i6, i8});
            float[] fArr = aVar.f1386c;
            float[] fArr2 = aVar2.f1386c;
            float[] fArr3 = aVar3.f1386c;
            for (int i9 = 0; i9 < i6; i9++) {
                for (int i10 = 0; i10 < i8; i10++) {
                    int i11 = (i9 * i8) + i10;
                    fArr3[i11] = 0.0f;
                    for (int i12 = 0; i12 < i7; i12++) {
                        fArr3[i11] = (fArr[(i9 * i7) + i12] * fArr2[(i12 * i8) + i10]) + fArr3[i11];
                    }
                }
            }
            return aVar3;
        } catch (Throwable th) {
            R1.a.a(th, h.class);
            return null;
        }
    }

    public static final void j(a aVar) {
        if (!R1.a.b(h.class)) {
            try {
                G5.i.f("x", aVar);
                float[] fArr = aVar.f1386c;
                int length = fArr.length;
                for (int i6 = 0; i6 < length; i6++) {
                    if (fArr[i6] < 0.0f) {
                        fArr[i6] = 0.0f;
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, h.class);
            }
        }
    }

    public static final void k(a aVar) {
        if (!R1.a.b(h.class)) {
            try {
                G5.i.f("x", aVar);
                int[] iArr = aVar.f1384a;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float[] fArr = aVar.f1386c;
                for (int i8 = 0; i8 < i6; i8++) {
                    int i9 = i8 * i7;
                    int i10 = i9 + i7;
                    float f2 = Float.MIN_VALUE;
                    for (int i11 = i9; i11 < i10; i11++) {
                        float f6 = fArr[i11];
                        if (f6 > f2) {
                            f2 = f6;
                        }
                    }
                    float f7 = 0.0f;
                    for (int i12 = i9; i12 < i10; i12++) {
                        float exp = (float) Math.exp(fArr[i12] - f2);
                        fArr[i12] = exp;
                        f7 += exp;
                    }
                    while (i9 < i10) {
                        fArr[i9] = fArr[i9] / f7;
                        i9++;
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, h.class);
            }
        }
    }

    public static final a l(a aVar) {
        if (R1.a.b(h.class)) {
            return null;
        }
        try {
            int[] iArr = aVar.f1384a;
            int i6 = iArr[0];
            int i7 = iArr[1];
            a aVar2 = new a(new int[]{i7, i6});
            float[] fArr = aVar.f1386c;
            float[] fArr2 = aVar2.f1386c;
            for (int i8 = 0; i8 < i6; i8++) {
                for (int i9 = 0; i9 < i7; i9++) {
                    fArr2[(i9 * i6) + i8] = fArr[(i8 * i7) + i9];
                }
            }
            return aVar2;
        } catch (Throwable th) {
            R1.a.a(th, h.class);
            return null;
        }
    }

    public static final a m(a aVar) {
        if (R1.a.b(h.class)) {
            return null;
        }
        try {
            int[] iArr = aVar.f1384a;
            int i6 = iArr[0];
            int i7 = iArr[1];
            int i8 = iArr[2];
            a aVar2 = new a(new int[]{i8, i7, i6});
            float[] fArr = aVar.f1386c;
            float[] fArr2 = aVar2.f1386c;
            for (int i9 = 0; i9 < i6; i9++) {
                for (int i10 = 0; i10 < i7; i10++) {
                    for (int i11 = 0; i11 < i8; i11++) {
                        fArr2[(i10 * i6) + (i11 * i6 * i7) + i9] = fArr[(i10 * i8) + (i9 * i7 * i8) + i11];
                    }
                }
            }
            return aVar2;
        } catch (Throwable th) {
            R1.a.a(th, h.class);
            return null;
        }
    }
}
