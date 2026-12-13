package J5;

import U.Y;
import U.q0;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import android.view.View;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import org.apache.tika.metadata.TikaCoreProperties;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public int f3954a;

    /* renamed from: b, reason: collision with root package name */
    public int f3955b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3956c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3957d;

    /* renamed from: e, reason: collision with root package name */
    public Serializable f3958e;

    public static String b(Q4.i iVar) {
        iVar.b();
        Q4.l lVar = iVar.f5450c;
        String str = lVar.f5462e;
        if (str != null) {
            return str;
        }
        iVar.b();
        String str2 = lVar.f5459b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] split = str2.split(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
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
            if (((String) this.f3957d) == null) {
                f();
            }
        } catch (Throwable th) {
            throw th;
        }
        return (String) this.f3957d;
    }

    public PackageInfo c(String str) {
        try {
            return ((Context) this.f3956c).getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e9) {
            Log.w("FirebaseMessaging", "Failed to find package " + e9);
            return null;
        }
    }

    public boolean d() {
        int i9;
        synchronized (this) {
            i9 = this.f3955b;
            if (i9 == 0) {
                PackageManager packageManager = ((Context) this.f3956c).getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
                    i9 = 0;
                } else {
                    if (!B3.b.d()) {
                        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                        intent.setPackage("com.google.android.gms");
                        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
                        if (queryIntentServices != null && queryIntentServices.size() > 0) {
                            this.f3955b = 1;
                            i9 = 1;
                        }
                    }
                    Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent2.setPackage("com.google.android.gms");
                    List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
                    if (queryBroadcastReceivers == null || queryBroadcastReceivers.size() <= 0) {
                        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                        if (B3.b.d()) {
                            this.f3955b = 2;
                        } else {
                            this.f3955b = 1;
                        }
                        i9 = this.f3955b;
                    } else {
                        this.f3955b = 2;
                        i9 = 2;
                    }
                }
            }
        }
        return i9 != 0;
    }

    public void e(q0 q0Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if ((((Y) it.next()).f6655a.c() & 8) != 0) {
                ((View) this.f3957d).setTranslationY(P3.a.c(r3.f6655a.b(), this.f3955b, 0));
                return;
            }
        }
    }

    public synchronized void f() {
        PackageInfo c3 = c(((Context) this.f3956c).getPackageName());
        if (c3 != null) {
            this.f3957d = Integer.toString(c3.versionCode);
            this.f3958e = c3.versionName;
        }
    }
}
