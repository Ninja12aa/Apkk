package A2;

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
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        if (queryLocalInterface instanceof e) {
            return (e) queryLocalInterface;
        }
        return new H2.a(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", 1);
    }

    @Override // v2.AbstractC1844f
    public final s2.d[] o() {
        return I2.b.f1473d;
    }

    @Override // v2.AbstractC1844f
    public final String r() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // v2.AbstractC1844f
    public final String s() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // v2.AbstractC1844f
    public final boolean t() {
        return true;
    }
}
