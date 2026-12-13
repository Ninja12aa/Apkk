package S0;

import java.util.Arrays;
import java.util.Random;

/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final Random f6113a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f6114b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f6115c;

    public m0() {
        this(new Random());
    }

    public final m0 a() {
        return new m0(new Random(this.f6113a.nextLong()));
    }

    public final m0 b(int i9, int i10) {
        int[] iArr;
        Random random;
        int[] iArr2 = new int[i10];
        int[] iArr3 = new int[i10];
        int i11 = 0;
        while (true) {
            iArr = this.f6114b;
            random = this.f6113a;
            if (i11 >= i10) {
                break;
            }
            iArr2[i11] = random.nextInt(iArr.length + 1);
            int i12 = i11 + 1;
            int nextInt = random.nextInt(i12);
            iArr3[i11] = iArr3[nextInt];
            iArr3[nextInt] = i11 + i9;
            i11 = i12;
        }
        Arrays.sort(iArr2);
        int[] iArr4 = new int[iArr.length + i10];
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < iArr.length + i10; i15++) {
            if (i13 >= i10 || i14 != iArr2[i13]) {
                int i16 = i14 + 1;
                int i17 = iArr[i14];
                iArr4[i15] = i17;
                if (i17 >= i9) {
                    iArr4[i15] = i17 + i10;
                }
                i14 = i16;
            } else {
                iArr4[i15] = iArr3[i13];
                i13++;
            }
        }
        return new m0(iArr4, new Random(random.nextLong()));
    }

    public final m0 c(int i9, int i10) {
        int i11 = i10 - i9;
        int[] iArr = this.f6114b;
        int[] iArr2 = new int[iArr.length - i11];
        int i12 = 0;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            if (i14 < i9 || i14 >= i10) {
                int i15 = i13 - i12;
                if (i14 >= i9) {
                    i14 -= i11;
                }
                iArr2[i15] = i14;
            } else {
                i12++;
            }
        }
        return new m0(iArr2, new Random(this.f6113a.nextLong()));
    }

    public m0(int[] iArr, Random random) {
        this.f6114b = iArr;
        this.f6113a = random;
        this.f6115c = new int[iArr.length];
        for (int i9 = 0; i9 < iArr.length; i9++) {
            this.f6115c[iArr[i9]] = i9;
        }
    }

    public m0(Random random) {
        this(new int[0], random);
    }
}
