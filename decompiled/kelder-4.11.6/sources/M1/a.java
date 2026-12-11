package M1;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class a implements NsdManager.RegistrationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2467a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2468b;

    public a(String str, String str2) {
        this.f2467a = str;
        this.f2468b = str2;
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onRegistrationFailed(NsdServiceInfo serviceInfo, int i5) {
        l.f(serviceInfo, "serviceInfo");
        b.a(this.f2468b);
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onServiceRegistered(NsdServiceInfo NsdServiceInfo) {
        l.f(NsdServiceInfo, "NsdServiceInfo");
        if (l.a(this.f2467a, NsdServiceInfo.getServiceName())) {
            return;
        }
        b.a(this.f2468b);
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onServiceUnregistered(NsdServiceInfo serviceInfo) {
        l.f(serviceInfo, "serviceInfo");
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onUnregistrationFailed(NsdServiceInfo serviceInfo, int i5) {
        l.f(serviceInfo, "serviceInfo");
    }
}
