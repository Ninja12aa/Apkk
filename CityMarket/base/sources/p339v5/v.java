package p339v5;

import F5.i;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import okhttp3.internal.http.StatusLine;
import p227o5.C3127d;
import p259q5.InterfaceC3189e;
import p259q5.InterfaceC3207n;
import p275r5.AbstractC3239h;
import p275r5.C3236e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class v extends AbstractC3239h {
    public v(Context context, Looper looper, C3236e c3236e, InterfaceC3189e interfaceC3189e, InterfaceC3207n interfaceC3207n) {
        super(context, looper, StatusLine.HTTP_PERM_REDIRECT, c3236e, interfaceC3189e, interfaceC3207n);
    }

    @Override // p275r5.AbstractC3234c
    @NonNull
    public final String A() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // p275r5.AbstractC3234c
    public final boolean B() {
        return true;
    }

    @Override // p275r5.AbstractC3234c, p5.a.f
    public final int l() {
        return 17895000;
    }

    @Override // p275r5.AbstractC3234c
    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new i(iBinder);
    }

    @Override // p275r5.AbstractC3234c
    public final C3127d[] u() {
        return i.f2004b;
    }

    @Override // p275r5.AbstractC3234c
    @NonNull
    public final String z() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }
}
