package R2;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static final ScheduledExecutorService f5814d = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: a, reason: collision with root package name */
    public final String f5815a;

    /* renamed from: b, reason: collision with root package name */
    public final Y6.f f5816b;

    /* renamed from: c, reason: collision with root package name */
    public final String f5817c;

    public s(Context context, String str) {
        PackageInfo packageInfo;
        kotlin.jvm.internal.k.f(context, "context");
        this.f5815a = str;
        this.f5816b = new Y6.f(context, str);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfo = packageManager.getPackageInfo("com.facebook.katana", 0)) == null) {
                return;
            }
            this.f5817c = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public final void a(String str) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            Bundle b9 = w.b(str);
            b9.putString("2_result", "failure");
            this.f5816b.r("fb_mobile_login_status_complete", b9);
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final void b(String str, String str2) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            Bundle b9 = w.b(StringUtils.EMPTY);
            b9.putString("2_result", "error");
            b9.putString("5_error_message", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.");
            b9.putString("3_method", str2);
            this.f5816b.r(str, b9);
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
