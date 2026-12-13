package G5;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import y5.C1540a;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2440a;

    /* renamed from: b, reason: collision with root package name */
    public final SharedPreferences f2441b;

    /* renamed from: c, reason: collision with root package name */
    public final y5.b f2442c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2443d;

    public a(Context context, String str, y5.b bVar) {
        Context createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        this.f2440a = createDeviceProtectedStorageContext;
        SharedPreferences sharedPreferences = createDeviceProtectedStorageContext.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f2441b = sharedPreferences;
        this.f2442c = bVar;
        this.f2443d = sharedPreferences.contains("firebase_data_collection_default_enabled") ? sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true) : a();
    }

    public final boolean a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Context context = this.f2440a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public final synchronized void b(boolean z8) {
        if (this.f2443d != z8) {
            this.f2443d = z8;
            this.f2442c.a(new C1540a(new Q4.b(0)));
        }
    }
}
