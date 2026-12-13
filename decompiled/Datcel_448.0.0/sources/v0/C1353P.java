package v0;

import java.util.Arrays;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: v0.P, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1353P {

    /* renamed from: a, reason: collision with root package name */
    public final int f16804a;

    /* renamed from: b, reason: collision with root package name */
    public final String f16805b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16806c;

    /* renamed from: d, reason: collision with root package name */
    public final C1372o[] f16807d;

    /* renamed from: e, reason: collision with root package name */
    public int f16808e;

    static {
        AbstractC1527v.F(0);
        AbstractC1527v.F(1);
    }

    public C1353P(String str, C1372o... c1372oArr) {
        AbstractC1506a.c(c1372oArr.length > 0);
        this.f16805b = str;
        this.f16807d = c1372oArr;
        this.f16804a = c1372oArr.length;
        int h9 = AbstractC1341D.h(c1372oArr[0].f16970n);
        this.f16806c = h9 == -1 ? AbstractC1341D.h(c1372oArr[0].m) : h9;
        String str2 = c1372oArr[0].f16962d;
        str2 = (str2 == null || str2.equals("und")) ? StringUtils.EMPTY : str2;
        int i9 = c1372oArr[0].f16964f | 16384;
        for (int i10 = 1; i10 < c1372oArr.length; i10++) {
            String str3 = c1372oArr[i10].f16962d;
            if (!str2.equals((str3 == null || str3.equals("und")) ? StringUtils.EMPTY : str3)) {
                b(i10, "languages", c1372oArr[0].f16962d, c1372oArr[i10].f16962d);
                return;
            } else {
                if (i9 != (c1372oArr[i10].f16964f | 16384)) {
                    b(i10, "role flags", Integer.toBinaryString(c1372oArr[0].f16964f), Integer.toBinaryString(c1372oArr[i10].f16964f));
                    return;
                }
            }
        }
    }

    public static void b(int i9, String str, String str2, String str3) {
        StringBuilder f9 = AbstractC1330t.f("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        f9.append(str3);
        f9.append("' (track ");
        f9.append(i9);
        f9.append(")");
        AbstractC1506a.n("TrackGroup", StringUtils.EMPTY, new IllegalStateException(f9.toString()));
    }

    public final int a(C1372o c1372o) {
        int i9 = 0;
        while (true) {
            C1372o[] c1372oArr = this.f16807d;
            if (i9 >= c1372oArr.length) {
                return -1;
            }
            if (c1372o == c1372oArr[i9]) {
                return i9;
            }
            i9++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1353P.class == obj.getClass()) {
            C1353P c1353p = (C1353P) obj;
            if (this.f16805b.equals(c1353p.f16805b) && Arrays.equals(this.f16807d, c1353p.f16807d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f16808e == 0) {
            this.f16808e = Arrays.hashCode(this.f16807d) + AbstractC1330t.a(527, 31, this.f16805b);
        }
        return this.f16808e;
    }

    public final String toString() {
        return this.f16805b + ": " + Arrays.toString(this.f16807d);
    }
}
