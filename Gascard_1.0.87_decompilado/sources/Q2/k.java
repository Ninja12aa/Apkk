package Q2;

import X2.AbstractC0648a;
import android.os.IBinder;
import android.os.IInterface;
import v2.AbstractC1844f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends AbstractC1844f {
    @Override // v2.AbstractC1844f, t2.InterfaceC1708d
    public final int f() {
        return 17895000;
    }

    @Override // v2.AbstractC1844f
    public final IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.pay.internal.IThirdPartyPayService");
        if (queryLocalInterface instanceof d) {
            return (d) queryLocalInterface;
        }
        return new H2.a(iBinder, "com.google.android.gms.pay.internal.IThirdPartyPayService", 6);
    }

    @Override // v2.AbstractC1844f
    public final s2.d[] o() {
        return new s2.d[]{AbstractC0648a.f5074h, AbstractC0648a.f5090y, AbstractC0648a.f5091z, AbstractC0648a.f5052B};
    }

    @Override // v2.AbstractC1844f
    public final String r() {
        return "com.google.android.gms.pay.internal.IThirdPartyPayService";
    }

    @Override // v2.AbstractC1844f
    public final String s() {
        return "com.google.android.gms.pay.service.THIRD_PARTY";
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
