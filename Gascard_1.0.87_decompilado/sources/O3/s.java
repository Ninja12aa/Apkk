package O3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public int f3257a;

    /* renamed from: b, reason: collision with root package name */
    public int f3258b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3259c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3260d;

    /* renamed from: e, reason: collision with root package name */
    public Object f3261e;

    public static String b(t3.f fVar) {
        fVar.a();
        t3.h hVar = fVar.f13053c;
        String str = hVar.f13064e;
        if (str != null) {
            return str;
        }
        fVar.a();
        String str2 = hVar.f13061b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] split = str2.split(":");
        if (split.length < 2) {
            return null;
        }
        String str3 = split[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public synchronized String a() {
        try {
            if (((String) this.f3260d) == null) {
                e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return (String) this.f3260d;
    }

    public PackageInfo c(String str) {
        try {
            return ((Context) this.f3259c).getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e5) {
            Log.w("FirebaseMessaging", "Failed to find package " + e5);
            return null;
        }
    }

    public boolean d() {
        int i6;
        synchronized (this) {
            i6 = this.f3258b;
            if (i6 == 0) {
                PackageManager packageManager = ((Context) this.f3259c).getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
                    i6 = 0;
                } else {
                    if (!C2.b.a()) {
                        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                        intent.setPackage("com.google.android.gms");
                        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
                        if (queryIntentServices != null && queryIntentServices.size() > 0) {
                            this.f3258b = 1;
                            i6 = 1;
                        }
                    }
                    Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent2.setPackage("com.google.android.gms");
                    List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
                    if (queryBroadcastReceivers != null && queryBroadcastReceivers.size() > 0) {
                        this.f3258b = 2;
                        i6 = 2;
                    } else {
                        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                        if (C2.b.a()) {
                            this.f3258b = 2;
                        } else {
                            this.f3258b = 1;
                        }
                        i6 = this.f3258b;
                    }
                }
            }
        }
        if (i6 != 0) {
            return true;
        }
        return false;
    }

    public synchronized void e() {
        PackageInfo c6 = c(((Context) this.f3259c).getPackageName());
        if (c6 != null) {
            this.f3260d = Integer.toString(c6.versionCode);
            this.f3261e = c6.versionName;
        }
    }
}
