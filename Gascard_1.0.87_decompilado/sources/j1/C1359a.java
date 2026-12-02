package j1;

import M1.ServiceConnectionC0130b;
import O2.AbstractC0222g7;
import Q3.c;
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
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.List;
import m2.C1398a;
import m2.InterfaceC1400c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: j1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1359a extends InstallReferrerClient {

    /* renamed from: a, reason: collision with root package name */
    public int f11355a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Context f11356b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC1400c f11357c;

    /* renamed from: d, reason: collision with root package name */
    public ServiceConnectionC0130b f11358d;

    public C1359a(Context context) {
        this.f11356b = context.getApplicationContext();
    }

    public final void a() {
        this.f11355a = 3;
        if (this.f11358d != null) {
            AbstractC0222g7.a("Unbinding from service.");
            this.f11356b.unbindService(this.f11358d);
            this.f11358d = null;
        }
        this.f11357c = null;
    }

    public final ReferrerDetails b() {
        if (this.f11355a == 2 && this.f11357c != null && this.f11358d != null) {
            Bundle bundle = new Bundle();
            bundle.putString("package_name", this.f11356b.getPackageName());
            try {
                return new ReferrerDetails(((C1398a) this.f11357c).c(bundle));
            } catch (RemoteException e5) {
                AbstractC0222g7.b("RemoteException getting install referrer information");
                this.f11355a = 0;
                throw e5;
            }
        }
        throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
    }

    public final void c(c cVar) {
        ServiceInfo serviceInfo;
        int i6 = this.f11355a;
        if (i6 == 2 && this.f11357c != null && this.f11358d != null) {
            AbstractC0222g7.a("Service connection is valid. No need to re-initialize.");
            cVar.D(0);
            return;
        }
        if (i6 == 1) {
            AbstractC0222g7.b("Client is already in the process of connecting to the service.");
            cVar.D(3);
            return;
        }
        if (i6 == 3) {
            AbstractC0222g7.b("Client was already closed and can't be reused. Please create another instance.");
            cVar.D(3);
            return;
        }
        AbstractC0222g7.a("Starting install referrer service setup.");
        this.f11358d = new ServiceConnectionC0130b(this, cVar);
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        Context context = this.f11356b;
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices != null && !queryIntentServices.isEmpty() && (serviceInfo = queryIntentServices.get(0).serviceInfo) != null) {
            String str = serviceInfo.packageName;
            String str2 = serviceInfo.name;
            if ("com.android.vending".equals(str) && str2 != null) {
                try {
                    if (context.getPackageManager().getPackageInfo("com.android.vending", RecognitionOptions.ITF).versionCode >= 80837300) {
                        if (context.bindService(new Intent(intent), this.f11358d, 1)) {
                            AbstractC0222g7.a("Service was bonded successfully.");
                            return;
                        }
                        AbstractC0222g7.b("Connection to service is blocked.");
                        this.f11355a = 0;
                        cVar.D(1);
                        return;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            AbstractC0222g7.b("Play Store missing or incompatible. Version 8.3.73 or later required.");
            this.f11355a = 0;
            cVar.D(2);
            return;
        }
        this.f11355a = 0;
        AbstractC0222g7.a("Install Referrer service unavailable on device.");
        cVar.D(2);
    }
}
