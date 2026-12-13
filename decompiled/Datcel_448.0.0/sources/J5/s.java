package J5;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessaging;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3944a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3945b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3946c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3947d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f3948e;

    public s(String str, String str2, String str3, String str4, boolean z8) {
        this.f3945b = str == null ? "libapp.so" : str;
        this.f3946c = str2 == null ? "flutter_assets" : str2;
        this.f3948e = str4;
        this.f3947d = str3 == null ? StringUtils.EMPTY : str3;
        this.f3944a = z8;
    }

    public synchronized void a() {
        try {
            if (this.f3944a) {
                return;
            }
            Boolean c3 = c();
            this.f3947d = c3;
            if (c3 == null) {
                r rVar = new r(this);
                this.f3946c = rVar;
                ((Z4.j) ((y5.c) this.f3945b)).b(rVar);
            }
            this.f3944a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean b() {
        boolean z8;
        boolean z9;
        try {
            a();
            Boolean bool = (Boolean) this.f3947d;
            if (bool != null) {
                z9 = bool.booleanValue();
            } else {
                Q4.i iVar = ((FirebaseMessaging) this.f3948e).f10960a;
                iVar.b();
                G5.a aVar = (G5.a) iVar.f5454g.get();
                synchronized (aVar) {
                    z8 = aVar.f2443d;
                }
                z9 = z8;
            }
        } catch (Throwable th) {
            throw th;
        }
        return z9;
    }

    public Boolean c() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Q4.i iVar = ((FirebaseMessaging) this.f3948e).f10960a;
        iVar.b();
        Context context = iVar.f5448a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public s(FirebaseMessaging firebaseMessaging, y5.c cVar) {
        this.f3948e = firebaseMessaging;
        this.f3945b = cVar;
    }
}
