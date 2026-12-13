package I2;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public final class a implements NsdManager.RegistrationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f3243a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3244b;

    public a(String str, String str2) {
        this.f3243a = str;
        this.f3244b = str2;
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onRegistrationFailed(NsdServiceInfo serviceInfo, int i9) {
        k.f(serviceInfo, "serviceInfo");
        b.a(this.f3244b);
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onServiceRegistered(NsdServiceInfo NsdServiceInfo) {
        k.f(NsdServiceInfo, "NsdServiceInfo");
        if (k.a(this.f3243a, NsdServiceInfo.getServiceName())) {
            return;
        }
        b.a(this.f3244b);
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onServiceUnregistered(NsdServiceInfo serviceInfo) {
        k.f(serviceInfo, "serviceInfo");
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onUnregistrationFailed(NsdServiceInfo serviceInfo, int i9) {
        k.f(serviceInfo, "serviceInfo");
    }
}
