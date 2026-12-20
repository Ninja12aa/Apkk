package p238p0;

import android.app.AlarmManager;
import android.app.PendingIntent;

/* JADX INFO: renamed from: p0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AlarmManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class C3150g {
    private C3150g() {
    }

    public static AlarmManager.AlarmClockInfo a(long j10, PendingIntent pendingIntent) {
        return new AlarmManager.AlarmClockInfo(j10, pendingIntent);
    }

    public static void b(AlarmManager alarmManager, Object obj, PendingIntent pendingIntent) {
        alarmManager.setAlarmClock((AlarmManager.AlarmClockInfo) obj, pendingIntent);
    }
}
