package A2;

import N2.u;
import O2.AbstractC0291n6;
import V4.D;
import b3.o;
import io.sentry.util.q;
import java.util.Arrays;
import t2.AbstractC1711g;
import t2.InterfaceC1715k;
import v2.v;
import z2.C1941a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i extends AbstractC1711g {

    /* renamed from: k, reason: collision with root package name */
    public static final q f39k = new q("ModuleInstall.API", new g(0), (u) new Object());

    public final o e(InterfaceC1715k... interfaceC1715kArr) {
        boolean z3;
        if (interfaceC1715kArr.length > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        v.a("Please provide at least one OptionalModuleApi.", z3);
        for (InterfaceC1715k interfaceC1715k : interfaceC1715kArr) {
            v.h("Requested API must not be null.", interfaceC1715k);
        }
        a b6 = a.b(Arrays.asList(interfaceC1715kArr), false);
        if (b6.f29H.isEmpty()) {
            return AbstractC0291n6.e(new C1941a(0, true));
        }
        D b7 = D.b();
        b7.f4677d = new s2.d[]{I2.b.f1472c};
        b7.f4675b = 27301;
        b7.f4674a = false;
        b7.f4676c = new Q3.c(this, b6);
        return d(0, b7.a());
    }
}
