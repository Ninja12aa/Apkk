package V1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: c, reason: collision with root package name */
    public static final ScheduledExecutorService f3511c = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: a, reason: collision with root package name */
    public final String f3512a;

    /* renamed from: b, reason: collision with root package name */
    public final InternalAppEventsLogger f3513b;

    public r(Context context, String str) {
        this.f3512a = str;
        this.f3513b = new InternalAppEventsLogger(context, str);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                packageManager.getPackageInfo(RemoteServiceWrapper.RECEIVER_SERVICE_PACKAGE, 0);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public final void a(Bundle bundle, String str) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            bundle.getString("0_auth_logger_id");
            bundle.getString("2_result");
            bundle.getString("3_method");
            bundle.getString("6_extras");
            H1.w wVar = H1.w.f1987a;
            this.f3513b.logEventImplicitly(str, bundle);
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }
}
