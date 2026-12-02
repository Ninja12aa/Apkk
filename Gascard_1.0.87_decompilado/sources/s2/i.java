package s2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.github.dart_lang.jni.R;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f12782b = false;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f12783c = false;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f12785e = 0;

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f12781a = new AtomicBoolean();

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f12784d = new AtomicBoolean();

    public static void a(Context context) {
        f fVar = f.f12779b;
        int c6 = fVar.c(context, 8400000);
        if (c6 != 0) {
            Intent b6 = fVar.b(c6, context, "e");
            StringBuilder sb = new StringBuilder(String.valueOf(c6).length() + 46);
            sb.append("GooglePlayServices not available due to error ");
            sb.append(c6);
            Log.e("GooglePlayServicesUtil", sb.toString());
            if (b6 == null) {
                throw new g(c6);
            }
            throw new l(b6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(Context context, int i6) {
        boolean z3;
        int i7;
        PackageInfo packageInfo;
        int i8;
        int i9;
        boolean hasSystemFeature;
        Bundle bundle;
        try {
            context.getResources().getString(R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !f12784d.get()) {
            synchronized (v.f13829a) {
                try {
                    if (!v.f13830b) {
                        v.f13830b = true;
                        try {
                            bundle = E2.c.a(context).f899a.getPackageManager().getApplicationInfo(context.getPackageName(), RecognitionOptions.ITF).metaData;
                        } catch (PackageManager.NameNotFoundException e5) {
                            Log.wtf("MetadataValueReader", "This should never happen.", e5);
                        }
                        if (bundle != null) {
                            bundle.getString("com.google.app.id");
                            v.f13831c = bundle.getInt("com.google.android.gms.version");
                        }
                    }
                } finally {
                }
            }
            int i10 = v.f13831c;
            if (i10 != 0) {
                if (i10 != 12451000) {
                    int i11 = f.f12778a;
                    StringBuilder sb = new StringBuilder(String.valueOf(i11).length() + 104 + String.valueOf(i10).length() + 194);
                    sb.append("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ");
                    sb.append(i11);
                    sb.append(" but found ");
                    sb.append(i10);
                    sb.append(".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                throw new GooglePlayServicesMissingManifestValueException();
            }
        }
        if (!C2.b.b(context)) {
            if (C2.b.f687d == null) {
                if (C2.b.a()) {
                    hasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.type.embedded");
                } else {
                    hasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.type.iot");
                }
                C2.b.f687d = Boolean.valueOf(hasSystemFeature);
            }
            if (!C2.b.f687d.booleanValue()) {
                z3 = true;
                if (i6 < 0) {
                    String packageName = context.getPackageName();
                    PackageManager packageManager = context.getPackageManager();
                    if (z3) {
                        try {
                            if (Build.VERSION.SDK_INT >= 28) {
                                i7 = 134225984;
                            } else {
                                i7 = 8256;
                            }
                            packageInfo = packageManager.getPackageInfo("com.android.vending", i7);
                        } catch (PackageManager.NameNotFoundException unused2) {
                            Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires the Google Play Store, but it is missing."));
                        }
                    } else {
                        packageInfo = null;
                    }
                    try {
                        if (Build.VERSION.SDK_INT >= 28) {
                            i8 = 134217792;
                        } else {
                            i8 = 64;
                        }
                        PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", i8);
                        j.c(context);
                        if (!j.d(packageInfo2, true)) {
                            Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but their signature is invalid."));
                        } else {
                            if (z3) {
                                v.g(packageInfo);
                                if (!j.d(packageInfo, true)) {
                                    Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature is invalid."));
                                }
                            }
                            if (z3 && packageInfo != null && !packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services."));
                            } else {
                                int i12 = packageInfo2.versionCode;
                                int i13 = -1;
                                if (i12 == -1) {
                                    i9 = -1;
                                } else {
                                    i9 = i12 / 1000;
                                }
                                if (i6 != -1) {
                                    i13 = i6 / 1000;
                                }
                                if (i9 < i13) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(packageName).length() + 49 + String.valueOf(i6).length() + 11 + String.valueOf(i12).length());
                                    sb2.append("Google Play services out of date for ");
                                    sb2.append(packageName);
                                    sb2.append(".  Requires ");
                                    sb2.append(i6);
                                    sb2.append(" but found ");
                                    sb2.append(i12);
                                    Log.w("GooglePlayServicesUtil", sb2.toString());
                                    return 2;
                                }
                                ApplicationInfo applicationInfo = packageInfo2.applicationInfo;
                                if (applicationInfo == null) {
                                    try {
                                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                                    } catch (PackageManager.NameNotFoundException e6) {
                                        Log.wtf("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e6);
                                        return 1;
                                    }
                                }
                                if (applicationInfo.enabled) {
                                    return 0;
                                }
                                return 3;
                            }
                        }
                        return 9;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they are missing."));
                        return 1;
                    }
                }
                throw new IllegalArgumentException();
            }
        }
        z3 = false;
        if (i6 < 0) {
        }
    }

    public static boolean c(Context context) {
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            return context.getPackageManager().getApplicationInfo("com.google.android.gms", 8192).enabled;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }
}
