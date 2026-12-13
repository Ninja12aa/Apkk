package u3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f16547b = false;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f16548c = false;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f16550e = 0;

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f16546a = new AtomicBoolean();

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f16549d = new AtomicBoolean();

    public static void a(Context context) {
        g gVar = g.f16544b;
        int c3 = gVar.c(context, 8400000);
        if (c3 != 0) {
            Intent a2 = gVar.a(c3, context, "e");
            StringBuilder sb = new StringBuilder(String.valueOf(c3).length() + 46);
            sb.append("GooglePlayServices not available due to error ");
            sb.append(c3);
            Log.e("GooglePlayServicesUtil", sb.toString());
            if (a2 != null) {
                throw new i(a2, c3);
            }
            throw new h();
        }
    }

    public static boolean b(Context context) {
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
