package C2;

import android.app.NotificationChannel;
import android.view.autofill.AutofillManager;

/* loaded from: classes.dex */
public abstract /* synthetic */ class e {
    public static /* synthetic */ NotificationChannel e(String str) {
        return new NotificationChannel("com.google.android.gms.availability", str, 4);
    }

    public static /* bridge */ /* synthetic */ AutofillManager f(Object obj) {
        return (AutofillManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class h() {
        return AutofillManager.class;
    }

    public static /* synthetic */ void n() {
    }

    public static /* synthetic */ NotificationChannel y(String str) {
        return new NotificationChannel("geolocator_channel_01", str, 0);
    }
}
