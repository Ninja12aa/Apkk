package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.i;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.e;
import k0.g;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5033a = i.f("Alarms");

    public static void a(Context context, g gVar, String str) {
        SystemIdInfoDao y6 = gVar.q().y();
        e c7 = y6.c(str);
        if (c7 != null) {
            b(context, str, c7.f5148b);
            i.c().a(f5033a, String.format("Removing SystemIdInfo for workSpecId (%s)", str), new Throwable[0]);
            y6.d(str);
        }
    }

    private static void b(Context context, String str, int i6) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i6, b.b(context, str), 603979776);
        if (service != null && alarmManager != null) {
            i.c().a(f5033a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i6)), new Throwable[0]);
            alarmManager.cancel(service);
        }
    }

    public static void c(Context context, g gVar, String str, long j6) {
        WorkDatabase q6 = gVar.q();
        SystemIdInfoDao y6 = q6.y();
        e c7 = y6.c(str);
        if (c7 != null) {
            b(context, str, c7.f5148b);
            d(context, str, c7.f5148b, j6);
        } else {
            int b7 = new androidx.work.impl.utils.d(q6).b();
            y6.b(new e(str, b7));
            d(context, str, b7, j6);
        }
    }

    private static void d(Context context, String str, int i6, long j6) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i6, b.b(context, str), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, j6, service);
        }
    }
}
