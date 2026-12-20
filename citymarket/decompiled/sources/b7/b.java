package b7;

import a7.a;
import aa.g;
import aa.k;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes3.dex */
public final class b extends b7.a {

    /* renamed from: f, reason: collision with root package name */
    public static final a f5260f = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private int f5261b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f5262c;

    /* renamed from: d, reason: collision with root package name */
    private a7.a f5263d;

    /* renamed from: e, reason: collision with root package name */
    private ServiceConnection f5264e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* renamed from: b7.b$b, reason: collision with other inner class name */
    private final class ServiceConnectionC0096b implements ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        private d f5265a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f5266b;

        public ServiceConnectionC0096b(b bVar, d dVar) {
            k.f(bVar, "this$0");
            k.f(dVar, "stateListener");
            this.f5266b = bVar;
            this.f5265a = dVar;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            k.f(componentName, "componentName");
            k.f(iBinder, "iBinder");
            c7.a.b("InstallReferrerClient", "GetApps Referrer service connected.");
            this.f5266b.f5263d = a.AbstractBinderC0005a.p(iBinder);
            this.f5266b.f5261b = 2;
            this.f5265a.onGetAppsReferrerSetupFinished(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            k.f(componentName, "componentName");
            c7.a.d("InstallReferrerClient", "GetApps Referrer service disconnected.");
            this.f5266b.f5263d = null;
            this.f5266b.f5261b = 0;
            this.f5265a.onGetAppsServiceDisconnected();
        }
    }

    public b(Context context) {
        k.f(context, "context");
        Context applicationContext = context.getApplicationContext();
        k.e(applicationContext, "context.applicationContext");
        this.f5262c = applicationContext;
    }

    private final boolean g() {
        try {
            return this.f5262c.getPackageManager().getPackageInfo("com.xiaomi.mipicks", 128).versionCode >= 4002161;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    private final void h(String str, int i10, d dVar, int i11) {
        this.f5261b = i11;
        c7.a.a(str, i10, dVar);
    }

    static /* synthetic */ void i(b bVar, String str, int i10, d dVar, int i11, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        bVar.h(str, i10, dVar, i11);
    }

    private final void j(String str, int i10, d dVar, int i11) {
        this.f5261b = i11;
        c7.a.c(str, i10, dVar);
    }

    static /* synthetic */ void k(b bVar, String str, int i10, d dVar, int i11, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        bVar.j(str, i10, dVar, i11);
    }

    @Override // b7.a
    public void a() {
        this.f5261b = 3;
        if (this.f5264e != null) {
            c7.a.b("InstallReferrerClient", "Unbinding from service.");
            Context context = this.f5262c;
            ServiceConnection serviceConnection = this.f5264e;
            k.c(serviceConnection);
            context.unbindService(serviceConnection);
            this.f5264e = null;
        }
        this.f5263d = null;
    }

    @Override // b7.a
    public c b() {
        if (!c()) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.f5262c.getPackageName());
        try {
            a7.a aVar = this.f5263d;
            k.c(aVar);
            Bundle e10 = aVar.e(bundle);
            k.e(e10, "service!!.referrerBundle(bundle)");
            return new c(e10);
        } catch (RemoteException e11) {
            c7.a.d("InstallReferrerClient", "RemoteException getting GetApps referrer information");
            this.f5261b = 0;
            throw e11;
        }
    }

    @Override // b7.a
    public boolean c() {
        return (this.f5261b != 2 || this.f5263d == null || this.f5264e == null) ? false : true;
    }

    @Override // b7.a
    public void d(d dVar) {
        String str;
        String str2;
        int i10;
        ServiceConnectionC0096b serviceConnectionC0096b;
        k.f(dVar, "stateListener");
        if (c()) {
            c7.a.a("Service connection is valid. No need to re-initialize.", 0, dVar);
            return;
        }
        int i11 = this.f5261b;
        if (i11 == 1) {
            str = "Client is already in the process of connecting to the service.";
        } else if (i11 != 3) {
            c7.a.b("InstallReferrerClient", "Starting install referrer service setup.");
            Intent intent = new Intent("com.miui.referrer.BIND_GET_INSTALL_REFERRER_SERVICE");
            intent.setComponent(new ComponentName("com.xiaomi.mipicks", "com.miui.referrer.GetAppsReferrerInfoService"));
            List<ResolveInfo> queryIntentServices = this.f5262c.getPackageManager().queryIntentServices(intent, 0);
            k.e(queryIntentServices, "mApplicationContext.pack…IntentServices(intent, 0)");
            if (!(!queryIntentServices.isEmpty())) {
                i(this, "GetApps Referrer service unavailable on device.", 2, dVar, 0, 8, null);
                return;
            }
            ResolveInfo resolveInfo = queryIntentServices.get(0);
            if (resolveInfo == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.content.pm.ResolveInfo");
            }
            ServiceInfo serviceInfo = resolveInfo.serviceInfo;
            if (serviceInfo == null) {
                serviceConnectionC0096b = null;
            } else {
                if (!k.a("com.xiaomi.mipicks", serviceInfo.packageName) || serviceInfo.name == null || !g()) {
                    str2 = "GetApps missing or incompatible. Version 4002161 or later required.";
                    i10 = 2;
                    k(this, str2, i10, dVar, 0, 8, null);
                    return;
                }
                serviceConnectionC0096b = new ServiceConnectionC0096b(this, dVar);
                this.f5264e = serviceConnectionC0096b;
            }
            try {
                Context context = this.f5262c;
                Intent intent2 = new Intent(intent);
                k.c(serviceConnectionC0096b);
                if (context.bindService(intent2, serviceConnectionC0096b, 1)) {
                    c7.a.b("InstallReferrerClient", "Service was bonded successfully.");
                    return;
                } else {
                    k(this, "Connection to service is blocked.", 1, dVar, 0, 8, null);
                    return;
                }
            } catch (SecurityException unused) {
                str2 = "No permission to connect to service.";
                i10 = 4;
            }
        } else {
            str = "Client was already closed and can't be reused. Please create another instance.";
        }
        c7.a.c(str, 3, dVar);
    }
}
