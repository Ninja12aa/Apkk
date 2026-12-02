package L1;

import G5.i;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements NsdManager.RegistrationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1867a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1868b;

    public a(String str, String str2) {
        this.f1867a = str;
        this.f1868b = str2;
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onRegistrationFailed(NsdServiceInfo nsdServiceInfo, int i6) {
        i.f("serviceInfo", nsdServiceInfo);
        b.a(this.f1868b);
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onServiceRegistered(NsdServiceInfo nsdServiceInfo) {
        i.f("NsdServiceInfo", nsdServiceInfo);
        if (!i.a(this.f1867a, nsdServiceInfo.getServiceName())) {
            b.a(this.f1868b);
        }
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onServiceUnregistered(NsdServiceInfo nsdServiceInfo) {
        i.f("serviceInfo", nsdServiceInfo);
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onUnregistrationFailed(NsdServiceInfo nsdServiceInfo, int i6) {
        i.f("serviceInfo", nsdServiceInfo);
    }
}
