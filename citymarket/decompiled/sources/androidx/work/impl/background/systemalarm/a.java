package androidx.work.impl.background.systemalarm;

import a1.j;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.l;
import h1.g;
import h1.h;

/* loaded from: classes.dex */
abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5067a = l.f("Alarms");

    public static void a(Context context, j jVar, String str) {
        h y10 = jVar.q().y();
        g c10 = y10.c(str);
        if (c10 != null) {
            b(context, str, c10.f28337b);
            l.c().a(f5067a, String.format("Removing SystemIdInfo for workSpecId (%s)", str), new Throwable[0]);
            y10.d(str);
        }
    }

    private static void b(Context context, String str, int i10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, b.b(context, str), Build.VERSION.SDK_INT >= 23 ? 603979776 : 536870912);
        if (service == null || alarmManager == null) {
            return;
        }
        l.c().a(f5067a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i10)), new Throwable[0]);
        alarmManager.cancel(service);
    }

    public static void c(Context context, j jVar, String str, long j10) {
        int b10;
        WorkDatabase q10 = jVar.q();
        h y10 = q10.y();
        g c10 = y10.c(str);
        if (c10 != null) {
            b(context, str, c10.f28337b);
            b10 = c10.f28337b;
        } else {
            b10 = new i1.f(q10).b();
            y10.b(new g(str, b10));
        }
        d(context, str, b10, j10);
    }

    private static void d(Context context, String str, int i10, long j10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, b.b(context, str), Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
        if (alarmManager != null) {
            alarmManager.setExact(0, j10, service);
        }
    }
}
