package t1;

import B.C0009c0;
import N1.ServiceConnectionC0161b;
import Y2.C0;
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
import java.util.List;
import x2.C1879a;
import x2.InterfaceC1881c;

/* renamed from: t1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1740a extends InstallReferrerClient {

    /* renamed from: a, reason: collision with root package name */
    public int f11809a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Context f11810b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC1881c f11811c;

    /* renamed from: d, reason: collision with root package name */
    public ServiceConnectionC0161b f11812d;

    public C1740a(Context context) {
        this.f11810b = context.getApplicationContext();
    }

    public final void a() {
        this.f11809a = 3;
        if (this.f11812d != null) {
            C0.a("Unbinding from service.");
            this.f11810b.unbindService(this.f11812d);
            this.f11812d = null;
        }
        this.f11811c = null;
    }

    public final ReferrerDetails b() {
        if (this.f11809a != 2 || this.f11811c == null || this.f11812d == null) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.f11810b.getPackageName());
        try {
            return new ReferrerDetails(((C1879a) this.f11811c).d(bundle));
        } catch (RemoteException e6) {
            C0.b("RemoteException getting install referrer information");
            this.f11809a = 0;
            throw e6;
        }
    }

    public final void c(C0009c0 c0009c0) {
        ServiceInfo serviceInfo;
        int i5 = this.f11809a;
        if ((i5 != 2 || this.f11811c == null || this.f11812d == null) ? false : true) {
            C0.a("Service connection is valid. No need to re-initialize.");
            c0009c0.w(0);
            return;
        }
        if (i5 == 1) {
            C0.b("Client is already in the process of connecting to the service.");
            c0009c0.w(3);
            return;
        }
        if (i5 == 3) {
            C0.b("Client was already closed and can't be reused. Please create another instance.");
            c0009c0.w(3);
            return;
        }
        C0.a("Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        Context context = this.f11810b;
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty() || (serviceInfo = queryIntentServices.get(0).serviceInfo) == null) {
            this.f11809a = 0;
            C0.a("Install Referrer service unavailable on device.");
            c0009c0.w(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if ("com.android.vending".equals(str) && str2 != null) {
            try {
                if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                    Intent intent2 = new Intent(intent);
                    ServiceConnectionC0161b serviceConnectionC0161b = new ServiceConnectionC0161b(this, c0009c0);
                    this.f11812d = serviceConnectionC0161b;
                    try {
                        if (context.bindService(intent2, serviceConnectionC0161b, 1)) {
                            C0.a("Service was bonded successfully.");
                            return;
                        }
                        C0.b("Connection to service is blocked.");
                        this.f11809a = 0;
                        c0009c0.w(1);
                        return;
                    } catch (SecurityException unused) {
                        C0.b("No permission to connect to service.");
                        this.f11809a = 0;
                        c0009c0.w(4);
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        C0.b("Play Store missing or incompatible. Version 8.3.73 or later required.");
        this.f11809a = 0;
        c0009c0.w(2);
    }
}
