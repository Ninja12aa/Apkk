package U1;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import u1.C1776k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: d, reason: collision with root package name */
    public static final ScheduledExecutorService f4421d = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: a, reason: collision with root package name */
    public final String f4422a;

    /* renamed from: b, reason: collision with root package name */
    public final io.flutter.plugins.googlemaps.r f4423b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4424c;

    /* JADX WARN: Type inference failed for: r0v0, types: [io.flutter.plugins.googlemaps.r, java.lang.Object] */
    public z(Context context, String str) {
        PackageInfo packageInfo;
        this.f4422a = str;
        C1776k c1776k = new C1776k(context, str);
        ?? obj = new Object();
        obj.f8262H = c1776k;
        this.f4423b = obj;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo("com.facebook.katana", 0)) != null) {
                this.f4424c = packageInfo.versionName;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public final void a(String str) {
        if (R1.a.b(this)) {
            return;
        }
        try {
            Bundle b6 = D.b(str);
            b6.putString("2_result", "failure");
            this.f4423b.J("fb_mobile_login_status_complete", b6);
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }

    public final void b(String str, String str2) {
        if (R1.a.b(this)) {
            return;
        }
        try {
            Bundle b6 = D.b("");
            b6.putString("2_result", t.ERROR.a());
            b6.putString("5_error_message", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.");
            b6.putString("3_method", str2);
            this.f4423b.J(str, b6);
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }
}
