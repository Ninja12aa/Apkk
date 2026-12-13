package m6;

import java.lang.reflect.Array;
import l6.AbstractC0981a;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final float[][] f14269a = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 2787, 8);

    static {
        int i9;
        for (int i10 = 0; i10 < 2787; i10++) {
            int i11 = AbstractC0981a.f14199b[i10];
            int i12 = i11 & 1;
            int i13 = 0;
            while (i13 < 8) {
                float f9 = 0.0f;
                while (true) {
                    i9 = i11 & 1;
                    if (i9 == i12) {
                        f9 += 1.0f;
                        i11 >>= 1;
                    }
                }
                f14269a[i10][7 - i13] = f9 / 17.0f;
                i13++;
                i12 = i9;
            }
        }
    }
}
