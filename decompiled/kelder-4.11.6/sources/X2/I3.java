package X2;

import java.util.EnumMap;

/* loaded from: classes.dex */
public abstract class I3 implements T3.d {
    public static int a(boolean[] zArr, int i5, int[] iArr, boolean z2) {
        int i6 = 0;
        for (int i7 : iArr) {
            int i8 = 0;
            while (i8 < i7) {
                zArr[i5] = z2;
                i8++;
                i5++;
            }
            i6 += i7;
            z2 = !z2;
        }
        return i6;
    }

    public abstract boolean[] b(String str);

    public int c() {
        return 10;
    }

    @Override // T3.d
    public W3.b n(String str, int i5, EnumMap enumMap) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        int c6 = c();
        T3.a aVar = T3.a.f3097X;
        if (enumMap.containsKey(aVar)) {
            c6 = Integer.parseInt(enumMap.get(aVar).toString());
        }
        boolean[] b2 = b(str);
        int length = b2.length;
        int i6 = c6 + length;
        int max = Math.max(200, i6);
        int max2 = Math.max(1, 200);
        int i7 = max / i6;
        int i8 = (max - (length * i7)) / 2;
        W3.b bVar = new W3.b(max, max2);
        int i9 = 0;
        while (i9 < length) {
            if (b2[i9]) {
                bVar.f(i8, 0, i7, max2);
            }
            i9++;
            i8 += i7;
        }
        return bVar;
    }
}
