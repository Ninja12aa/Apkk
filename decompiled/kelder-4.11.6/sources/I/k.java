package I;

import D.D;
import D.InterfaceC0084h0;
import X2.AbstractC0276l;
import android.util.Rational;
import android.util.Size;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f2097a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2098b;

    /* renamed from: c, reason: collision with root package name */
    public final Rational f2099c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2100d;

    public k(D d4, Rational rational) {
        this.f2097a = d4.b();
        this.f2098b = d4.c();
        this.f2099c = rational;
        boolean z2 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z2 = false;
        }
        this.f2100d = z2;
    }

    public final Size a(InterfaceC0084h0 interfaceC0084h0) {
        int t3 = interfaceC0084h0.t(0);
        Size size = (Size) interfaceC0084h0.g(InterfaceC0084h0.f1117m, null);
        if (size != null) {
            int a3 = AbstractC0276l.a(AbstractC0276l.b(t3), 1 == this.f2098b, this.f2097a);
            if (a3 == 90 || a3 == 270) {
                return new Size(size.getHeight(), size.getWidth());
            }
        }
        return size;
    }
}
