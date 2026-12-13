package C4;

import N4.Z;
import N4.f0;
import N4.g0;
import N4.h0;
import N4.i0;
import N4.j0;
import N4.k0;
import N4.r0;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f1114a = 0;

    static {
        Charset.forName("UTF-8");
    }

    public static k0 a(g0 g0Var) {
        h0 z8 = k0.z();
        int B8 = g0Var.B();
        z8.e();
        k0.w((k0) z8.f10919b, B8);
        for (f0 f0Var : g0Var.A()) {
            i0 B9 = j0.B();
            String B10 = f0Var.A().B();
            B9.e();
            j0.w((j0) B9.f10919b, B10);
            Z D8 = f0Var.D();
            B9.e();
            j0.y((j0) B9.f10919b, D8);
            r0 C8 = f0Var.C();
            B9.e();
            j0.x((j0) B9.f10919b, C8);
            int B11 = f0Var.B();
            B9.e();
            j0.z((j0) B9.f10919b, B11);
            j0 j0Var = (j0) B9.b();
            z8.e();
            k0.x((k0) z8.f10919b, j0Var);
        }
        return (k0) z8.b();
    }
}
