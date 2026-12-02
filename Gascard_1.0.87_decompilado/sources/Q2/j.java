package Q2;

import X2.AbstractC0648a;
import android.os.IBinder;
import android.os.IInterface;
import v2.AbstractC1844f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends AbstractC1844f {
    @Override // v2.AbstractC1844f, t2.InterfaceC1708d
    public final int f() {
        return 17895000;
    }

    @Override // v2.AbstractC1844f
    public final IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.pay.internal.IPayService");
        if (queryLocalInterface instanceof b) {
            return (b) queryLocalInterface;
        }
        return new H2.a(iBinder, "com.google.android.gms.pay.internal.IPayService", 6);
    }

    @Override // v2.AbstractC1844f
    public final s2.d[] o() {
        return new s2.d[]{AbstractC0648a.f5068b, AbstractC0648a.f5069c, AbstractC0648a.f5061K, AbstractC0648a.f5071e, AbstractC0648a.f5072f, AbstractC0648a.f5073g, AbstractC0648a.f5074h, AbstractC0648a.f5075i, AbstractC0648a.j, AbstractC0648a.f5076k, AbstractC0648a.f5077l, AbstractC0648a.f5078m, AbstractC0648a.f5079n, AbstractC0648a.f5081p, AbstractC0648a.f5080o, AbstractC0648a.f5082q, AbstractC0648a.f5084s, AbstractC0648a.f5083r, AbstractC0648a.f5070d, AbstractC0648a.f5085t, AbstractC0648a.f5086u, AbstractC0648a.f5087v, AbstractC0648a.f5088w, AbstractC0648a.f5089x, AbstractC0648a.f5051A, AbstractC0648a.f5090y, AbstractC0648a.f5091z, AbstractC0648a.f5053C, AbstractC0648a.f5052B, AbstractC0648a.f5054D, AbstractC0648a.f5055E, AbstractC0648a.f5056F, AbstractC0648a.f5057G, AbstractC0648a.f5058H, AbstractC0648a.f5059I, AbstractC0648a.f5060J, AbstractC0648a.f5062L, AbstractC0648a.f5063M, AbstractC0648a.f5064N, AbstractC0648a.f5065O, AbstractC0648a.f5066P};
    }

    @Override // v2.AbstractC1844f
    public final String r() {
        return "com.google.android.gms.pay.internal.IPayService";
    }

    @Override // v2.AbstractC1844f
    public final String s() {
        return "com.google.android.gms.pay.service.BIND";
    }

    @Override // v2.AbstractC1844f
    public final boolean t() {
        return true;
    }

    @Override // v2.AbstractC1844f
    public final boolean v() {
        return true;
    }
}
