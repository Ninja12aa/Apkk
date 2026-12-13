package v0;

import java.util.Arrays;
import u7.AbstractC1330t;
import y0.AbstractC1527v;

/* renamed from: v0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1364g {

    /* renamed from: h, reason: collision with root package name */
    public static final C1364g f16884h = new C1364g(1, 2, 3, null, -1, -1);

    /* renamed from: a, reason: collision with root package name */
    public final int f16885a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16886b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16887c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f16888d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16889e;

    /* renamed from: f, reason: collision with root package name */
    public final int f16890f;

    /* renamed from: g, reason: collision with root package name */
    public int f16891g;

    static {
        AbstractC1330t.g(0, 1, 2, 3, 4);
        AbstractC1527v.F(5);
    }

    public C1364g(int i9, int i10, int i11, byte[] bArr, int i12, int i13) {
        this.f16885a = i9;
        this.f16886b = i10;
        this.f16887c = i11;
        this.f16888d = bArr;
        this.f16889e = i12;
        this.f16890f = i13;
    }

    public static String a(int i9) {
        return i9 != -1 ? i9 != 1 ? i9 != 2 ? h.e.i(i9, "Undefined color range ") : "Limited range" : "Full range" : "Unset color range";
    }

    public static String b(int i9) {
        return i9 != -1 ? i9 != 6 ? i9 != 1 ? i9 != 2 ? h.e.i(i9, "Undefined color space ") : "BT601" : "BT709" : "BT2020" : "Unset color space";
    }

    public static String c(int i9) {
        return i9 != -1 ? i9 != 10 ? i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 6 ? i9 != 7 ? h.e.i(i9, "Undefined color transfer ") : "HLG" : "ST2084 PQ" : "SDR SMPTE 170M" : "sRGB" : "Linear" : "Gamma 2.2" : "Unset color transfer";
    }

    public static boolean e(C1364g c1364g) {
        if (c1364g == null) {
            return true;
        }
        int i9 = c1364g.f16885a;
        if (i9 != -1 && i9 != 1 && i9 != 2) {
            return false;
        }
        int i10 = c1364g.f16886b;
        if (i10 != -1 && i10 != 2) {
            return false;
        }
        int i11 = c1364g.f16887c;
        if ((i11 != -1 && i11 != 3) || c1364g.f16888d != null) {
            return false;
        }
        int i12 = c1364g.f16890f;
        if (i12 != -1 && i12 != 8) {
            return false;
        }
        int i13 = c1364g.f16889e;
        return i13 == -1 || i13 == 8;
    }

    public static int f(int i9) {
        if (i9 == 1) {
            return 1;
        }
        if (i9 != 9) {
            return (i9 == 4 || i9 == 5 || i9 == 6 || i9 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int g(int i9) {
        if (i9 == 1) {
            return 3;
        }
        if (i9 == 4) {
            return 10;
        }
        if (i9 == 13) {
            return 2;
        }
        if (i9 == 16) {
            return 6;
        }
        if (i9 != 18) {
            return (i9 == 6 || i9 == 7) ? 3 : -1;
        }
        return 7;
    }

    public final boolean d() {
        return (this.f16885a == -1 || this.f16886b == -1 || this.f16887c == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1364g.class == obj.getClass()) {
            C1364g c1364g = (C1364g) obj;
            if (this.f16885a == c1364g.f16885a && this.f16886b == c1364g.f16886b && this.f16887c == c1364g.f16887c && Arrays.equals(this.f16888d, c1364g.f16888d) && this.f16889e == c1364g.f16889e && this.f16890f == c1364g.f16890f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f16891g == 0) {
            this.f16891g = ((((Arrays.hashCode(this.f16888d) + ((((((527 + this.f16885a) * 31) + this.f16886b) * 31) + this.f16887c) * 31)) * 31) + this.f16889e) * 31) + this.f16890f;
        }
        return this.f16891g;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(b(this.f16885a));
        sb.append(", ");
        sb.append(a(this.f16886b));
        sb.append(", ");
        sb.append(c(this.f16887c));
        sb.append(", ");
        sb.append(this.f16888d != null);
        sb.append(", ");
        String str2 = "NA";
        int i9 = this.f16889e;
        if (i9 != -1) {
            str = i9 + "bit Luma";
        } else {
            str = "NA";
        }
        sb.append(str);
        sb.append(", ");
        int i10 = this.f16890f;
        if (i10 != -1) {
            str2 = i10 + "bit Chroma";
        }
        return B2.v.n(sb, str2, ")");
    }
}
