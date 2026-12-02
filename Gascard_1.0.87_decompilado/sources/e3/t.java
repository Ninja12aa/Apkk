package e3;

import java.nio.charset.Charset;
import q3.EnumC1617x0;
import q3.G0;
import q3.H0;
import q3.J0;
import q3.K0;
import q3.L0;
import q3.M0;
import q3.X0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f7353a = 0;

    static {
        Charset.forName("UTF-8");
    }

    public static M0 a(H0 h0) {
        J0 z3 = M0.z();
        int B6 = h0.B();
        z3.e();
        M0.w((M0) z3.f7077L, B6);
        for (G0 g02 : h0.A()) {
            K0 B7 = L0.B();
            String B8 = g02.A().B();
            B7.e();
            L0.w((L0) B7.f7077L, B8);
            EnumC1617x0 D4 = g02.D();
            B7.e();
            L0.y((L0) B7.f7077L, D4);
            X0 C6 = g02.C();
            B7.e();
            L0.x((L0) B7.f7077L, C6);
            int B9 = g02.B();
            B7.e();
            L0.z((L0) B7.f7077L, B9);
            L0 l02 = (L0) B7.b();
            z3.e();
            M0.x((M0) z3.f7077L, l02);
        }
        return (M0) z3.b();
    }
}
