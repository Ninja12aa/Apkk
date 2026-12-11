package p3;

import X2.F4;
import Y2.AbstractC0447j0;
import java.math.RoundingMode;
import java.util.Arrays;

/* renamed from: p3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1682a {

    /* renamed from: a, reason: collision with root package name */
    public final String f11509a;

    /* renamed from: b, reason: collision with root package name */
    public final char[] f11510b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11511c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11512d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11513e;

    /* renamed from: f, reason: collision with root package name */
    public final int f11514f;

    /* renamed from: g, reason: collision with root package name */
    public final byte[] f11515g;

    public C1682a(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        int i5 = 0;
        while (true) {
            if (i5 >= cArr.length) {
                this.f11509a = str;
                this.f11510b = cArr;
                try {
                    int length = cArr.length;
                    RoundingMode roundingMode = RoundingMode.UNNECESSARY;
                    int b2 = AbstractC0447j0.b(length);
                    this.f11512d = b2;
                    int numberOfTrailingZeros = Integer.numberOfTrailingZeros(b2);
                    int i6 = 1 << (3 - numberOfTrailingZeros);
                    this.f11513e = i6;
                    this.f11514f = b2 >> numberOfTrailingZeros;
                    this.f11511c = cArr.length - 1;
                    this.f11515g = bArr;
                    boolean[] zArr = new boolean[i6];
                    for (int i7 = 0; i7 < this.f11514f; i7++) {
                        int i8 = this.f11512d;
                        RoundingMode roundingMode2 = RoundingMode.CEILING;
                        zArr[AbstractC0447j0.a(i7 * 8, i8)] = true;
                    }
                    return;
                } catch (ArithmeticException e6) {
                    throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e6);
                }
            }
            char c6 = cArr[i5];
            if (!(c6 < 128)) {
                throw new IllegalArgumentException(F4.a("Non-ASCII character: %s", Character.valueOf(c6)));
            }
            if (!(bArr[c6] == -1)) {
                throw new IllegalArgumentException(F4.a("Duplicate character: %s", Character.valueOf(c6)));
            }
            bArr[c6] = (byte) i5;
            i5++;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1682a)) {
            return false;
        }
        C1682a c1682a = (C1682a) obj;
        c1682a.getClass();
        return Arrays.equals(this.f11510b, c1682a.f11510b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f11510b) + 1237;
    }

    public final String toString() {
        return this.f11509a;
    }
}
