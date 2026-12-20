package P1;

import V1.h;
import V1.i;
import V1.k;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.l;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Alarms.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f5875a = l.g("Alarms");

    /* JADX INFO: renamed from: P1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Alarms.java */
    public static class C0079a {
        private C0079a() {
        }

        public static void a(AlarmManager alarmManager, int i10, long j10, PendingIntent pendingIntent) {
            alarmManager.setExact(i10, j10, pendingIntent);
        }
    }

    private a() {
    }

    public static void a(@NonNull Context context, @NonNull k kVar, int i10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        String str = b.f5876e;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        b.d(intent, kVar);
        PendingIntent service = PendingIntent.getService(context, i10, intent, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        l.e().a(f5875a, "Cancelling existing alarm with (workSpecId, systemId) (" + kVar + ", " + i10 + ")");
        alarmManager.cancel(service);
    }

    public static void b(@NonNull Context context, @NonNull WorkDatabase workDatabase, @NonNull k generationalId, long j10) {
        i iVarS = workDatabase.s();
        h hVarC = iVarS.c(generationalId);
        if (hVarC != null) {
            int i10 = hVarC.f8431c;
            a(context, generationalId, i10);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            String str = b.f5876e;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_DELAY_MET");
            b.d(intent, generationalId);
            PendingIntent service = PendingIntent.getService(context, i10, intent, 201326592);
            if (alarmManager != null) {
                C0079a.a(alarmManager, 0, j10, service);
                return;
            }
            return;
        }
        W1.h hVar = new W1.h(workDatabase);
        Object objN = hVar.f8759a.n(new L7.d(hVar, 1));
        Intrinsics.checkNotNullExpressionValue(objN, "workDatabase.runInTransa…ANAGER_ID_KEY)\n        })");
        int iIntValue = ((Number) objN).intValue();
        Intrinsics.checkNotNullParameter(generationalId, "generationalId");
        iVarS.b(new h(generationalId.f8436a, generationalId.f8437b, iIntValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        String str2 = b.f5876e;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_DELAY_MET");
        b.d(intent2, generationalId);
        PendingIntent service2 = PendingIntent.getService(context, iIntValue, intent2, 201326592);
        if (alarmManager2 != null) {
            C0079a.a(alarmManager2, 0, j10, service2);
        }
    }
}
