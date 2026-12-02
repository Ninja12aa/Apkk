package M3;

import E3.b;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.libraries.barhopper.RecognitionOptions;
import t3.C1720b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2114a;

    /* renamed from: b, reason: collision with root package name */
    public final SharedPreferences f2115b;

    /* renamed from: c, reason: collision with root package name */
    public final b f2116c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2117d;

    public a(Context context, String str, b bVar) {
        boolean a6;
        Context createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        this.f2114a = createDeviceProtectedStorageContext;
        SharedPreferences sharedPreferences = createDeviceProtectedStorageContext.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f2115b = sharedPreferences;
        this.f2116c = bVar;
        if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
            a6 = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
        } else {
            a6 = a();
        }
        this.f2117d = a6;
    }

    public final boolean a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Context context = this.f2114a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), RecognitionOptions.ITF)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_data_collection_default_enabled")) {
                return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public final synchronized void b(boolean z3) {
        if (this.f2117d != z3) {
            this.f2117d = z3;
            this.f2116c.a(new E3.a(new C1720b(0)));
        }
    }
}
