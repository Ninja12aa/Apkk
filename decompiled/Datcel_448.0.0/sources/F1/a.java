package F1;

import a1.K;
import android.graphics.Rect;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public boolean f2226b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2227c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f2228d;

    /* renamed from: e, reason: collision with root package name */
    public int f2229e;

    /* renamed from: f, reason: collision with root package name */
    public int f2230f;

    /* renamed from: g, reason: collision with root package name */
    public Rect f2231g;

    /* renamed from: a, reason: collision with root package name */
    public final int[] f2225a = new int[4];

    /* renamed from: h, reason: collision with root package name */
    public int f2232h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f2233i = -1;

    public static int a(int[] iArr, int i9) {
        return (i9 < 0 || i9 >= iArr.length) ? iArr[0] : iArr[i9];
    }

    public static int c(int i9, int i10) {
        return (i9 & 16777215) | ((i10 * 17) << 24);
    }

    public final void b(K k2, boolean z8, Rect rect, int[] iArr) {
        int i9;
        int i10;
        int width = rect.width();
        int height = rect.height();
        int i11 = !z8 ? 1 : 0;
        int i12 = i11 * width;
        while (true) {
            int i13 = 0;
            do {
                int i14 = 0;
                for (int i15 = 1; i14 < i15 && i15 <= 64; i15 <<= 2) {
                    if (k2.b() < 4) {
                        i9 = -1;
                        i10 = 0;
                        break;
                    }
                    i14 = (i14 << 4) | k2.i(4);
                }
                i9 = i14 & 3;
                i10 = i14 < 4 ? width : i14 >> 2;
                int min = Math.min(i10, width - i13);
                if (min > 0) {
                    int i16 = i12 + min;
                    Arrays.fill(iArr, i12, i16, this.f2225a[i9]);
                    i13 += min;
                    i12 = i16;
                }
            } while (i13 < width);
            i11 += 2;
            if (i11 >= height) {
                return;
            }
            i12 = i11 * width;
            k2.c();
        }
    }
}
