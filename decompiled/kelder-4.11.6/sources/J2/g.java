package J2;

import F2.AbstractC0133i;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public final class g extends AbstractC0133i {
    @Override // F2.AbstractC0129e, D2.c
    public final int a() {
        return 17895000;
    }

    @Override // F2.AbstractC0129e
    public final IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof d ? (d) queryLocalInterface : new d(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", 0);
    }

    @Override // F2.AbstractC0129e
    public final C2.d[] h() {
        return R2.d.f2997e;
    }

    @Override // F2.AbstractC0129e
    public final String o() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // F2.AbstractC0129e
    public final String p() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // F2.AbstractC0129e
    public final boolean q() {
        return true;
    }
}
