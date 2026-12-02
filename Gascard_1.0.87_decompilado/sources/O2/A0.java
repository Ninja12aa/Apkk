package O2;

import java.util.EnumMap;
import y4.EnumC1927a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class A0 implements y4.f {
    public static int a(boolean[] zArr, int i6, int[] iArr, boolean z3) {
        int i7 = 0;
        for (int i8 : iArr) {
            int i9 = 0;
            while (i9 < i8) {
                zArr[i6] = z3;
                i9++;
                i6++;
            }
            i7 += i8;
            z3 = !z3;
        }
        return i7;
    }

    public abstract boolean[] b(String str);

    public int c() {
        return 10;
    }

    @Override // y4.f
    public B4.b i(String str, EnumC1927a enumC1927a, EnumMap enumMap) {
        if (!str.isEmpty()) {
            int c6 = c();
            y4.b bVar = y4.b.MARGIN;
            if (enumMap.containsKey(bVar)) {
                c6 = Integer.parseInt(enumMap.get(bVar).toString());
            }
            boolean[] b6 = b(str);
            int length = b6.length;
            int i6 = c6 + length;
            int max = Math.max(200, i6);
            int max2 = Math.max(1, 200);
            int i7 = max / i6;
            int i8 = (max - (length * i7)) / 2;
            B4.b bVar2 = new B4.b(max, max2);
            int i9 = 0;
            while (i9 < length) {
                if (b6[i9]) {
                    bVar2.c(i8, 0, i7, max2);
                }
                i9++;
                i8 += i7;
            }
            return bVar2;
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
