package j2;

import J2.ServiceConnectionC0075b;
import L5.c;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.ReferrerDetails;
import j3.C0858a;
import j3.InterfaceC0860c;
import java.util.List;
import u2.i;

/* renamed from: j2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0857a extends InstallReferrerClient {

    /* renamed from: a, reason: collision with root package name */
    public int f13377a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Context f13378b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC0860c f13379c;

    /* renamed from: d, reason: collision with root package name */
    public ServiceConnectionC0075b f13380d;

    public C0857a(Context context) {
        this.f13378b = context.getApplicationContext();
    }

    public final void a() {
        this.f13377a = 3;
        if (this.f13380d != null) {
            i.x("Unbinding from service.");
            this.f13378b.unbindService(this.f13380d);
            this.f13380d = null;
        }
        this.f13379c = null;
    }

    public final ReferrerDetails b() {
        if (this.f13377a != 2 || this.f13379c == null || this.f13380d == null) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.f13378b.getPackageName());
        try {
            return new ReferrerDetails(((C0858a) this.f13379c).g(bundle));
        } catch (RemoteException e9) {
            i.y("RemoteException getting install referrer information");
            this.f13377a = 0;
            throw e9;
        }
    }

    public final void c(c cVar) {
        ServiceInfo serviceInfo;
        int i9 = this.f13377a;
        if ((i9 != 2 || this.f13379c == null || this.f13380d == null) ? false : true) {
            i.x("Service connection is valid. No need to re-initialize.");
            cVar.S(0);
            return;
        }
        if (i9 == 1) {
            i.y("Client is already in the process of connecting to the service.");
            cVar.S(3);
            return;
        }
        if (i9 == 3) {
            i.y("Client was already closed and can't be reused. Please create another instance.");
            cVar.S(3);
            return;
        }
        i.x("Starting install referrer service setup.");
        this.f13380d = new ServiceConnectionC0075b(this, cVar);
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        Context context = this.f13378b;
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty() || (serviceInfo = queryIntentServices.get(0).serviceInfo) == null) {
            this.f13377a = 0;
            i.x("Install Referrer service unavailable on device.");
            cVar.S(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if ("com.android.vending".equals(str) && str2 != null) {
            try {
                if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                    if (context.bindService(new Intent(intent), this.f13380d, 1)) {
                        i.x("Service was bonded successfully.");
                        return;
                    }
                    i.y("Connection to service is blocked.");
                    this.f13377a = 0;
                    cVar.S(1);
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        i.y("Play Store missing or incompatible. Version 8.3.73 or later required.");
        this.f13377a = 0;
        cVar.S(2);
    }
}
