package com.medallia.digital.mobilesdk;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class F1 extends R2<Boolean> {
    public F1(Q2 q10, M m10) {
        super(q10, m10);
    }

    private boolean r() {
        NotificationManager notificationManager = p238p0.E.b(S1.c().d()).f34189b;
        if (!p0.E.a.a(notificationManager)) {
            J1.b("Notification ManagerCompat areNotificationsEnabled: false");
            return false;
        }
        NotificationChannel notificationChannelI = p0.E.b.i(notificationManager, "Medallia Digital");
        if (notificationChannelI == null) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder("Notification ManagerCompat channel: ");
        sb2.append(notificationChannelI.getImportance() != 0);
        J1.b(sb2.toString());
        return notificationChannelI.getImportance() != 0;
    }

    @Override // com.medallia.digital.mobilesdk.L
    public /* bridge */ /* synthetic */ String b() {
        return super.b();
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24348R;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Boolean j() {
        J1.b("LocalNotificationsEnabledCollector collectValue was called");
        boolean zR = r();
        Locale locale = Locale.US;
        J1.b("Collectors > LocalNotifications is enable : " + zR);
        return Boolean.valueOf(zR);
    }
}
