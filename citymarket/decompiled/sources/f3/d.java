package f3;

import i2.w;
import u3.g0;

/* loaded from: classes.dex */
public abstract class d {
    public static String a(short s10) {
        return g0.f34473r.q(b(s10));
    }

    private static int b(short s10) {
        return s10 != 0 ? s10 != 1 ? s10 != 2 ? s10 != 3 ? w.f29161a0 : w.f29179j0 : w.f29195r0 : w.f29189o0 : w.f29191p0;
    }

    public static int c(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? w.f29187n0 : w.f29185m0 : w.f29183l0 : w.f29187n0;
    }

    private static String d(short s10) {
        if (s10 == 0) {
            return "DSP";
        }
        if (s10 == 1) {
            return "UPD";
        }
        if (s10 == 2) {
            return "DLT";
        }
        if (s10 == 3) {
            return "INS";
        }
        throw new IllegalArgumentException("Invalid mode");
    }

    public static boolean e(short s10) {
        return s10 == 3 || s10 == 1 || s10 == 2;
    }

    public static void f(r3.b bVar, short s10) {
        if (bVar.N("Mode") != null) {
            bVar.b("Mode", d(s10));
        }
    }
}
