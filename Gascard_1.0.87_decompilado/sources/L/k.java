package L;

import H.C;
import H.InterfaceC0076g0;
import O2.J0;
import android.util.Rational;
import android.util.Size;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f1737a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1738b;

    /* renamed from: c, reason: collision with root package name */
    public final Rational f1739c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f1740d;

    public k(C c6, Rational rational) {
        this.f1737a = c6.b();
        this.f1738b = c6.c();
        this.f1739c = rational;
        boolean z3 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z3 = false;
        }
        this.f1740d = z3;
    }

    public final Size a(InterfaceC0076g0 interfaceC0076g0) {
        int l4 = interfaceC0076g0.l();
        Size size = (Size) interfaceC0076g0.h(InterfaceC0076g0.f1319n, null);
        if (size != null) {
            int b6 = J0.b(l4);
            boolean z3 = true;
            if (1 != this.f1738b) {
                z3 = false;
            }
            int a6 = J0.a(b6, this.f1737a, z3);
            if (a6 == 90 || a6 == 270) {
                return new Size(size.getHeight(), size.getWidth());
            }
        }
        return size;
    }
}
