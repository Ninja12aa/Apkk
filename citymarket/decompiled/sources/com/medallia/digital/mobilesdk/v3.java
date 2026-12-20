package com.medallia.digital.mobilesdk;

import android.app.NotificationChannel;
import android.os.Build;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
public class v3 extends w5<Boolean> {
    protected v3(v5 v5Var, n0 n0Var) {
        super(v5Var, n0Var);
    }

    private boolean r() {
        NotificationChannel h10;
        int importance;
        int importance2;
        String str;
        androidx.core.app.u0 f10 = androidx.core.app.u0.f(g4.c().d());
        if (f10 == null) {
            str = "NotificationManagerCompat is null";
        } else {
            if (f10.a()) {
                if (Build.VERSION.SDK_INT < 26 || (h10 = f10.h("Medallia Digital")) == null) {
                    return true;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Notification ManagerCompat channel: ");
                importance = h10.getImportance();
                sb2.append(importance != 0);
                z3.b(sb2.toString());
                importance2 = h10.getImportance();
                return importance2 != 0;
            }
            str = "Notification ManagerCompat areNotificationsEnabled: false";
        }
        z3.b(str);
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.m0
    public /* bridge */ /* synthetic */ String b() {
        return super.b();
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.T;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.w5
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Boolean j() {
        z3.b("LocalNotificationsEnabledCollector collectValue was called");
        boolean r10 = r();
        z3.b(String.format(Locale.US, "Collectors > LocalNotifications is enable : %s", Boolean.valueOf(r10)));
        return Boolean.valueOf(r10);
    }
}
