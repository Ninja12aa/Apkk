package p307t5;

import F5.d;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import p227o5.C3127d;
import p259q5.InterfaceC3189e;
import p259q5.InterfaceC3207n;
import p275r5.AbstractC3239h;
import p275r5.C3236e;
import p275r5.C3252v;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends AbstractC3239h {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final C3252v f36055G;

    public j(Context context, Looper looper, C3236e c3236e, C3252v c3252v, InterfaceC3189e interfaceC3189e, InterfaceC3207n interfaceC3207n) {
        super(context, looper, 270, c3236e, interfaceC3189e, interfaceC3207n);
        this.f36055G = c3252v;
    }

    @Override // p275r5.AbstractC3234c
    @NonNull
    public final String A() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // p275r5.AbstractC3234c
    public final boolean B() {
        return true;
    }

    @Override // p275r5.AbstractC3234c, p5.a.f
    public final int l() {
        return 203400000;
    }

    @Override // p275r5.AbstractC3234c
    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof c ? (c) iInterfaceQueryLocalInterface : new c(iBinder);
    }

    @Override // p275r5.AbstractC3234c
    public final C3127d[] u() {
        return d.f2000c;
    }

    @Override // p275r5.AbstractC3234c
    public final Bundle w() {
        C3252v c3252v = this.f36055G;
        c3252v.getClass();
        Bundle bundle = new Bundle();
        String str = c3252v.f35651b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // p275r5.AbstractC3234c
    @NonNull
    public final String z() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }
}
