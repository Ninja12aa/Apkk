package p259q5;

import android.app.NotificationManager;
import android.content.Context;
import android.util.Log;
import java.util.Objects;
import p227o5.C3129f;
import p227o5.C3132i;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N f34924a;

    public D(N n10) {
        Objects.requireNonNull(n10);
        this.f34924a = n10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        N n10 = this.f34924a;
        C3129f c3129f = n10.f34957d;
        Context context = n10.f34956c;
        c3129f.getClass();
        if (C3132i.f33906a.getAndSet(true)) {
            return;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(10436);
            }
        } catch (SecurityException e10) {
            Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e10);
        }
    }
}
